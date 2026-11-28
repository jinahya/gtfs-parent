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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#tripstxt">trips.txt</a>
 */
@XmlRootElement(name = "trip")
@XmlAccessorType(XmlAccessType.FIELD)
public class Trip {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "trips.txt";

    /**
     * The column name of the {@code route_id} field.
     */
    public static final String COLUMN_NAME_ROUTE_ID = "route_id";

    /**
     * The column name of the {@code service_id} field.
     */
    public static final String COLUMN_NAME_SERVICE_ID = "service_id";

    /**
     * The column name of the {@code trip_id} field.
     */
    public static final String COLUMN_NAME_TRIP_ID = "trip_id";

    /**
     * The column name of the {@code trip_headsign} field.
     */
    public static final String COLUMN_NAME_TRIP_HEADSIGN = "trip_headsign";

    /**
     * The column name of the {@code trip_short_name} field.
     */
    public static final String COLUMN_NAME_TRIP_SHORT_NAME = "trip_short_name";

    /**
     * The column name of the {@code direction_id} field.
     */
    public static final String COLUMN_NAME_DIRECTION_ID = "direction_id";

    /**
     * The column name of the {@code block_id} field.
     */
    public static final String COLUMN_NAME_BLOCK_ID = "block_id";

    /**
     * The column name of the {@code shape_id} field.
     */
    public static final String COLUMN_NAME_SHAPE_ID = "shape_id";

    /**
     * The column name of the {@code wheelchair_accessible} field.
     */
    public static final String COLUMN_NAME_WHEELCHAIR_ACCESSIBLE = "wheelchair_accessible";

    /**
     * The column name of the {@code bikes_allowed} field.
     */
    public static final String COLUMN_NAME_BIKES_ALLOWED = "bikes_allowed";

    /**
     * The column name of the {@code cars_allowed} field.
     */
    public static final String COLUMN_NAME_CARS_ALLOWED = "cars_allowed";

    /**
     * The column name of the {@code safe_duration_factor} field.
     */
    public static final String COLUMN_NAME_SAFE_DURATION_FACTOR = "safe_duration_factor";

