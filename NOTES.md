# GTFS with Java — Notes

_Started 2026-11-28_

## Reference

- GTFS Schedule reference: https://gtfs.org/documentation/schedule/reference/

## Working title

**GTFS with Java**, with one of these subtitles:

- From Data Binding to Web Services
- Building Transit Data Systems, Layer by Layer
- Binding, Storing, and Serving Transit Feeds (maps one-to-one onto the layers)

Why it stands out: most GTFS material is either the spec itself or Python and data-science tutorials. A Java book that covers the whole stack has little competition.

## Architecture: four layers driven by one spec model

```
Web service       → REST/GraphQL API
Persistence layer → load, update and query feeds
Database schema   → tables, keys, indexes
Data binding      → Java model + CSV/GeoJSON I/O
        ↑
   Spec model (single source of truth that generates the rest)
```

Core idea: keep the spec in one machine-readable model (files, fields, types, presence rules, keys). Generate the Java records, the DDL and the loader mappings from it. When gtfs.org publishes a spec revision, update the model in one place and regenerate.

### 1. Data binding

- One record per file (Agency, Stop, Route, Trip, StopTime, …) plus a CSV reader and writer
- Enums for enumerated fields (route_type, location_type, exception_type, …)
- GTFS times can go past 24:00:00, so `LocalTime` won't work. Use a custom type, such as seconds since "noon minus 12h".
- Custom types for color and date as well
- Model presence explicitly. Conditionally required fields are optional in the model and checked during validation.
- Read leniently (ignore unknown columns and files, tolerate a BOM). Write strictly.
- `locations.geojson` needs a GeoJSON parser. Everything else is CSV.
- Validation covers presence rules, references between files and conditionally required fields.

### 2. Database schema

- Primary keys come straight from the spec, including composite keys such as `(trip_id, stop_sequence)`
- Foreign keys are hard for two reasons:
  - real feeds often break them
  - some references are polymorphic: `service_id` can point to `calendar` or `calendar_dates`, and `stop_times` can reference a stop, a location or a location group
- Add a `feed_id` column to every table to hold several feeds or several versions of one feed
- `stop_times` is the largest table, often millions of rows, so plan its indexes carefully
- Use PostGIS for stops, shapes and flex zones

### 3. Persistence layer

- Bulk loading: use JDBC batching or Postgres `COPY`, not JPA inserts one entity at a time
- Export back to a ZIP
- Feed versions: replace the whole feed, compare it with the previous version, or keep history
- Invalid rows: reject the feed, skip the bad rows, or load them and flag them
- Queries: service on a date, departures, trips through a stop
- Tooling: when JPA, jOOQ or plain JDBC fits best

### 4. Web service

- Resource endpoints: agencies, routes, stops, trips
- Query endpoints: next departures at a stop, stops near a point, a route's shape as GeoJSON
- Feed management: upload a ZIP, validate it, publish a version
- Realtime overlay: merge GTFS-RT delays into departure results
- OpenAPI spec, paging, caching, versioning

## Default stack (proposed)

Java 21 · PostgreSQL + PostGIS · jOOQ · Spring Boot or Quarkus

## Prior art to study

- **onebusaway-gtfs-modules**: Java model with Hibernate persistence. Mature but older.
- **Conveyal gtfs-lib**: Java with PostgreSQL loading. Focused on validation and editing.
- **MobilityData gtfs-validator**: Java. Generates its table classes from annotated schema definitions, a pattern worth borrowing.

## Draft book outline

**Part I: Understanding GTFS**
1. Transit data and why GTFS exists
2. Reading the spec: conventions, types, presence rules
3. The core model: agency → routes → trips → stop_times → stops, plus calendars
4. Extensions: shapes, frequencies, pathways, transfers
5. Fares V1 vs V2
6. Flex and on-demand service
7. GTFS Realtime and how it relates to Schedule
8. Real-world feeds: quality, validation and common mistakes

**Part II: The spec as code**
9. A machine-readable spec model
10. Code generation as a strategy

**Part III: Java bindings (data binding)**
11. Records, enums and the time-past-midnight problem
12. CSV parsing: read leniently, write strictly
13. GeoJSON and locations.geojson
14. Validating references between files and conditionally required fields

**Part IV: Database schema**
15. Mapping files to tables and keys
16. Foreign keys in real feeds, including polymorphic references
17. Multiple feeds and versions
18. Indexing at stop_times scale, and spatial data with PostGIS

**Part V: Persistence layer**
19. Bulk loading: batching and COPY
20. Updating feeds: replace, compare or keep history
21. Query patterns: departures, trip plans, service on a date
22. Joining in Realtime data

**Part VI: Web service**
- Resource and query endpoints
- Feed management API
- Realtime overlay
- OpenAPI, paging, caching, versioning

**Part VII: Operations**
23. Testing with real feeds
24. Keeping up with spec revisions
25. Case study: a complete pipeline from ZIP to API

Parts II–VI hold the code. Each chapter should produce working code in a companion repo with one module per layer.

## Next steps

- [ ] Choose the stack: Java version, database, JPA or jOOQ/JDBC, Spring Boot or Quarkus
- [ ] Scaffold the companion repo with one module per layer
- [ ] Build the spec model for the first few files (agency, stops, routes, trips, stop_times, calendar)
