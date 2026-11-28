package io.github.jinahya.gtfs.schedule.binding;

import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;
import java.util.Objects;

/**
 * A row of {@value #FILE_NAME}.
 *
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#stop_timestxt">stop_times.txt</a>
 */
@XmlRootElement(name = "stop_time")
@XmlAccessorType(XmlAccessType.FIELD)
public class StopTime {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "stop_times.txt";

    /**
     * The column name of the {@code trip_id} field.
     */
    public static final String COLUMN_NAME_TRIP_ID = "trip_id";

    /**
     * The column name of the {@code arrival_time} field.
     */
    public static final String COLUMN_NAME_ARRIVAL_TIME = "arrival_time";

    /**
     * The column name of the {@code departure_time} field.
     */
    public static final String COLUMN_NAME_DEPARTURE_TIME = "departure_time";

    /**
     * The column name of the {@code stop_id} field.
     */
    public static final String COLUMN_NAME_STOP_ID = "stop_id";

    /**
     * The column name of the {@code location_group_id} field.
     */
    public static final String COLUMN_NAME_LOCATION_GROUP_ID = "location_group_id";

    /**
     * The column name of the {@code location_id} field.
     */
    public static final String COLUMN_NAME_LOCATION_ID = "location_id";

    /**
     * The column name of the {@code stop_sequence} field.
     */
    public static final String COLUMN_NAME_STOP_SEQUENCE = "stop_sequence";

    /**
     * The column name of the {@code stop_headsign} field.
     */
    public static final String COLUMN_NAME_STOP_HEADSIGN = "stop_headsign";

    /**
     * The column name of the {@code start_pickup_drop_off_window} field.
     */
    public static final String COLUMN_NAME_START_PICKUP_DROP_OFF_WINDOW = "start_pickup_drop_off_window";

    /**
     * The column name of the {@code end_pickup_drop_off_window} field.
     */
    public static final String COLUMN_NAME_END_PICKUP_DROP_OFF_WINDOW = "end_pickup_drop_off_window";

    /**
     * The column name of the {@code pickup_type} field.
     */
    public static final String COLUMN_NAME_PICKUP_TYPE = "pickup_type";

    /**
     * The column name of the {@code drop_off_type} field.
     */
    public static final String COLUMN_NAME_DROP_OFF_TYPE = "drop_off_type";

    /**
     * The column name of the {@code continuous_pickup} field.
     */
    public static final String COLUMN_NAME_CONTINUOUS_PICKUP = "continuous_pickup";

    /**
     * The column name of the {@code continuous_drop_off} field.
     */
    public static final String COLUMN_NAME_CONTINUOUS_DROP_OFF = "continuous_drop_off";

    /**
     * The column name of the {@code shape_dist_traveled} field.
     */
    public static final String COLUMN_NAME_SHAPE_DIST_TRAVELED = "shape_dist_traveled";

    /**
     * The column name of the {@code timepoint} field.
     */
    public static final String COLUMN_NAME_TIMEPOINT = "timepoint";

    /**
     * The column name of the {@code pickup_booking_rule_id} field.
     */
    public static final String COLUMN_NAME_PICKUP_BOOKING_RULE_ID = "pickup_booking_rule_id";

