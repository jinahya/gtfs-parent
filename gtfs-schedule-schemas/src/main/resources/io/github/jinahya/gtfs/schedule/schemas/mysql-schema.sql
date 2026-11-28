-- GTFS Schedule schema for MySQL 8.0.16+.
-- Mapping rules, covered files and the implemented spec revision: see gtfs-schedule-schemas/README.md.
--
-- A fixed schema, not a migration: to follow a new spec revision, drop the tables, run the new schema, and
-- reload the feeds.
--
-- Differences from the PostgreSQL schema:
--   * IDs use the binary collation utf8mb4_bin, since GTFS IDs are case-sensitive.
--   * Foreign keys are not deferrable.
--   * MySQL forbids CHECK constraints on columns used by a foreign key with ON DELETE CASCADE,
--     so the checks on stop.parent_station and on stop_time's stop/location columns are left to validation.
--   * agency (feed_id, agency_id) allows several rows with a null agency_id (no "nulls not distinct").
--   * transfer has no unique key on the spec's primary key: six varchar(255) utf8mb4 columns exceed InnoDB's
--     3072-byte index limit.
--   * The transfer checks on stops and trips are left to validation, since those columns have cascading foreign keys.
--   * fare_rule has no unique key on the spec's primary key: five varchar(255) utf8mb4 columns exceed InnoDB's
--     3072-byte index limit.
--   * stop.stop_point has no spatial index: MySQL requires spatial index columns to be NOT NULL, and stop_lat and
--     stop_lon may be empty. A B-tree index on (feed_id, stop_lat, stop_lon) serves bounding-box queries instead.
--   * No shape_line view: MySQL has no aggregate to build a line from ordered points.

-- not part of GTFS: a publisher's feed, e.g. one agency's GTFS URL, with its current dataset
create table feed_source (
    feed_source_id  bigint not null auto_increment primary key,
    name            text   not null,
    url             text,
    -- the feed in use; should be one of this source's feeds
    current_feed_id bigint
) engine = InnoDB default charset = utf8mb4;

