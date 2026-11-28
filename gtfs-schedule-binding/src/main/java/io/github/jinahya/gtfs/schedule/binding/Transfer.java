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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#transferstxt">transfers.txt</a>
 */
@XmlRootElement(name = "transfer")
@XmlAccessorType(XmlAccessType.FIELD)
public class Transfer {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "transfers.txt";

    /**
     * The column name of the {@code from_stop_id} field.
     */
    public static final String COLUMN_NAME_FROM_STOP_ID = "from_stop_id";

    /**
     * The column name of the {@code to_stop_id} field.
     */
    public static final String COLUMN_NAME_TO_STOP_ID = "to_stop_id";

    /**
     * The column name of the {@code from_route_id} field.
     */
    public static final String COLUMN_NAME_FROM_ROUTE_ID = "from_route_id";

    /**
     * The column name of the {@code to_route_id} field.
     */
    public static final String COLUMN_NAME_TO_ROUTE_ID = "to_route_id";

    /**
     * The column name of the {@code from_trip_id} field.
     */
    public static final String COLUMN_NAME_FROM_TRIP_ID = "from_trip_id";

    /**
     * The column name of the {@code to_trip_id} field.
     */
    public static final String COLUMN_NAME_TO_TRIP_ID = "to_trip_id";

    /**
     * The column name of the {@code transfer_type} field.
     */
    public static final String COLUMN_NAME_TRANSFER_TYPE = "transfer_type";

