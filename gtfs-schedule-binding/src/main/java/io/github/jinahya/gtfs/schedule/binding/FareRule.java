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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#fare_rulestxt">fare_rules.txt</a>
 */
@XmlRootElement(name = "fare_rule")
@XmlAccessorType(XmlAccessType.FIELD)
public class FareRule {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "fare_rules.txt";

    /**
     * The column name of the {@code fare_id} field.
     */
    public static final String COLUMN_NAME_FARE_ID = "fare_id";

    /**
     * The column name of the {@code route_id} field.
     */
    public static final String COLUMN_NAME_ROUTE_ID = "route_id";

    /**
     * The column name of the {@code origin_id} field.
     */
    public static final String COLUMN_NAME_ORIGIN_ID = "origin_id";

    /**
     * The column name of the {@code destination_id} field.
     */
    public static final String COLUMN_NAME_DESTINATION_ID = "destination_id";

    /**
     * The column name of the {@code contains_id} field.
     */
    public static final String COLUMN_NAME_CONTAINS_ID = "contains_id";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_FARE_ID, COLUMN_NAME_ROUTE_ID, COLUMN_NAME_ORIGIN_ID, COLUMN_NAME_DESTINATION_ID, COLUMN_NAME_CONTAINS_ID);

    /**
     * Creates a new instance.
     */
    public FareRule() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "fareId=" + fareId +
               ",routeId=" + routeId +
               ",originId=" + originId +
               ",destinationId=" + destinationId +
               ",containsId=" + containsId +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FareRule that)) {
            return false;
        }
        return Objects.equals(fareId, that.fareId) &&
               Objects.equals(routeId, that.routeId) &&
               Objects.equals(originId, that.originId) &&
               Objects.equals(destinationId, that.destinationId) &&
               Objects.equals(containsId, that.containsId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fareId, routeId, originId, destinationId, containsId);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_ID} field.
     */
    public String getFareId() {
        return fareId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_ID} field with specified value.
     *
     * @param fareId new value for the {@value #COLUMN_NAME_FARE_ID} field.
     */
    public void setFareId(final String fareId) {
        this.fareId = fareId;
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
     * Returns current value of the {@value #COLUMN_NAME_ORIGIN_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ORIGIN_ID} field.
     */
    public String getOriginId() {
        return originId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ORIGIN_ID} field with specified value.
     *
     * @param originId new value for the {@value #COLUMN_NAME_ORIGIN_ID} field.
     */
    public void setOriginId(final String originId) {
        this.originId = originId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_DESTINATION_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DESTINATION_ID} field.
     */
    public String getDestinationId() {
        return destinationId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DESTINATION_ID} field with specified value.
     *
     * @param destinationId new value for the {@value #COLUMN_NAME_DESTINATION_ID} field.
     */
    public void setDestinationId(final String destinationId) {
        this.destinationId = destinationId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_CONTAINS_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CONTAINS_ID} field.
     */
    public String getContainsId() {
        return containsId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CONTAINS_ID} field with specified value.
     *
     * @param containsId new value for the {@value #COLUMN_NAME_CONTAINS_ID} field.
     */
    public void setContainsId(final String containsId) {
        this.containsId = containsId;
    }

    /**
     * {@code fare_id}; Foreign ID referencing fare_attributes.fare_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_FARE_ID)
    @XmlElement(name = COLUMN_NAME_FARE_ID)
    private String fareId;

    /**
     * {@code route_id}; Foreign ID referencing routes.route_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_ID)
    @XmlElement(name = COLUMN_NAME_ROUTE_ID)
    private String routeId;

    /**
     * {@code origin_id}; Foreign ID referencing stops.zone_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ORIGIN_ID)
    @XmlElement(name = COLUMN_NAME_ORIGIN_ID)
    private String originId;

    /**
     * {@code destination_id}; Foreign ID referencing stops.zone_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_DESTINATION_ID)
    @XmlElement(name = COLUMN_NAME_DESTINATION_ID)
    private String destinationId;

    /**
     * {@code contains_id}; Foreign ID referencing stops.zone_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_CONTAINS_ID)
    @XmlElement(name = COLUMN_NAME_CONTAINS_ID)
    private String containsId;
}