    /**
     * The column name of the {@code safe_duration_offset} field.
     */
    public static final String COLUMN_NAME_SAFE_DURATION_OFFSET = "safe_duration_offset";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_ROUTE_ID, COLUMN_NAME_SERVICE_ID, COLUMN_NAME_TRIP_ID, COLUMN_NAME_TRIP_HEADSIGN, COLUMN_NAME_TRIP_SHORT_NAME, COLUMN_NAME_DIRECTION_ID, COLUMN_NAME_BLOCK_ID, COLUMN_NAME_SHAPE_ID, COLUMN_NAME_WHEELCHAIR_ACCESSIBLE, COLUMN_NAME_BIKES_ALLOWED, COLUMN_NAME_CARS_ALLOWED, COLUMN_NAME_SAFE_DURATION_FACTOR, COLUMN_NAME_SAFE_DURATION_OFFSET);

    /**
     * Creates a new instance.
     */
    public Trip() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "routeId=" + routeId +
               ",serviceId=" + serviceId +
               ",tripId=" + tripId +
               ",tripHeadsign=" + tripHeadsign +
               ",tripShortName=" + tripShortName +
               ",directionId=" + directionId +
               ",blockId=" + blockId +
               ",shapeId=" + shapeId +
               ",wheelchairAccessible=" + wheelchairAccessible +
               ",bikesAllowed=" + bikesAllowed +
               ",carsAllowed=" + carsAllowed +
               ",safeDurationFactor=" + safeDurationFactor +
               ",safeDurationOffset=" + safeDurationOffset +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Trip that)) {
            return false;
        }
        return Objects.equals(routeId, that.routeId) &&
               Objects.equals(serviceId, that.serviceId) &&
               Objects.equals(tripId, that.tripId) &&
               Objects.equals(tripHeadsign, that.tripHeadsign) &&
               Objects.equals(tripShortName, that.tripShortName) &&
               Objects.equals(directionId, that.directionId) &&
               Objects.equals(blockId, that.blockId) &&
               Objects.equals(shapeId, that.shapeId) &&
               Objects.equals(wheelchairAccessible, that.wheelchairAccessible) &&
               Objects.equals(bikesAllowed, that.bikesAllowed) &&
               Objects.equals(carsAllowed, that.carsAllowed) &&
               Objects.equals(safeDurationFactor, that.safeDurationFactor) &&
               Objects.equals(safeDurationOffset, that.safeDurationOffset);
    }

    @Override
    public int hashCode() {
        return Objects.hash(routeId, serviceId, tripId, tripHeadsign, tripShortName, directionId, blockId, shapeId, wheelchairAccessible, bikesAllowed, carsAllowed, safeDurationFactor, safeDurationOffset);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_ID} field.
     */
    public String getRouteId() {
        return routeId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_ID} field with specified value.
     *
     * @param routeId new value for the {@value #COLUMN_NAME_ROUTE_ID} field.
     */
    public void setRouteId(final String routeId) {
        this.routeId = routeId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SERVICE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SERVICE_ID} field.
     */
    public String getServiceId() {
        return serviceId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SERVICE_ID} field with specified value.
     *
     * @param serviceId new value for the {@value #COLUMN_NAME_SERVICE_ID} field.
     */
    public void setServiceId(final String serviceId) {
        this.serviceId = serviceId;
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
     * Returns current value of the {@value #COLUMN_NAME_TRIP_HEADSIGN} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRIP_HEADSIGN} field.
     */
    public String getTripHeadsign() {
        return tripHeadsign;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRIP_HEADSIGN} field with specified value.
     *
     * @param tripHeadsign new value for the {@value #COLUMN_NAME_TRIP_HEADSIGN} field.
     */
    public void setTripHeadsign(final String tripHeadsign) {
        this.tripHeadsign = tripHeadsign;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TRIP_SHORT_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRIP_SHORT_NAME} field.
     */
    public String getTripShortName() {
        return tripShortName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRIP_SHORT_NAME} field with specified value.
     *
     * @param tripShortName new value for the {@value #COLUMN_NAME_TRIP_SHORT_NAME} field.
     */
    public void setTripShortName(final String tripShortName) {
        this.tripShortName = tripShortName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_DIRECTION_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DIRECTION_ID} field.
     */
    public Integer getDirectionId() {
        return directionId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DIRECTION_ID} field with specified value.
     *
     * @param directionId new value for the {@value #COLUMN_NAME_DIRECTION_ID} field.
     */
    public void setDirectionId(final Integer directionId) {
        this.directionId = directionId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_BLOCK_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_BLOCK_ID} field.
     */
    public String getBlockId() {
        return blockId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_BLOCK_ID} field with specified value.
     *
     * @param blockId new value for the {@value #COLUMN_NAME_BLOCK_ID} field.
     */
    public void setBlockId(final String blockId) {
        this.blockId = blockId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SHAPE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SHAPE_ID} field.
     */
    public String getShapeId() {
        return shapeId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SHAPE_ID} field with specified value.
     *
     * @param shapeId new value for the {@value #COLUMN_NAME_SHAPE_ID} field.
     */
    public void setShapeId(final String shapeId) {
        this.shapeId = shapeId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_WHEELCHAIR_ACCESSIBLE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_WHEELCHAIR_ACCESSIBLE} field.
     */
    public Integer getWheelchairAccessible() {
        return wheelchairAccessible;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_WHEELCHAIR_ACCESSIBLE} field with specified value.
     *
     * @param wheelchairAccessible new value for the {@value #COLUMN_NAME_WHEELCHAIR_ACCESSIBLE} field.
     */
    public void setWheelchairAccessible(final Integer wheelchairAccessible) {
        this.wheelchairAccessible = wheelchairAccessible;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_BIKES_ALLOWED} field.
     *
     * @return current value of the {@value #COLUMN_NAME_BIKES_ALLOWED} field.
     */
    public Integer getBikesAllowed() {
        return bikesAllowed;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_BIKES_ALLOWED} field with specified value.
     *
     * @param bikesAllowed new value for the {@value #COLUMN_NAME_BIKES_ALLOWED} field.
     */
    public void setBikesAllowed(final Integer bikesAllowed) {
        this.bikesAllowed = bikesAllowed;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_CARS_ALLOWED} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CARS_ALLOWED} field.
     */
    public Integer getCarsAllowed() {
        return carsAllowed;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CARS_ALLOWED} field with specified value.
     *
     * @param carsAllowed new value for the {@value #COLUMN_NAME_CARS_ALLOWED} field.
     */
    public void setCarsAllowed(final Integer carsAllowed) {
        this.carsAllowed = carsAllowed;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SAFE_DURATION_FACTOR} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SAFE_DURATION_FACTOR} field.
     */
    public Double getSafeDurationFactor() {
        return safeDurationFactor;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SAFE_DURATION_FACTOR} field with specified value.
     *
     * @param safeDurationFactor new value for the {@value #COLUMN_NAME_SAFE_DURATION_FACTOR} field.
     */
    public void setSafeDurationFactor(final Double safeDurationFactor) {
        this.safeDurationFactor = safeDurationFactor;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SAFE_DURATION_OFFSET} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SAFE_DURATION_OFFSET} field.
     */
    public Double getSafeDurationOffset() {
        return safeDurationOffset;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SAFE_DURATION_OFFSET} field with specified value.
     *
     * @param safeDurationOffset new value for the {@value #COLUMN_NAME_SAFE_DURATION_OFFSET} field.
     */
    public void setSafeDurationOffset(final Double safeDurationOffset) {
        this.safeDurationOffset = safeDurationOffset;
    }

    /**
     * {@code route_id}; Foreign ID referencing routes.route_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_ID)
    @XmlElement(name = COLUMN_NAME_ROUTE_ID)
    private String routeId;

    /**
     * {@code service_id}; Foreign ID referencing calendar.service_id or calendar_dates.service_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_SERVICE_ID)
    @XmlElement(name = COLUMN_NAME_SERVICE_ID)
    private String serviceId;

    /**
     * {@code trip_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_TRIP_ID)
    @XmlElement(name = COLUMN_NAME_TRIP_ID)
    private String tripId;

    /**
     * {@code trip_headsign}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TRIP_HEADSIGN)
    @XmlElement(name = COLUMN_NAME_TRIP_HEADSIGN)
    private String tripHeadsign;

    /**
     * {@code trip_short_name}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TRIP_SHORT_NAME)
    @XmlElement(name = COLUMN_NAME_TRIP_SHORT_NAME)
    private String tripShortName;

    /**
     * {@code direction_id}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_DIRECTION_ID)
    @XmlElement(name = COLUMN_NAME_DIRECTION_ID)
    private Integer directionId;

    /**
     * {@code block_id}; ID; Optional.
     */
    @JsonbProperty(COLUMN_NAME_BLOCK_ID)
    @XmlElement(name = COLUMN_NAME_BLOCK_ID)
    private String blockId;

    /**
     * {@code shape_id}; Foreign ID referencing shapes.shape_id; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_SHAPE_ID)
    @XmlElement(name = COLUMN_NAME_SHAPE_ID)
    private String shapeId;

    /**
     * {@code wheelchair_accessible}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_WHEELCHAIR_ACCESSIBLE)
    @XmlElement(name = COLUMN_NAME_WHEELCHAIR_ACCESSIBLE)
    private Integer wheelchairAccessible;

    /**
     * {@code bikes_allowed}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_BIKES_ALLOWED)
    @XmlElement(name = COLUMN_NAME_BIKES_ALLOWED)
    private Integer bikesAllowed;

    /**
     * {@code cars_allowed}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_CARS_ALLOWED)
    @XmlElement(name = COLUMN_NAME_CARS_ALLOWED)
    private Integer carsAllowed;

    /**
     * {@code safe_duration_factor}; Float; Optional.
     */
    @JsonbProperty(COLUMN_NAME_SAFE_DURATION_FACTOR)
    @XmlElement(name = COLUMN_NAME_SAFE_DURATION_FACTOR)
    private Double safeDurationFactor;

    /**
     * {@code safe_duration_offset}; Float; Optional.
     */
    @JsonbProperty(COLUMN_NAME_SAFE_DURATION_OFFSET)
    @XmlElement(name = COLUMN_NAME_SAFE_DURATION_OFFSET)
    private Double safeDurationOffset;
}