    /**
     * The column name of the {@code min_transfer_time} field.
     */
    public static final String COLUMN_NAME_MIN_TRANSFER_TIME = "min_transfer_time";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_FROM_STOP_ID, COLUMN_NAME_TO_STOP_ID, COLUMN_NAME_FROM_ROUTE_ID, COLUMN_NAME_TO_ROUTE_ID, COLUMN_NAME_FROM_TRIP_ID, COLUMN_NAME_TO_TRIP_ID, COLUMN_NAME_TRANSFER_TYPE, COLUMN_NAME_MIN_TRANSFER_TIME);

    /**
     * Creates a new instance.
     */
    public Transfer() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "fromStopId=" + fromStopId +
               ",toStopId=" + toStopId +
               ",fromRouteId=" + fromRouteId +
               ",toRouteId=" + toRouteId +
               ",fromTripId=" + fromTripId +
               ",toTripId=" + toTripId +
               ",transferType=" + transferType +
               ",minTransferTime=" + minTransferTime +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Transfer that)) {
            return false;
        }
        return Objects.equals(fromStopId, that.fromStopId) &&
               Objects.equals(toStopId, that.toStopId) &&
               Objects.equals(fromRouteId, that.fromRouteId) &&
               Objects.equals(toRouteId, that.toRouteId) &&
               Objects.equals(fromTripId, that.fromTripId) &&
               Objects.equals(toTripId, that.toTripId) &&
               Objects.equals(transferType, that.transferType) &&
               Objects.equals(minTransferTime, that.minTransferTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fromStopId, toStopId, fromRouteId, toRouteId, fromTripId, toTripId, transferType, minTransferTime);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FROM_STOP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FROM_STOP_ID} field.
     */
    public String getFromStopId() {
        return fromStopId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FROM_STOP_ID} field with specified value.
     *
     * @param fromStopId new value for the {@value #COLUMN_NAME_FROM_STOP_ID} field.
     */
    public void setFromStopId(final String fromStopId) {
        this.fromStopId = fromStopId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TO_STOP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TO_STOP_ID} field.
     */
    public String getToStopId() {
        return toStopId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TO_STOP_ID} field with specified value.
     *
     * @param toStopId new value for the {@value #COLUMN_NAME_TO_STOP_ID} field.
     */
    public void setToStopId(final String toStopId) {
        this.toStopId = toStopId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FROM_ROUTE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FROM_ROUTE_ID} field.
     */
    public String getFromRouteId() {
        return fromRouteId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FROM_ROUTE_ID} field with specified value.
     *
     * @param fromRouteId new value for the {@value #COLUMN_NAME_FROM_ROUTE_ID} field.
     */
    public void setFromRouteId(final String fromRouteId) {
        this.fromRouteId = fromRouteId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TO_ROUTE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TO_ROUTE_ID} field.
     */
    public String getToRouteId() {
        return toRouteId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TO_ROUTE_ID} field with specified value.
     *
     * @param toRouteId new value for the {@value #COLUMN_NAME_TO_ROUTE_ID} field.
     */
    public void setToRouteId(final String toRouteId) {
        this.toRouteId = toRouteId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FROM_TRIP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FROM_TRIP_ID} field.
     */
    public String getFromTripId() {
        return fromTripId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FROM_TRIP_ID} field with specified value.
     *
     * @param fromTripId new value for the {@value #COLUMN_NAME_FROM_TRIP_ID} field.
     */
    public void setFromTripId(final String fromTripId) {
        this.fromTripId = fromTripId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TO_TRIP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TO_TRIP_ID} field.
     */
    public String getToTripId() {
        return toTripId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TO_TRIP_ID} field with specified value.
     *
     * @param toTripId new value for the {@value #COLUMN_NAME_TO_TRIP_ID} field.
     */
    public void setToTripId(final String toTripId) {
        this.toTripId = toTripId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TRANSFER_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRANSFER_TYPE} field.
     */
    public Integer getTransferType() {
        return transferType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRANSFER_TYPE} field with specified value.
     *
     * @param transferType new value for the {@value #COLUMN_NAME_TRANSFER_TYPE} field.
     */
    public void setTransferType(final Integer transferType) {
        this.transferType = transferType;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_MIN_TRANSFER_TIME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_MIN_TRANSFER_TIME} field.
     */
    public Integer getMinTransferTime() {
        return minTransferTime;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_MIN_TRANSFER_TIME} field with specified value.
     *
     * @param minTransferTime new value for the {@value #COLUMN_NAME_MIN_TRANSFER_TIME} field.
     */
    public void setMinTransferTime(final Integer minTransferTime) {
        this.minTransferTime = minTransferTime;
    }

    /**
     * {@code from_stop_id}; Foreign ID referencing stops.stop_id; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_FROM_STOP_ID)
    @XmlElement(name = COLUMN_NAME_FROM_STOP_ID)
    private String fromStopId;

    /**
     * {@code to_stop_id}; Foreign ID referencing stops.stop_id; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_TO_STOP_ID)
    @XmlElement(name = COLUMN_NAME_TO_STOP_ID)
    private String toStopId;

    /**
     * {@code from_route_id}; Foreign ID referencing routes.route_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FROM_ROUTE_ID)
    @XmlElement(name = COLUMN_NAME_FROM_ROUTE_ID)
    private String fromRouteId;

    /**
     * {@code to_route_id}; Foreign ID referencing routes.route_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TO_ROUTE_ID)
    @XmlElement(name = COLUMN_NAME_TO_ROUTE_ID)
    private String toRouteId;

    /**
     * {@code from_trip_id}; Foreign ID referencing trips.trip_id; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_FROM_TRIP_ID)
    @XmlElement(name = COLUMN_NAME_FROM_TRIP_ID)
    private String fromTripId;

    /**
     * {@code to_trip_id}; Foreign ID referencing trips.trip_id; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_TO_TRIP_ID)
    @XmlElement(name = COLUMN_NAME_TO_TRIP_ID)
    private String toTripId;

    /**
     * {@code transfer_type}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_TRANSFER_TYPE)
    @XmlElement(name = COLUMN_NAME_TRANSFER_TYPE)
    private Integer transferType;

    /**
     * {@code min_transfer_time}; Non-negative integer; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_MIN_TRANSFER_TIME)
    @XmlElement(name = COLUMN_NAME_MIN_TRANSFER_TIME)
    private Integer minTransferTime;
}
