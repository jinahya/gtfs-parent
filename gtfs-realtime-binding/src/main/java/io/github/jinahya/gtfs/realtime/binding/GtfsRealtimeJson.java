package io.github.jinahya.gtfs.realtime.binding;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.util.JsonFormat;
import com.google.transit.realtime.GtfsRealtime;

/**
 * Converts {@link GtfsRealtime.FeedMessage}s, of MobilityData's {@code org.mobilitydata:gtfs-realtime-bindings}, to and
 * from JSON.
 * <p>
 * JSON names are the field names of {@code gtfs-realtime.proto} ({@code trip_update}, {@code start_date}, ...), as in
 * the specification, not protobuf's default lowerCamelCase names. Parsing accepts both.
 * <p>
 * Requires {@code com.google.protobuf:protobuf-java-util}, an optional dependency of this module.
 */
public final class GtfsRealtimeJson {

    private static final JsonFormat.Printer PRINTER = JsonFormat.printer().preservingProtoFieldNames();

    private static final JsonFormat.Parser PARSER = JsonFormat.parser();

    /**
     * Returns the JSON of the specified message.
     *
     * @param message the message.
     * @return the JSON of {@code message}.
     */
    public static String toJson(final GtfsRealtime.FeedMessage message) {
        try {
            return PRINTER.print(message);
        } catch (final InvalidProtocolBufferException ipbe) {
            // only for Any fields with unknown types, which gtfs-realtime.proto has none of
            throw new IllegalStateException(ipbe);
        }
    }

    /**
     * Parses the specified JSON into a message.
     *
     * @param json the JSON.
     * @return a message parsed from {@code json}.
     * @throws InvalidProtocolBufferException if {@code json} is not a valid feed message.
     */
    public static GtfsRealtime.FeedMessage fromJson(final String json) throws InvalidProtocolBufferException {
        final GtfsRealtime.FeedMessage.Builder builder = GtfsRealtime.FeedMessage.newBuilder();
        PARSER.merge(json, builder);
        return builder.build();
    }

    private GtfsRealtimeJson() {
        throw new AssertionError("instantiation is not allowed");
    }
}
