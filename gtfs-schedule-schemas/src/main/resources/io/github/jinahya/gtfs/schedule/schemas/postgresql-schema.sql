-- GTFS Schedule schema for PostgreSQL 15+ with PostGIS 3.
-- Mapping rules, covered files and the implemented spec revision: see gtfs-schedule-schemas/README.md.
--
-- A fixed schema, not a migration: to follow a new spec revision, drop the tables, run the new schema, and
-- reload the feeds.

-- for stop.stop_point and the shape_line view
create extension if not exists postgis;

-- not part of GTFS: a publisher's feed, e.g. one agency's GTFS URL, with its current dataset
create table feed_source (
    feed_source_id  bigint generated always as identity primary key,
    name            text not null,
    url             text,
    -- the feed in use; should be one of this source's feeds
    current_feed_id bigint
);

-- not part of GTFS: one loaded dataset (zip)
create table feed (
    feed_id        bigint generated always as identity primary key,
    feed_source_id bigint,
    -- where this zip was fetched from
    source_url     text,
    -- SHA-256 of the zip in lower-case hex; identifies the content, even when a URL later serves another file
    sha256         char(64) check (sha256 ~ '^[0-9a-f]{64}$'),
    loaded_at      timestamptz not null default now(),
    -- the same content is loaded once per source
    unique (feed_source_id, sha256),
    foreign key (feed_source_id) references feed_source (feed_source_id) on delete cascade
);

create index feed_feed_source_id on feed (feed_source_id);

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
);