-- not part of GTFS: one loaded dataset (zip)
create table feed (
    feed_id        bigint not null auto_increment primary key,
    feed_source_id bigint,
    -- where this zip was fetched from
    source_url     text,
    -- SHA-256 of the zip in lower-case hex; identifies the content, even when a URL later serves another file
    sha256         char(64) check (regexp_like(sha256, '^[0-9a-f]{64}$', 'c')),
    loaded_at      timestamp(6) not null default current_timestamp(6),
    -- the same content is loaded once per source
    unique (feed_source_id, sha256),
    foreign key (feed_source_id) references feed_source (feed_source_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

alter table feed_source
    add foreign key (current_feed_id) references feed (feed_id) on delete set null;

create table feed_info (
    feed_id             bigint not null primary key,
    feed_publisher_name text   not null,
    feed_publisher_url  text   not null,
    feed_lang           text   not null,
    default_lang        text,
    feed_start_date     date,
    feed_end_date       date,
    feed_version        text,
    feed_contact_email  text,
    feed_contact_url    text,
    check (feed_end_date >= feed_start_date),
    foreign key (feed_id) references feed (feed_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table agency (
    feed_id         bigint not null,
    agency_id       varchar(255) collate utf8mb4_bin,
    agency_name     text   not null,
    agency_url      text   not null,
    agency_timezone text   not null,
    agency_lang     text,
    agency_phone    text,
    agency_fare_url text,
    agency_email    text,
    cemv_support    smallint check (cemv_support between 0 and 2),
    unique (feed_id, agency_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table level (
    feed_id     bigint       not null,
    level_id    varchar(255) collate utf8mb4_bin not null,
    level_index double       not null,
    level_name  text,
    primary key (feed_id, level_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

-- the ids defined by calendar.txt and/or calendar_dates.txt; filled by the loader
create table service (
    feed_id    bigint       not null,
    service_id varchar(255) collate utf8mb4_bin not null,
    primary key (feed_id, service_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table calendar (
    feed_id    bigint       not null,
    service_id varchar(255) collate utf8mb4_bin not null,
    monday     smallint     not null check (monday in (0, 1)),
    tuesday    smallint     not null check (tuesday in (0, 1)),
    wednesday  smallint     not null check (wednesday in (0, 1)),
    thursday   smallint     not null check (thursday in (0, 1)),
    friday     smallint     not null check (friday in (0, 1)),
    saturday   smallint     not null check (saturday in (0, 1)),
    sunday     smallint     not null check (sunday in (0, 1)),
    start_date date         not null,
    end_date   date         not null,
    check (end_date >= start_date),
    primary key (feed_id, service_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, service_id) references service (feed_id, service_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table calendar_date (
    feed_id        bigint       not null,
    service_id     varchar(255) collate utf8mb4_bin not null,
    date           date         not null,
    exception_type smallint     not null check (exception_type in (1, 2)),
    primary key (feed_id, service_id, date),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, service_id) references service (feed_id, service_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table stop (
    feed_id             bigint       not null,
    stop_id             varchar(255) collate utf8mb4_bin not null,
    stop_code           text,
    stop_name           text,
    tts_stop_name       text,
    stop_desc           text,
    stop_lat            double check (stop_lat between -90 and 90),
    stop_lon            double check (stop_lon between -180 and 180),
    zone_id             varchar(255) collate utf8mb4_bin,
    stop_url            text,
    location_type       smallint check (location_type between 0 and 4),
    parent_station      varchar(255) collate utf8mb4_bin,
    stop_timezone       text,
    wheelchair_boarding smallint check (wheelchair_boarding between 0 and 2),
    level_id            varchar(255) collate utf8mb4_bin,
    platform_code       text,
    stop_access         smallint check (stop_access in (0, 1)),
    -- not part of GTFS: the position for spatial functions (st_distance_sphere, st_latitude, ...);
    -- point(x, y) takes the longitude first, even though SRID 4326 text (WKT) is latitude first
    stop_point          point generated always as (
                            if(stop_lat is null or stop_lon is null, null,
                               st_srid(point(stop_lon, stop_lat), 4326))) stored srid 4326,
    -- stops, stations and entrances need a name and a position
    check (coalesce(location_type, 0) in (3, 4)
           or (stop_name is not null and stop_lat is not null and stop_lon is not null)),
    primary key (feed_id, stop_id),
    index stop_parent_station (feed_id, parent_station),
    index stop_level_id (feed_id, level_id),
    index stop_lat_lon (feed_id, stop_lat, stop_lon),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, level_id) references level (feed_id, level_id) on delete cascade,
    foreign key (feed_id, parent_station) references stop (feed_id, stop_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table route (
    feed_id             bigint       not null,
    route_id            varchar(255) collate utf8mb4_bin not null,
    agency_id           varchar(255) collate utf8mb4_bin,
    route_short_name    text,
    route_long_name     text,
    route_desc          text,
    -- not limited to the basic types; extended types (100-1702) are common
    route_type          smallint     not null check (route_type >= 0),
    route_url           text,
    route_color         char(6) check (regexp_like(route_color, '^[0-9A-Fa-f]{6}$')),
    route_text_color    char(6) check (regexp_like(route_text_color, '^[0-9A-Fa-f]{6}$')),
    route_sort_order    integer check (route_sort_order >= 0),
    continuous_pickup   smallint check (continuous_pickup between 0 and 3),
    continuous_drop_off smallint check (continuous_drop_off between 0 and 3),
    network_id          varchar(255) collate utf8mb4_bin,
    cemv_support        smallint check (cemv_support between 0 and 2),
    check (route_short_name is not null or route_long_name is not null),
    primary key (feed_id, route_id),
    index route_agency_id (feed_id, agency_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, agency_id) references agency (feed_id, agency_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table trip (
    feed_id               bigint       not null,
    route_id              varchar(255) collate utf8mb4_bin not null,
    service_id            varchar(255) collate utf8mb4_bin not null,
    trip_id               varchar(255) collate utf8mb4_bin not null,
    trip_headsign         text,
    trip_short_name       text,
    direction_id          smallint check (direction_id in (0, 1)),
    block_id              varchar(255) collate utf8mb4_bin,
    shape_id              varchar(255) collate utf8mb4_bin,
    wheelchair_accessible smallint check (wheelchair_accessible between 0 and 2),
    bikes_allowed         smallint check (bikes_allowed between 0 and 2),
    cars_allowed          smallint check (cars_allowed between 0 and 2),
    safe_duration_factor  double,
    safe_duration_offset  double,
    primary key (feed_id, trip_id),
    index trip_route_id (feed_id, route_id),
    index trip_service_id (feed_id, service_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, route_id) references route (feed_id, route_id) on delete cascade,
    foreign key (feed_id, service_id) references service (feed_id, service_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table stop_time (
    feed_id                      bigint       not null,
    trip_id                      varchar(255) collate utf8mb4_bin not null,
    -- times are seconds since "noon minus 12h"; may be 86400 (24:00:00) or more
    arrival_time                 integer check (arrival_time >= 0),
    departure_time               integer check (departure_time >= 0),
    stop_id                      varchar(255) collate utf8mb4_bin,
    location_group_id            varchar(255) collate utf8mb4_bin,
    location_id                  varchar(255) collate utf8mb4_bin,
    stop_sequence                integer      not null check (stop_sequence >= 0),
    stop_headsign                text,
    start_pickup_drop_off_window integer check (start_pickup_drop_off_window >= 0),
    end_pickup_drop_off_window   integer check (end_pickup_drop_off_window >= 0),
    pickup_type                  smallint check (pickup_type between 0 and 3),
    drop_off_type                smallint check (drop_off_type between 0 and 3),
    continuous_pickup            smallint check (continuous_pickup between 0 and 3),
    continuous_drop_off          smallint check (continuous_drop_off between 0 and 3),
    shape_dist_traveled          double check (shape_dist_traveled >= 0),
    timepoint                    smallint check (timepoint in (0, 1)),
    pickup_booking_rule_id       varchar(255) collate utf8mb4_bin,
    drop_off_booking_rule_id     varchar(255) collate utf8mb4_bin,
    primary key (feed_id, trip_id, stop_sequence),
    -- departures at a stop
    index stop_time_stop_id_departure_time (feed_id, stop_id, departure_time),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, trip_id) references trip (feed_id, trip_id) on delete cascade,
    foreign key (feed_id, stop_id) references stop (feed_id, stop_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table shape (
    feed_id             bigint       not null,
    shape_id            varchar(255) collate utf8mb4_bin not null,
    shape_pt_lat        double       not null check (shape_pt_lat between -90 and 90),
    shape_pt_lon        double       not null check (shape_pt_lon between -180 and 180),
    shape_pt_sequence   integer      not null check (shape_pt_sequence >= 0),
    shape_dist_traveled double check (shape_dist_traveled >= 0),
    primary key (feed_id, shape_id, shape_pt_sequence),
    foreign key (feed_id) references feed (feed_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table frequency (
    feed_id      bigint       not null,
    trip_id      varchar(255) collate utf8mb4_bin not null,
    -- seconds since "noon minus 12h", like stop_time
    start_time   integer      not null check (start_time >= 0),
    end_time     integer      not null check (end_time >= 0),
    headway_secs integer      not null check (headway_secs > 0),
    exact_times  smallint check (exact_times in (0, 1)),
    check (end_time > start_time),
    primary key (feed_id, trip_id, start_time),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, trip_id) references trip (feed_id, trip_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table pathway (
    feed_id                bigint       not null,
    pathway_id             varchar(255) collate utf8mb4_bin not null,
    from_stop_id           varchar(255) collate utf8mb4_bin not null,
    to_stop_id             varchar(255) collate utf8mb4_bin not null,
    pathway_mode           smallint     not null check (pathway_mode between 1 and 7),
    is_bidirectional       smallint     not null check (is_bidirectional in (0, 1)),
    length                 double check (length >= 0),
    traversal_time         integer check (traversal_time > 0),
    stair_count            integer check (stair_count <> 0),
    max_slope              double,
    min_width              double check (min_width > 0),
    signposted_as          text,
    reversed_signposted_as text,
    primary key (feed_id, pathway_id),
    index pathway_from_stop_id (feed_id, from_stop_id),
    index pathway_to_stop_id (feed_id, to_stop_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, from_stop_id) references stop (feed_id, stop_id) on delete cascade,
    foreign key (feed_id, to_stop_id) references stop (feed_id, stop_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table transfer (
    feed_id           bigint   not null,
    from_stop_id      varchar(255) collate utf8mb4_bin,
    to_stop_id        varchar(255) collate utf8mb4_bin,
    from_route_id     varchar(255) collate utf8mb4_bin,
    to_route_id       varchar(255) collate utf8mb4_bin,
    from_trip_id      varchar(255) collate utf8mb4_bin,
    to_trip_id        varchar(255) collate utf8mb4_bin,
    -- Required, but empty means 0 (recommended transfer point), so nullable
    transfer_type     smallint check (transfer_type between 0 and 5),
    min_transfer_time integer check (min_transfer_time >= 0),
    -- a minimum time is required for timed transfers
    check (transfer_type <> 2 or min_transfer_time is not null),
    index transfer_from_stop_id (feed_id, from_stop_id),
    index transfer_to_stop_id (feed_id, to_stop_id),
    index transfer_from_route_id (feed_id, from_route_id),
    index transfer_to_route_id (feed_id, to_route_id),
    index transfer_from_trip_id (feed_id, from_trip_id),
    index transfer_to_trip_id (feed_id, to_trip_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, from_stop_id) references stop (feed_id, stop_id) on delete cascade,
    foreign key (feed_id, to_stop_id) references stop (feed_id, stop_id) on delete cascade,
    foreign key (feed_id, from_route_id) references route (feed_id, route_id) on delete cascade,
    foreign key (feed_id, to_route_id) references route (feed_id, route_id) on delete cascade,
    foreign key (feed_id, from_trip_id) references trip (feed_id, trip_id) on delete cascade,
    foreign key (feed_id, to_trip_id) references trip (feed_id, trip_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

create table fare_attribute (
    feed_id           bigint       not null,
    fare_id           varchar(255) collate utf8mb4_bin not null,
    -- the spec type is Non-negative float
    price             double       not null check (price >= 0),
    currency_type     char(3)      not null check (regexp_like(currency_type, '^[A-Z]{3}$', 'c')),
    payment_method    smallint     not null check (payment_method in (0, 1)),
    -- Required, but an empty value means unlimited transfers, so nullable
    transfers         smallint check (transfers between 0 and 2),
    agency_id         varchar(255) collate utf8mb4_bin,
    transfer_duration integer check (transfer_duration >= 0),
    primary key (feed_id, fare_id),
    index fare_attribute_agency_id (feed_id, agency_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, agency_id) references agency (feed_id, agency_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;

-- origin_id, destination_id and contains_id refer to stop.zone_id, which is not unique; no foreign keys
create table fare_rule (
    feed_id        bigint       not null,
    fare_id        varchar(255) collate utf8mb4_bin not null,
    route_id       varchar(255) collate utf8mb4_bin,
    origin_id      varchar(255) collate utf8mb4_bin,
    destination_id varchar(255) collate utf8mb4_bin,
    contains_id    varchar(255) collate utf8mb4_bin,
    index fare_rule_fare_id (feed_id, fare_id),
    index fare_rule_route_id (feed_id, route_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, fare_id) references fare_attribute (feed_id, fare_id) on delete cascade,
    foreign key (feed_id, route_id) references route (feed_id, route_id) on delete cascade
) engine = InnoDB default charset = utf8mb4;
