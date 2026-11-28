package io.github.jinahya.gtfs.realtime.binding;

import com.google.transit.realtime.GtfsRealtime.Alert;
import com.google.transit.realtime.GtfsRealtime.EntitySelector;
import com.google.transit.realtime.GtfsRealtime.FeedEntity;
import com.google.transit.realtime.GtfsRealtime.FeedHeader;
import com.google.transit.realtime.GtfsRealtime.FeedMessage;
import com.google.transit.realtime.GtfsRealtime.Position;
import com.google.transit.realtime.GtfsRealtime.TranslatedString;
import com.google.transit.realtime.GtfsRealtime.TripDescriptor;
import com.google.transit.realtime.GtfsRealtime.TripUpdate;
import com.google.transit.realtime.GtfsRealtime.VehiclePosition;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the generated classes with a feed referring to the trips and stops of the official Schedule sample feed.
 */
class GtfsRealtimeTest {

    /**
     * A feed with one entity of each type: a trip update, a vehicle position and an alert.
     */
    static FeedMessage feed() {
        final TripDescriptor trip = TripDescriptor.newBuilder()
                .setTripId("STBA")
                .setRouteId("STBA")
                .setStartDate("20070604")
                .setScheduleRelationship(TripDescriptor.ScheduleRelationship.SCHEDULED)
                .build();
        return FeedMessage.newBuilder()
                .setHeader(FeedHeader.newBuilder()
                                   .setGtfsRealtimeVersion("2.0")
                                   .setIncrementality(FeedHeader.Incrementality.FULL_DATASET)
                                   .setTimestamp(1_180_958_400L))
                .addEntity(FeedEntity.newBuilder()
                                   .setId("trip-update-STBA")
                                   .setTripUpdate(TripUpdate.newBuilder()
                                                          .setTrip(trip)
                                                          .addStopTimeUpdate(
                                                                  TripUpdate.StopTimeUpdate.newBuilder()
                                                                          .setStopSequence(2)
                                                                          .setStopId("BEATTY_AIRPORT")
                                                                          .setArrival(
                                                                                  TripUpdate.StopTimeEvent.newBuilder()
                                                                                          .setDelay(180)))))
                .addEntity(FeedEntity.newBuilder()
                                   .setId("vehicle-1")
                                   .setVehicle(VehiclePosition.newBuilder()
                                                       .setTrip(trip)
                                                       .setPosition(Position.newBuilder()
                                                                            .setLatitude(36.8f)
                                                                            .setLongitude(-116.8f))
                                                       .setCurrentStatus(
                                                               VehiclePosition.VehicleStopStatus.IN_TRANSIT_TO)
                                                       .setStopId("BEATTY_AIRPORT")))
                .addEntity(FeedEntity.newBuilder()
                                   .setId("alert-1")
                                   .setAlert(Alert.newBuilder()
                                                     .addInformedEntity(EntitySelector.newBuilder()
                                                                                .setStopId("BEATTY_AIRPORT"))
                                                     .setCause(Alert.Cause.CONSTRUCTION)
                                                     .setEffect(Alert.Effect.DETOUR)
                                                     .setHeaderText(TranslatedString.newBuilder().addTranslation(
                                                             TranslatedString.Translation.newBuilder()
                                                                     .setLanguage("en")
                                                                     .setText("Stop moved")))))
                .build();
    }

    @Test
    void binary_roundTrips() throws Exception {
        final FeedMessage expected = feed();
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        expected.writeTo(output);
        final FeedMessage actual = FeedMessage.parseFrom(new ByteArrayInputStream(output.toByteArray()));
        assertEquals(expected, actual);
        assertEquals(180, actual.getEntity(0).getTripUpdate().getStopTimeUpdate(0).getArrival().getDelay());
    }

    @Test
    void binary_rejectsMissingRequiredHeader() {
        // header is required in proto2
        assertThrows(Exception.class, () -> FeedMessage.newBuilder().build());
        final byte[] bytes = FeedMessage.newBuilder().buildPartial().toByteArray();
        assertThrows(Exception.class, () -> FeedMessage.parseFrom(bytes));
    }

    @Test
    void json_usesSpecFieldNames() throws Exception {
        final FeedMessage expected = feed();
        final String json = GtfsRealtimeJson.toJson(expected);
        for (final String name : new String[] {
                "gtfs_realtime_version", "trip_update", "stop_time_update", "stop_sequence", "start_date",
                "informed_entity", "header_text", "current_status"}) {
            assertTrue(json.contains('"' + name + '"'), () -> name + " not in " + json);
        }
        assertFalse(json.contains("\"tripUpdate\""), json);
        assertTrue(json.contains("\"FULL_DATASET\""), json); // enums by name
        assertEquals(expected, GtfsRealtimeJson.fromJson(json));
    }

    @Test
    void json_acceptsLowerCamelCaseNames() throws Exception {
        final String json = """
                {"header": {"gtfsRealtimeVersion": "2.0"},
                 "entity": [{"id": "1", "tripUpdate": {"trip": {"tripId": "STBA"}}}]}
                """;
        final FeedMessage message = GtfsRealtimeJson.fromJson(json);
        assertEquals("STBA", message.getEntity(0).getTripUpdate().getTrip().getTripId());
    }
}
