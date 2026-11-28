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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#fare_leg_join_rulestxt">fare_leg_join_rules.txt</a>
 */
@XmlRootElement(name = "fare_leg_join_rule")
@XmlAccessorType(XmlAccessType.FIELD)
public class FareLegJoinRule {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "fare_leg_join_rules.txt";

    /**
     * The column name of the {@code from_network_id} field.
     */
    public static final String COLUMN_NAME_FROM_NETWORK_ID = "from_network_id";

    /**
     * The column name of the {@code to_network_id} field.
     */
    public static final String COLUMN_NAME_TO_NETWORK_ID = "to_network_id";

    /**
     * The column name of the {@code from_stop_id} field.
     */
    public static final String COLUMN_NAME_FROM_STOP_ID = "from_stop_id";

    /**
     * The column name of the {@code to_stop_id} field.
     */
    public static final String COLUMN_NAME_TO_STOP_ID = "to_stop_id";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_FROM_NETWORK_ID, COLUMN_NAME_TO_NETWORK_ID, COLUMN_NAME_FROM_STOP_ID, COLUMN_NAME_TO_STOP_ID);

    /**
     * Creates a new instance.
     */
    public FareLegJoinRule() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "fromNetworkId=" + fromNetworkId +
               ",toNetworkId=" + toNetworkId +
               ",fromStopId=" + fromStopId +
               ",toStopId=" + toStopId +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FareLegJoinRule that)) {
            return false;
        }
        return Objects.equals(fromNetworkId, that.fromNetworkId) &&
               Objects.equals(toNetworkId, that.toNetworkId) &&
               Objects.equals(fromStopId, that.fromStopId) &&
               Objects.equals(toStopId, that.toStopId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fromNetworkId, toNetworkId, fromStopId, toStopId);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FROM_NETWORK_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FROM_NETWORK_ID} field.
     */
    public String getFromNetworkId() {
        return fromNetworkId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FROM_NETWORK_ID} field with specified value.
     *
     * @param fromNetworkId new value for the {@value #COLUMN_NAME_FROM_NETWORK_ID} field.
     */
    public void setFromNetworkId(final String fromNetworkId) {
        this.fromNetworkId = fromNetworkId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TO_NETWORK_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TO_NETWORK_ID} field.
     */
    public String getToNetworkId() {
        return toNetworkId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TO_NETWORK_ID} field with specified value.
     *
     * @param toNetworkId new value for the {@value #COLUMN_NAME_TO_NETWORK_ID} field.
     */
    public void setToNetworkId(final String toNetworkId) {
        this.toNetworkId = toNetworkId;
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
     * {@code from_network_id}; Foreign ID referencing routes.network_id or networks.network_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_FROM_NETWORK_ID)
    @XmlElement(name = COLUMN_NAME_FROM_NETWORK_ID)
    private String fromNetworkId;

    /**
     * {@code to_network_id}; Foreign ID referencing routes.network_id or networks.network_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_TO_NETWORK_ID)
    @XmlElement(name = COLUMN_NAME_TO_NETWORK_ID)
    private String toNetworkId;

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
}