create table agency (
    feed_id         bigint not null,
    agency_id       varchar(255),
    agency_name     text   not null,
    agency_url      text   not null,
    agency_timezone text   not null,
    agency_lang     text,
    agency_phone    text,
    agency_fare_url text,
    agency_email    text,
    cemv_support    smallint check (cemv_support between 0 and 2),
    unique nulls not distinct (feed_id, agency_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade
);

create table level (
    feed_id     bigint           not null,
    level_id    varchar(255)     not null,
    level_index double precision not null,
    level_name  text,
    primary key (feed_id, level_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade
);

-- the ids defined by calendar.txt and/or calendar_dates.txt; filled by the loader
create table service (
    feed_id    bigint       not null,
    service_id varchar(255) not null,
    primary key (feed_id, service_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade
);

create table calendar (
    feed_id    bigint       not null,
    service_id varchar(255) not null,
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
    foreign key (feed_id, service_id) references service (feed_id, service_id)
        on delete cascade deferrable initially immediate
);

create table calendar_date (
    feed_id        bigint       not null,
    service_id     varchar(255) not null,
    date           date         not null,
    exception_type smallint     not null check (exception_type in (1, 2)),
    primary key (feed_id, service_id, date),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, service_id) references service (feed_id, service_id)
        on delete cascade deferrable initially immediate
);

create table stop (
    feed_id             bigint       not null,
    stop_id             varchar(255) not null,
    stop_code           text,
    stop_name           text,
    tts_stop_name       text,
    stop_desc           text,
    stop_lat            double precision check (stop_lat between -90 and 90),
    stop_lon            double precision check (stop_lon between -180 and 180),
    zone_id             varchar(255),
    stop_url            text,
    location_type       smallint check (location_type between 0 and 4),
    parent_station      varchar(255),
    stop_timezone       text,
    wheelchair_boarding smallint check (wheelchair_boarding between 0 and 2),
    level_id            varchar(255),
    platform_code       text,
    stop_access         smallint check (stop_access in (0, 1)),
    -- not part of GTFS: the position for spatial queries; geography, so distances are in meters
    stop_point          geography(Point, 4326) generated always as (
                            case
                                when stop_lat is not null and stop_lon is not null
                                    then st_setsrid(st_makepoint(stop_lon, stop_lat), 4326)::geography
                            end) stored,
    -- stops, stations and entrances need a name and a position
    check (coalesce(location_type, 0) in (3, 4)
           or (stop_name is not null and stop_lat is not null and stop_lon is not null)),
    -- entrances, generic nodes and boarding areas need a parent; stations must not have one
    check (coalesce(location_type, 0) not in (2, 3, 4) or parent_station is not null),
    check (coalesce(location_type, 0) <> 1 or parent_station is null),
    primary key (feed_id, stop_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, level_id) references level (feed_id, level_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, parent_station) references stop (feed_id, stop_id)
        on delete cascade deferrable initially immediate
);

create index stop_parent_station on stop (feed_id, parent_station);
create index stop_level_id on stop (feed_id, level_id);
create index stop_stop_point on stop using gist (stop_point);

create table route (
    feed_id             bigint       not null,
    route_id            varchar(255) not null,
    agency_id           varchar(255),
    route_short_name    text,
    route_long_name     text,
    route_desc          text,
    -- not limited to the basic types; extended types (100-1702) are common
    route_type          smallint     not null check (route_type >= 0),
    route_url           text,
    route_color         char(6) check (route_color ~ '^[0-9A-Fa-f]{6}$'),
    route_text_color    char(6) check (route_text_color ~ '^[0-9A-Fa-f]{6}$'),
    route_sort_order    integer check (route_sort_order >= 0),
    continuous_pickup   smallint check (continuous_pickup between 0 and 3),
    continuous_drop_off smallint check (continuous_drop_off between 0 and 3),
    network_id          varchar(255),
    cemv_support        smallint check (cemv_support between 0 and 2),
    check (route_short_name is not null or route_long_name is not null),
    primary key (feed_id, route_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, agency_id) references agency (feed_id, agency_id)
        on delete cascade deferrable initially immediate
);

create index route_agency_id on route (feed_id, agency_id);

create table trip (
    feed_id               bigint       not null,
    route_id              varchar(255) not null,
    service_id            varchar(255) not null,
    trip_id               varchar(255) not null,
    trip_headsign         text,
    trip_short_name       text,
    direction_id          smallint check (direction_id in (0, 1)),
    block_id              varchar(255),
    shape_id              varchar(255),
    wheelchair_accessible smallint check (wheelchair_accessible between 0 and 2),
    bikes_allowed         smallint check (bikes_allowed between 0 and 2),
    cars_allowed          smallint check (cars_allowed between 0 and 2),
    safe_duration_factor  double precision,
    safe_duration_offset  double precision,
    primary key (feed_id, trip_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, route_id) references route (feed_id, route_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, service_id) references service (feed_id, service_id)
        on delete cascade deferrable initially immediate
);

create index trip_route_id on trip (feed_id, route_id);
create index trip_service_id on trip (feed_id, service_id);

create table stop_time (
    feed_id                      bigint       not null,
    trip_id                      varchar(255) not null,
    -- times are seconds since "noon minus 12h"; may be 86400 (24:00:00) or more
    arrival_time                 integer check (arrival_time >= 0),
    departure_time               integer check (departure_time >= 0),
    stop_id                      varchar(255),
    location_group_id            varchar(255),
    location_id                  varchar(255),
    stop_sequence                integer      not null check (stop_sequence >= 0),
    stop_headsign                text,
    start_pickup_drop_off_window integer check (start_pickup_drop_off_window >= 0),
    end_pickup_drop_off_window   integer check (end_pickup_drop_off_window >= 0),
    pickup_type                  smallint check (pickup_type between 0 and 3),
    drop_off_type                smallint check (drop_off_type between 0 and 3),
    continuous_pickup            smallint check (continuous_pickup between 0 and 3),
    continuous_drop_off          smallint check (continuous_drop_off between 0 and 3),
    shape_dist_traveled          double precision check (shape_dist_traveled >= 0),
    timepoint                    smallint check (timepoint in (0, 1)),
    pickup_booking_rule_id       varchar(255),
    drop_off_booking_rule_id     varchar(255),
    -- exactly one of a stop, a location group or a location
    check (num_nonnulls(stop_id, location_group_id, location_id) = 1),
    primary key (feed_id, trip_id, stop_sequence),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, trip_id) references trip (feed_id, trip_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, stop_id) references stop (feed_id, stop_id)
        on delete cascade deferrable initially immediate
);

-- departures at a stop
create index stop_time_stop_id_departure_time on stop_time (feed_id, stop_id, departure_time);

create table shape (
    feed_id             bigint           not null,
    shape_id            varchar(255)     not null,
    shape_pt_lat        double precision not null check (shape_pt_lat between -90 and 90),
    shape_pt_lon        double precision not null check (shape_pt_lon between -180 and 180),
    shape_pt_sequence   integer          not null check (shape_pt_sequence >= 0),
    shape_dist_traveled double precision check (shape_dist_traveled >= 0),
    primary key (feed_id, shape_id, shape_pt_sequence),
    foreign key (feed_id) references feed (feed_id) on delete cascade
);

-- not part of GTFS: each shape as one line, with its points in shape_pt_sequence order
create view shape_line as
select feed_id,
       shape_id,
       st_makeline(st_setsrid(st_makepoint(shape_pt_lon, shape_pt_lat), 4326) order by shape_pt_sequence) as geom
from shape
group by feed_id, shape_id;

create table frequency (
    feed_id      bigint       not null,
    trip_id      varchar(255) not null,
    -- seconds since "noon minus 12h", like stop_time
    start_time   integer      not null check (start_time >= 0),
    end_time     integer      not null check (end_time >= 0),
    headway_secs integer      not null check (headway_secs > 0),
    exact_times  smallint check (exact_times in (0, 1)),
    check (end_time > start_time),
    primary key (feed_id, trip_id, start_time),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, trip_id) references trip (feed_id, trip_id)
        on delete cascade deferrable initially immediate
);

