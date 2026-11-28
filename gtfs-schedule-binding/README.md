# gtfs-schedule-binding

Java classes for the files of [GTFS Schedule](https://gtfs.org/documentation/schedule/reference/), with CSV reading and
writing, and Jakarta XML Binding / Jakarta JSON Binding annotations.

## Spec revision

Implements GTFS Schedule as of google/transit commit
[`9e5344c`](https://github.com/google/transit/blob/9e5344c220525ede6815d941ce0f14d64810fb7d/gtfs/spec/en/reference.md)
(2026-11-24), which includes the [revisions](https://gtfs.org/documentation/schedule/change-history/revision-history)
up to November 2026.

All files of that revision have a class, except `locations.geojson`. Field names, types and presence match the spec's
field tables (each field's javadoc states them).

## Classes

- One class per file, named in singular CamelCase: `stops.txt` → `Stop`, `stop_times.txt` → `StopTime`.
- One property per field. Each class has `FILE_NAME`, a `COLUMN_NAME_...` constant per field, and `COLUMN_NAMES` in
  spec order.
- `GtfsFiles.TYPES` maps every file name to its class.
- Values are kept as in the file: IDs, dates and times are `String`s. Times may be `24:00:00` or later.

## Names in CSV, XML and JSON

Every format uses the spec's names.

| Format | Example                                                                                         |
|--------|-------------------------------------------------------------------------------------------------|
| CSV    | `feed_publisher_name` (the header of `feed_info.txt`)                                           |
| XML    | `<gtfs:feed_info xmlns:gtfs="https://jinahya.github.io/gtfs/schedule"><gtfs:feed_publisher_name>` |
| JSON   | `{"feed_publisher_name": ...}`                                                                  |

- XML elements are in the `https://jinahya.github.io/gtfs/schedule` namespace, with the preferred prefix `gtfs`. Root
  elements are the singular snake_case names of the classes (`feed_info`, `stop_time`).
- Fields are mapped with `@XmlElement(name = COLUMN_NAME_...)` and `@JsonbProperty(COLUMN_NAME_...)`, so no
  `JsonbConfig` naming strategy is needed.

## CSV

`GtfsCsvMapper` reads leniently (unknown columns are ignored, a BOM is tolerated) and writes strictly (spec column
order). `GtfsZip` reads and writes the files of a feed zip.