    /**
     * The column name of the {@code drop_off_booking_rule_id} field.
     */
    public static final String COLUMN_NAME_DROP_OFF_BOOKING_RULE_ID = "drop_off_booking_rule_id";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_TRIP_ID, COLUMN_NAME_ARRIVAL_TIME, COLUMN_NAME_DEPARTURE_TIME, COLUMN_NAME_STOP_ID, COLUMN_NAME_LOCATION_GROUP_ID, COLUMN_NAME_LOCATION_ID, COLUMN_NAME_STOP_SEQUENCE, COLUMN_NAME_STOP_HEADSIGN, COLUMN_NAME_START_PICKUP_DROP_OFF_WINDOW, COLUMN_NAME_END_PICKUP_DROP_OFF_WINDOW, COLUMN_NAME_PICKUP_TYPE, COLUMN_NAME_DROP_OFF_TYPE, COLUMN_NAME_CONTINUOUS_PICKUP, COLUMN_NAME_CONTINUOUS_DROP_OFF, COLUMN_NAME_SHAPE_DIST_TRAVELED, COLUMN_NAME_TIMEPOINT, COLUMN_NAME_PICKUP_BOOKING_RULE_ID, COLUMN_NAME_DROP_OFF_BOOKING_RULE_ID);

    /**
     * Creates a new instance.
     */
    public StopTime() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "tripId=" + tripId +
               ",arrivalTime=" + arrivalTime +
               ",departureTime=" + departureTime +
               ",stopId=" + stopId +
               ",locationGroupId=" + locationGroupId +
               ",locationId=" + locationId +
               ",stopSequence=" + stopSequence +
               ",stopHeadsign=" + stopHeadsign +
               ",startPickupDropOffWindow=" + startPickupDropOffWindow +
               ",endPickupDropOffWindow=" + endPickupDropOffWindow +
               ",pickupType=" + pickupType +
               ",dropOffType=" + dropOffType +
               ",continuousPickup=" + continuousPickup +
               ",continuousDropOff=" + continuousDropOff +
               ",shapeDistTraveled=" + shapeDistTraveled +
               ",timepoint=" + timepoint +
               ",pickupBookingRuleId=" + pickupBookingRuleId +
               ",dropOffBookingRuleId=" + dropOffBookingRuleId +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StopTime that)) {
            return false;
        }
        return Objects.equals(tripId, that.tripId) &&
               Objects.equals(arrivalTime, that.arrivalTime) &&
               Objects.equals(departureTime, that.departureTime) &&
               Objects.equals(stopId, that.stopId) &&
               Objects.equals(locationGroupId, that.locationGroupId) &&
               Objects.equals(locationId, that.locationId) &&
               Objects.equals(stopSequence, that.stopSequence) &&
               Objects.equals(stopHeadsign, that.stopHeadsign) &&
               Objects.equals(startPickupDropOffWindow, that.startPickupDropOffWindow) &&
               Objects.equals(endPickupDropOffWindow, that.endPickupDropOffWindow) &&
               Objects.equals(pickupType, that.pickupType) &&
               Objects.equals(dropOffType, that.dropOffType) &&
               Objects.equals(continuousPickup, that.continuousPickup) &&
               Objects.equals(continuousDropOff, that.continuousDropOff) &&
               Objects.equals(shapeDistTraveled, that.shapeDistTraveled) &&
               Objects.equals(timepoint, that.timepoint) &&
               Objects.equals(pickupBookingRuleId, that.pickupBookingRuleId) &&
               Objects.equals(dropOffBookingRuleId, that.dropOffBookingRuleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tripId, arrivalTime, departureTime, stopId, locationGroupId, locationId, stopSequence, stopHeadsign, startPickupDropOffWindow, endPickupDropOffWindow, pickupType, dropOffType, continuousPickup, continuousDropOff, shapeDistTraveled, timepoint, pickupBookingRuleId, dropOffBookingRuleId);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TRIP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRIP_ID} field.
     */
    public String getTripId() {
        return tripId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRIP_ID} field with specified value.
     *
     * @param tripId new value for the {@value #COLUMN_NAME_TRIP_ID} field.
     */
    public void setTripId(final String tripId) {
        this.tripId = tripId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ARRIVAL_TIME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ARRIVAL_TIME} field.
     */
    public String getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ARRIVAL_TIME} field with specified value.
     *
     * @param arrivalTime new value for the {@value #COLUMN_NAME_ARRIVAL_TIME} field.
     */
    public void setArrivalTime(final String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_DEPARTURE_TIME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DEPARTURE_TIME} field.
     */
    public String getDepartureTime() {
        return departureTime;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DEPARTURE_TIME} field with specified value.
     *
     * @param departureTime new value for the {@value #COLUMN_NAME_DEPARTURE_TIME} field.
     */
    public void setDepartureTime(final String departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_ID} field.
     */
    public String getStopId() {
        return stopId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_ID} field with specified value.
     *
     * @param stopId new value for the {@value #COLUMN_NAME_STOP_ID} field.
     */
    public void setStopId(final String stopId) {
        this.stopId = stopId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LOCATION_GROUP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LOCATION_GROUP_ID} field.
     */
    public String getLocationGroupId() {
        return locationGroupId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LOCATION_GROUP_ID} field with specified value.
     *
     * @param locationGroupId new value for the {@value #COLUMN_NAME_LOCATION_GROUP_ID} field.
     */
    public void setLocationGroupId(final String locationGroupId) {
        this.locationGroupId = locationGroupId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LOCATION_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LOCATION_ID} field.
     */
    public String getLocationId() {
        return locationId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LOCATION_ID} field with specified value.
     *
     * @param locationId new value for the {@value #COLUMN_NAME_LOCATION_ID} field.
     */
    public void setLocationId(final String locationId) {
        this.locationId = locationId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_SEQUENCE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_SEQUENCE} field.
     */
    public Integer getStopSequence() {
        return stopSequence;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_SEQUENCE} field with specified value.
     *
     * @param stopSequence new value for the {@value #COLUMN_NAME_STOP_SEQUENCE} field.
     */
    public void setStopSequence(final Integer stopSequence) {
        this.stopSequence = stopSequence;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_HEADSIGN} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_HEADSIGN} field.
     */
    public String getStopHeadsign() {
        return stopHeadsign;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_HEADSIGN} field with specified value.
     *
     * @param stopHeadsign new value for the {@value #COLUMN_NAME_STOP_HEADSIGN} field.
     */
    public void setStopHeadsign(final String stopHeadsign) {
        this.stopHeadsign = stopHeadsign;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_START_PICKUP_DROP_OFF_WINDOW} field.
     *
     * @return current value of the {@value #COLUMN_NAME_START_PICKUP_DROP_OFF_WINDOW} field.
     */
    public String getStartPickupDropOffWindow() {
        return startPickupDropOffWindow;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_START_PICKUP_DROP_OFF_WINDOW} field with specified value.
     *
     * @param startPickupDropOffWindow new value for the {@value #COLUMN_NAME_START_PICKUP_DROP_OFF_WINDOW} field.
     */
    public void setStartPickupDropOffWindow(final String startPickupDropOffWindow) {
        this.startPickupDropOffWindow = startPickupDropOffWindow;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_END_PICKUP_DROP_OFF_WINDOW} field.
     *
     * @return current value of the {@value #COLUMN_NAME_END_PICKUP_DROP_OFF_WINDOW} field.
     */
    public String getEndPickupDropOffWindow() {
        return endPickupDropOffWindow;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_END_PICKUP_DROP_OFF_WINDOW} field with specified value.
     *
     * @param endPickupDropOffWindow new value for the {@value #COLUMN_NAME_END_PICKUP_DROP_OFF_WINDOW} field.
     */
    public void setEndPickupDropOffWindow(final String endPickupDropOffWindow) {
        this.endPickupDropOffWindow = endPickupDropOffWindow;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PICKUP_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PICKUP_TYPE} field.
     */
    public Integer getPickupType() {
        return pickupType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PICKUP_TYPE} field with specified value.
     *
     * @param pickupType new value for the {@value #COLUMN_NAME_PICKUP_TYPE} field.
     */
    public void setPickupType(final Integer pickupType) {
        this.pickupType = pickupType;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_DROP_OFF_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DROP_OFF_TYPE} field.
     */
    public Integer getDropOffType() {
        return dropOffType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DROP_OFF_TYPE} field with specified value.
     *
     * @param dropOffType new value for the {@value #COLUMN_NAME_DROP_OFF_TYPE} field.
     */
    public void setDropOffType(final Integer dropOffType) {
        this.dropOffType = dropOffType;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_CONTINUOUS_PICKUP} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CONTINUOUS_PICKUP} field.
     */
    public Integer getContinuousPickup() {
        return continuousPickup;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CONTINUOUS_PICKUP} field with specified value.
     *
     * @param continuousPickup new value for the {@value #COLUMN_NAME_CONTINUOUS_PICKUP} field.
     */
    public void setContinuousPickup(final Integer continuousPickup) {
        this.continuousPickup = continuousPickup;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_CONTINUOUS_DROP_OFF} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CONTINUOUS_DROP_OFF} field.
     */
    public Integer getContinuousDropOff() {
        return continuousDropOff;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CONTINUOUS_DROP_OFF} field with specified value.
     *
     * @param continuousDropOff new value for the {@value #COLUMN_NAME_CONTINUOUS_DROP_OFF} field.
     */
    public void setContinuousDropOff(final Integer continuousDropOff) {
        this.continuousDropOff = continuousDropOff;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SHAPE_DIST_TRAVELED} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SHAPE_DIST_TRAVELED} field.
     */
    public Double getShapeDistTraveled() {
        return shapeDistTraveled;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SHAPE_DIST_TRAVELED} field with specified value.
     *
     * @param shapeDistTraveled new value for the {@value #COLUMN_NAME_SHAPE_DIST_TRAVELED} field.
     */
    public void setShapeDistTraveled(final Double shapeDistTraveled) {
        this.shapeDistTraveled = shapeDistTraveled;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TIMEPOINT} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TIMEPOINT} field.
     */
    public Integer getTimepoint() {
        return timepoint;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TIMEPOINT} field with specified value.
     *
     * @param timepoint new value for the {@value #COLUMN_NAME_TIMEPOINT} field.
     */
    public void setTimepoint(final Integer timepoint) {
        this.timepoint = timepoint;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PICKUP_BOOKING_RULE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PICKUP_BOOKING_RULE_ID} field.
     */
    public String getPickupBookingRuleId() {
        return pickupBookingRuleId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PICKUP_BOOKING_RULE_ID} field with specified value.
     *
     * @param pickupBookingRuleId new value for the {@value #COLUMN_NAME_PICKUP_BOOKING_RULE_ID} field.
     */
    public void setPickupBookingRuleId(final String pickupBookingRuleId) {
        this.pickupBookingRuleId = pickupBookingRuleId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_DROP_OFF_BOOKING_RULE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DROP_OFF_BOOKING_RULE_ID} field.
     */
    public String getDropOffBookingRuleId() {
        return dropOffBookingRuleId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DROP_OFF_BOOKING_RULE_ID} field with specified value.
     *
     * @param dropOffBookingRuleId new value for the {@value #COLUMN_NAME_DROP_OFF_BOOKING_RULE_ID} field.
     */
    public void setDropOffBookingRuleId(final String dropOffBookingRuleId) {
        this.dropOffBookingRuleId = dropOffBookingRuleId;
    }

    /**
     * {@code trip_id}; Foreign ID referencing trips.trip_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_TRIP_ID)
    @XmlElement(name = COLUMN_NAME_TRIP_ID)
    private String tripId;

    /**
     * {@code arrival_time}; Time; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_ARRIVAL_TIME)
    @XmlElement(name = COLUMN_NAME_ARRIVAL_TIME)
    private String arrivalTime;

    /**
     * {@code departure_time}; Time; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_DEPARTURE_TIME)
    @XmlElement(name = COLUMN_NAME_DEPARTURE_TIME)
    private String departureTime;

    /**
     * {@code stop_id}; Foreign ID referencing stops.stop_id; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_STOP_ID)
    @XmlElement(name = COLUMN_NAME_STOP_ID)
    private String stopId;

    /**
     * {@code location_group_id}; Foreign ID referencing location_groups.location_group_id; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_LOCATION_GROUP_ID)
    @XmlElement(name = COLUMN_NAME_LOCATION_GROUP_ID)
    private String locationGroupId;

    /**
     * {@code location_id}; Foreign ID referencing id from locations.geojson; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_LOCATION_ID)
    @XmlElement(name = COLUMN_NAME_LOCATION_ID)
    private String locationId;

    /**
     * {@code stop_sequence}; Non-negative integer; Required.
     */
    @JsonbProperty(COLUMN_NAME_STOP_SEQUENCE)
    @XmlElement(name = COLUMN_NAME_STOP_SEQUENCE)
    private Integer stopSequence;

    /**
     * {@code stop_headsign}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_STOP_HEADSIGN)
    @XmlElement(name = COLUMN_NAME_STOP_HEADSIGN)
    private String stopHeadsign;

    /**
     * {@code start_pickup_drop_off_window}; Time; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_START_PICKUP_DROP_OFF_WINDOW)
    @XmlElement(name = COLUMN_NAME_START_PICKUP_DROP_OFF_WINDOW)
    private String startPickupDropOffWindow;

    /**
     * {@code end_pickup_drop_off_window}; Time; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_END_PICKUP_DROP_OFF_WINDOW)
    @XmlElement(name = COLUMN_NAME_END_PICKUP_DROP_OFF_WINDOW)
    private String endPickupDropOffWindow;

    /**
     * {@code pickup_type}; Enum; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_PICKUP_TYPE)
    @XmlElement(name = COLUMN_NAME_PICKUP_TYPE)
    private Integer pickupType;

    /**
     * {@code drop_off_type}; Enum; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_DROP_OFF_TYPE)
    @XmlElement(name = COLUMN_NAME_DROP_OFF_TYPE)
    private Integer dropOffType;

    /**
     * {@code continuous_pickup}; Enum; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_CONTINUOUS_PICKUP)
    @XmlElement(name = COLUMN_NAME_CONTINUOUS_PICKUP)
    private Integer continuousPickup;

    /**
     * {@code continuous_drop_off}; Enum; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_CONTINUOUS_DROP_OFF)
    @XmlElement(name = COLUMN_NAME_CONTINUOUS_DROP_OFF)
    private Integer continuousDropOff;

    /**
     * {@code shape_dist_traveled}; Non-negative float; Optional.
     */
    @JsonbProperty(COLUMN_NAME_SHAPE_DIST_TRAVELED)
    @XmlElement(name = COLUMN_NAME_SHAPE_DIST_TRAVELED)
    private Double shapeDistTraveled;

    /**
     * {@code timepoint}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TIMEPOINT)
    @XmlElement(name = COLUMN_NAME_TIMEPOINT)
    private Integer timepoint;

    /**
     * {@code pickup_booking_rule_id}; Foreign ID referencing booking_rules.booking_rule_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_PICKUP_BOOKING_RULE_ID)
    @XmlElement(name = COLUMN_NAME_PICKUP_BOOKING_RULE_ID)
    private String pickupBookingRuleId;

    /**
     * {@code drop_off_booking_rule_id}; Foreign ID referencing booking_rules.booking_rule_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_DROP_OFF_BOOKING_RULE_ID)
    @XmlElement(name = COLUMN_NAME_DROP_OFF_BOOKING_RULE_ID)
    private String dropOffBookingRuleId;
}