create table pathway (
    feed_id                bigint       not null,
    pathway_id             varchar(255) not null,
    from_stop_id           varchar(255) not null,
    to_stop_id             varchar(255) not null,
    pathway_mode           smallint     not null check (pathway_mode between 1 and 7),
    is_bidirectional       smallint     not null check (is_bidirectional in (0, 1)),
    length                 double precision check (length >= 0),
    traversal_time         integer check (traversal_time > 0),
    stair_count            integer check (stair_count <> 0),
    max_slope              double precision,
    min_width              double precision check (min_width > 0),
    signposted_as          text,
    reversed_signposted_as text,
    primary key (feed_id, pathway_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, from_stop_id) references stop (feed_id, stop_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, to_stop_id) references stop (feed_id, stop_id)
        on delete cascade deferrable initially immediate
);

create index pathway_from_stop_id on pathway (feed_id, from_stop_id);
create index pathway_to_stop_id on pathway (feed_id, to_stop_id);

-- the spec's primary key is all six from/to columns, all nullable
create table transfer (
    feed_id           bigint   not null,
    from_stop_id      varchar(255),
    to_stop_id        varchar(255),
    from_route_id     varchar(255),
    to_route_id       varchar(255),
    from_trip_id      varchar(255),
    to_trip_id        varchar(255),
    -- Required, but empty means 0 (recommended transfer point), so nullable
    transfer_type     smallint check (transfer_type between 0 and 5),
    min_transfer_time integer check (min_transfer_time >= 0),
    -- a minimum time is required for timed transfers
    check (transfer_type <> 2 or min_transfer_time is not null),
    -- stops are required for transfer types 0 (or empty), 1, 2 and 3; trips for 4 and 5 (in-seat transfers)
    check (coalesce(transfer_type, 0) not in (0, 1, 2, 3) or (from_stop_id is not null and to_stop_id is not null)),
    check (transfer_type not in (4, 5) or (from_trip_id is not null and to_trip_id is not null)),
    unique nulls not distinct (feed_id, from_stop_id, to_stop_id, from_route_id, to_route_id, from_trip_id,
                               to_trip_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, from_stop_id) references stop (feed_id, stop_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, to_stop_id) references stop (feed_id, stop_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, from_route_id) references route (feed_id, route_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, to_route_id) references route (feed_id, route_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, from_trip_id) references trip (feed_id, trip_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, to_trip_id) references trip (feed_id, trip_id)
        on delete cascade deferrable initially immediate
);

create index transfer_to_stop_id on transfer (feed_id, to_stop_id);
create index transfer_from_route_id on transfer (feed_id, from_route_id);
create index transfer_to_route_id on transfer (feed_id, to_route_id);
create index transfer_from_trip_id on transfer (feed_id, from_trip_id);
create index transfer_to_trip_id on transfer (feed_id, to_trip_id);

create table fare_attribute (
    feed_id           bigint           not null,
    fare_id           varchar(255)     not null,
    -- the spec type is Non-negative float
    price             double precision not null check (price >= 0),
    currency_type     char(3)          not null check (currency_type ~ '^[A-Z]{3}$'),
    payment_method    smallint         not null check (payment_method in (0, 1)),
    -- Required, but an empty value means unlimited transfers, so nullable
    transfers         smallint check (transfers between 0 and 2),
    agency_id         varchar(255),
    transfer_duration integer check (transfer_duration >= 0),
    primary key (feed_id, fare_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, agency_id) references agency (feed_id, agency_id)
        on delete cascade deferrable initially immediate
);

create index fare_attribute_agency_id on fare_attribute (feed_id, agency_id);

-- origin_id, destination_id and contains_id refer to stop.zone_id, which is not unique; no foreign keys
create table fare_rule (
    feed_id        bigint       not null,
    fare_id        varchar(255) not null,
    route_id       varchar(255),
    origin_id      varchar(255),
    destination_id varchar(255),
    contains_id    varchar(255),
    -- the spec's primary key is all columns
    unique nulls not distinct (feed_id, fare_id, route_id, origin_id, destination_id, contains_id),
    foreign key (feed_id) references feed (feed_id) on delete cascade,
    foreign key (feed_id, fare_id) references fare_attribute (feed_id, fare_id)
        on delete cascade deferrable initially immediate,
    foreign key (feed_id, route_id) references route (feed_id, route_id)
        on delete cascade deferrable initially immediate
);

create index fare_rule_route_id on fare_rule (feed_id, route_id);
