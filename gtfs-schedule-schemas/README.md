# gtfs-schedule-schemas

Database schemas for [GTFS Schedule](https://gtfs.org/documentation/schedule/reference/), one SQL file per database.

| Database                | Class path resource                                             |
|-------------------------|-----------------------------------------------------------------|
| PostgreSQL 15+, PostGIS 3 | `io/github/jinahya/gtfs/schedule/schemas/postgresql-schema.sql` |
| MySQL 8.0.16+ (8.4 LTS) | `io/github/jinahya/gtfs/schedule/schemas/mysql-schema.sql`      |

The artifact contains only these files. Each is the complete schema, with every table created after the tables it
references. Another database is another `<database>-schema.sql` file in this module.

### A fixed schema, not migrations

The schema is not versioned with migrations (no `ALTER TABLE` scripts between releases). Every row comes from a feed
zip, so the database can always be rebuilt:

1. Drop the tables (or the database).
2. Run the schema file of the new release.
3. Reload the feeds.

This needs the source zips, or their URLs, of every feed you keep. Tables of your own that reference GTFS rows must be
rebuildable too.

### Spec revision

Implements GTFS Schedule as of google/transit commit
[`9e5344c`](https://github.com/google/transit/blob/9e5344c220525ede6815d941ce0f14d64810fb7d/gtfs/spec/en/reference.md)
(2026-11-24), the same revision as `gtfs-schedule-binding`. When the spec changes, a new release has new
schema files; see above.

### Coverage

| Files                                                                                         | Tables                                              |
|-----------------------------------------------------------------------------------------------|-----------------------------------------------------|
| `feed_info`, `agency`, `calendar`, `calendar_dates`, `stops`, `routes`, `trips`, `stop_times` | plus `feed` and `service` (see below)               |
| `shapes`, `frequencies`                                                                       | `shape`, `frequency`                                |
| `levels`, `pathways`, `transfers`                                                             | `level`, `pathway`, `transfer`                      |
| `fare_attributes`, `fare_rules` (Fares v1)                                                    | `fare_attribute`, `fare_rule`                       |

Not covered yet: Fares v2 (`timeframes`, `rider_categories`, `fare_media`, `fare_products`, `fare_leg_rules`,
`fare_leg_join_rules`, `fare_transfer_rules`, `areas`, `stop_areas`, `networks`, `route_networks`), Flex
(`location_groups`, `location_group_stops`, `booking_rules`, `locations.geojson`), and `translations`, `attributions`,
`licenses`.

## Column mapping rules

These rules apply to every database. The differences between databases are listed further below.

### Names

- **Columns** use the spec field names exactly: `stop_id`, `feed_publisher_name`, ...
- **Tables** use the singular snake_case names of the binding classes: `stop`, `stop_time`, `calendar_date`, ... (the
  same names as the XML root elements of `gtfs-schedule-binding`).

### Feeds

A GTFS dataset is the boundary of ID uniqueness, so every row belongs to a feed.

- The `feed` table has one row per loaded dataset (zip). Its `feed_id` is generated.
- `feed.sha256` is the SHA-256 of the zip, in lower-case hex. It identifies the content, which a URL does not: the same
  URL serves a new zip after each update. Rebuilding the database (see above) reloads by content.
- `feed_source` is a publisher's feed, such as one agency's GTFS URL. Its feeds are the versions it published;
  `current_feed_id` is the one in use, and is cleared when that feed is deleted. The same content is loaded once per
  source (`unique (feed_source_id, sha256)`). Deleting a source deletes its feeds.
- `feed_source` and `feed` are not part of GTFS, so their columns are named by this project.
- Every other table has a `feed_id` column, and its keys are `(feed_id, <spec key>)`. For example, the primary key of
  `stop` is `(feed_id, stop_id)`, and of `stop_time` is `(feed_id, trip_id, stop_sequence)`.
- Several publishers, and several versions of one feed, live side by side under different `feed_id`s.
- `feed_info` has at most one row per feed; its primary key is `feed_id`.

### Types

| GTFS type                                                 | Column                                                                    |
|-----------------------------------------------------------|---------------------------------------------------------------------------|
| ID, Unique ID, Foreign ID                                 | `varchar(255)`, case-sensitive                                            |
| Text, URL, Email, Phone number, Timezone, Language code   | `text`                                                                    |
| Date (`YYYYMMDD`)                                         | `date`                                                                    |
| Time (`H:MM:SS`; may be `24:00:00` or later)              | `integer`: seconds since "noon minus 12h". `25:30:00` is `91800`.         |
| Enum                                                      | `smallint` + `check (... between ...)`                                    |
| Color                                                     | `char(6)` + a hexadecimal check                                           |
| Latitude, Longitude                                       | `double precision` + a range check                                        |
| Integer, Non-negative integer                             | `integer` (+ `check (... >= 0)`)                                          |
| Float, Non-negative float                                 | `double precision` (+ `check (... >= 0)`)                                 |
| Positive integer, Positive float, Non-null integer        | `integer` / `double precision` + `check (... > 0)` / `check (... <> 0)`   |
| Currency code                                             | `char(3)` + a check for three upper-case letters                          |

- The spec sets no maximum length for IDs; `255` is this project's limit.
- Enums are `smallint`, not database enum types, so new values from spec revisions need only a changed check.
- The spec decides the type, not the meaning: `fare_attributes.price` is a Float in the spec, so it is
  `double precision`, not a decimal.
- `route_type` is checked only for `>= 0`, since extended route types (`100`-`1702`) are common in real feeds.

### Presence

- **Required** fields are `not null`, except where the spec gives an empty value a meaning:
  - `fare_attributes.transfers`: empty means unlimited transfers.
  - `transfers.transfer_type`: empty means `0`, a recommended transfer point.
- **Conditionally Required**, **Conditionally Forbidden**, **Recommended** and **Optional** fields are nullable.
- Conditions that can be expressed on a single row are `check` constraints, e.g.
  - `route`: `route_short_name` or `route_long_name` is present.
  - `stop`: stops, stations and entrances (`location_type` 0, 1, 2) have a name and a position.
  - `stop_time`: exactly one of `stop_id`, `location_group_id` and `location_id` is present.
  - `frequency`: `end_time` is after `start_time`.
  - `transfer`: timed transfers (`transfer_type` 2) have a `min_transfer_time`; types 0 (or empty) to 3 have stops,
    and in-seat transfers (4, 5) have trips.
- Everything else, such as conditions across rows or files, is left to validation.

### Keys and references

- Primary keys come from the spec, prefixed with `feed_id`.
- When a spec key has nullable columns, the table has a unique key instead of a primary key:
  - `agency`: `(feed_id, agency_id)`; `agency_id` may be absent in single-agency feeds.
  - `transfer`: `(feed_id, from_stop_id, to_stop_id, from_route_id, to_route_id, from_trip_id, to_trip_id)`.
  - `fare_rule`: all columns.
- A foreign key is declared for each reference between tables in the schema, always including `feed_id`, so references
  never cross feeds. These references have none:
  - to tables not in the schema yet: `route.network_id`, the `stop_time` Flex columns;
  - to non-unique columns: `trip.shape_id` (a shape is many `shape` rows), and `fare_rule.origin_id`,
    `destination_id` and `contains_id` (they refer to `stop.zone_id`).
- `service_id` can be defined in `calendar`, `calendar_dates`, or both. The `service` table holds the union of both, and
  `trip`, `calendar` and `calendar_date` reference it. The loader fills it.
- All foreign keys are `on delete cascade`: deleting a `feed` row deletes the whole dataset.

### Loading order

Foreign keys are checked as rows are inserted, so a loader inserts in this order:

`feed_source` → `feed` → `feed_info` → `agency` → `level` → `service` → `calendar` → `calendar_date` → `stop` → `route` → `trip` →
`stop_time` → `shape` → `frequency` → `transfer` → `pathway` → `fare_attribute` → `fare_rule`

A stop may reference a parent station that appears later in `stops.txt`. Insert stops without `parent_station`, then
update it.

### Positions

Columns not part of GTFS, derived from the spec's latitude and longitude:

| Database   | Column / view                                                                                          |
|------------|--------------------------------------------------------------------------------------------------------|
| PostgreSQL | `stop.stop_point geography(Point, 4326)`, generated, with a GiST index: `st_dwithin` in meters, nearest stops with `<->` |
| PostgreSQL | `shape_line (feed_id, shape_id, geom)`, a view: each shape as one line, in `shape_pt_sequence` order    |
| MySQL      | `stop.stop_point point srid 4326`, generated, for `st_distance_sphere` and so on; no spatial index (see below) |

They are null when the stop has no position (`location_type` 3 and 4 may have none).

### Indexes

Besides the primary keys, each foreign key has an index, plus `stop_time (feed_id, stop_id, departure_time)` for
departures at a stop.

## Differences between databases

| Topic                          | PostgreSQL                                       | MySQL                                                                            |
|--------------------------------|--------------------------------------------------|----------------------------------------------------------------------------------|
| Case-sensitive IDs             | the default                                      | ID columns are `collate utf8mb4_bin`; the default collation is case-insensitive |
| Deferring foreign keys         | `deferrable initially immediate`; `set constraints all deferred` loads in any order | not supported                                    |
| Checks on foreign key columns  | all checks present                               | MySQL forbids checks on columns of a cascading foreign key, so the `stop.parent_station` and `stop_time` location checks are left to validation |
| One agency without an ID       | `unique nulls not distinct`                      | not enforced                                                                     |
| Unique keys of `transfer`, `fare_rule` | `unique nulls not distinct`              | none: five or six `varchar(255)` utf8mb4 columns exceed InnoDB's 3072-byte index limit |
| `transfer` checks on stops and trips | present                                    | left to validation (columns of cascading foreign keys)                           |
| Floating point                 | `double precision`                               | `double`                                                                         |
| Stop positions                 | `geography` with a GiST index                     | `point srid 4326` without a spatial index, which requires NOT NULL columns; a B-tree index on `(feed_id, stop_lat, stop_lon)` serves bounding boxes |
| Shapes as lines                | `shape_line` view                                 | none: MySQL has no aggregate that builds a line from ordered points           |

## Tests

The tests are in this module. `AbstractSchemaTest` holds the tests shared by all databases; `PostgresqlSchemaIT` and
`MysqlSchemaIT` run them against real databases with [Testcontainers](https://testcontainers.com/), plus a few tests
for checks only PostgreSQL has. The tests create the schema, load the official sample feed, and check keys, references,
checks and cascading deletes.

```shell
mvn verify -pl gtfs-schedule-schemas -am
```

They need Docker, and are skipped without it. The images can be changed with `-Dpostgresql.image=...` and
`-Dmysql.image=...`. The defaults are `imresamu/postgis:18-3.6` and `mysql:8.4`. The PostgreSQL image must include
PostGIS; `imresamu/postgis` is used because the official `postgis/postgis` images are amd64 only.
