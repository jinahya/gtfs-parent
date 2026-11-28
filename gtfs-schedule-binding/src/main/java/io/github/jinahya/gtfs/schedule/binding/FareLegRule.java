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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#fare_leg_rulestxt">fare_leg_rules.txt</a>
 */
@XmlRootElement(name = "fare_leg_rule")
@XmlAccessorType(XmlAccessType.FIELD)
public class FareLegRule {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "fare_leg_rules.txt";

    /**
     * The column name of the {@code leg_group_id} field.
     */
    public static final String COLUMN_NAME_LEG_GROUP_ID = "leg_group_id";

    /**
     * The column name of the {@code network_id} field.
     */
    public static final String COLUMN_NAME_NETWORK_ID = "network_id";

    /**
     * The column name of the {@code from_area_id} field.
     */
    public static final String COLUMN_NAME_FROM_AREA_ID = "from_area_id";

    /**
     * The column name of the {@code to_area_id} field.
     */
    public static final String COLUMN_NAME_TO_AREA_ID = "to_area_id";

    /**
     * The column name of the {@code from_timeframe_group_id} field.
     */
    public static final String COLUMN_NAME_FROM_TIMEFRAME_GROUP_ID = "from_timeframe_group_id";

    /**
     * The column name of the {@code to_timeframe_group_id} field.
     */
    public static final String COLUMN_NAME_TO_TIMEFRAME_GROUP_ID = "to_timeframe_group_id";

    /**
     * The column name of the {@code fare_product_id} field.
     */
    public static final String COLUMN_NAME_FARE_PRODUCT_ID = "fare_product_id";

    /**
     * The column name of the {@code rule_priority} field.
     */
    public static final String COLUMN_NAME_RULE_PRIORITY = "rule_priority";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_LEG_GROUP_ID, COLUMN_NAME_NETWORK_ID, COLUMN_NAME_FROM_AREA_ID, COLUMN_NAME_TO_AREA_ID, COLUMN_NAME_FROM_TIMEFRAME_GROUP_ID, COLUMN_NAME_TO_TIMEFRAME_GROUP_ID, COLUMN_NAME_FARE_PRODUCT_ID, COLUMN_NAME_RULE_PRIORITY);

    /**
     * Creates a new instance.
     */
    public FareLegRule() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "legGroupId=" + legGroupId +
               ",networkId=" + networkId +
               ",fromAreaId=" + fromAreaId +
               ",toAreaId=" + toAreaId +
               ",fromTimeframeGroupId=" + fromTimeframeGroupId +
               ",toTimeframeGroupId=" + toTimeframeGroupId +
               ",fareProductId=" + fareProductId +
               ",rulePriority=" + rulePriority +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FareLegRule that)) {
            return false;
        }
        return Objects.equals(legGroupId, that.legGroupId) &&
               Objects.equals(networkId, that.networkId) &&
               Objects.equals(fromAreaId, that.fromAreaId) &&
               Objects.equals(toAreaId, that.toAreaId) &&
               Objects.equals(fromTimeframeGroupId, that.fromTimeframeGroupId) &&
               Objects.equals(toTimeframeGroupId, that.toTimeframeGroupId) &&
               Objects.equals(fareProductId, that.fareProductId) &&
               Objects.equals(rulePriority, that.rulePriority);
    }

    @Override
    public int hashCode() {
        return Objects.hash(legGroupId, networkId, fromAreaId, toAreaId, fromTimeframeGroupId, toTimeframeGroupId, fareProductId, rulePriority);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LEG_GROUP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LEG_GROUP_ID} field.
     */
    public String getLegGroupId() {
        return legGroupId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LEG_GROUP_ID} field with specified value.
     *
     * @param legGroupId new value for the {@value #COLUMN_NAME_LEG_GROUP_ID} field.
     */
    public void setLegGroupId(final String legGroupId) {
        this.legGroupId = legGroupId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_NETWORK_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_NETWORK_ID} field.
     */
    public String getNetworkId() {
        return networkId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_NETWORK_ID} field with specified value.
     *
     * @param networkId new value for the {@value #COLUMN_NAME_NETWORK_ID} field.
     */
    public void setNetworkId(final String networkId) {
        this.networkId = networkId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FROM_AREA_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FROM_AREA_ID} field.
     */
    public String getFromAreaId() {
        return fromAreaId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FROM_AREA_ID} field with specified value.
     *
     * @param fromAreaId new value for the {@value #COLUMN_NAME_FROM_AREA_ID} field.
     */
    public void setFromAreaId(final String fromAreaId) {
        this.fromAreaId = fromAreaId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TO_AREA_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TO_AREA_ID} field.
     */
    public String getToAreaId() {
        return toAreaId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TO_AREA_ID} field with specified value.
     *
     * @param toAreaId new value for the {@value #COLUMN_NAME_TO_AREA_ID} field.
     */
    public void setToAreaId(final String toAreaId) {
        this.toAreaId = toAreaId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FROM_TIMEFRAME_GROUP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FROM_TIMEFRAME_GROUP_ID} field.
     */
    public String getFromTimeframeGroupId() {
        return fromTimeframeGroupId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FROM_TIMEFRAME_GROUP_ID} field with specified value.
     *
     * @param fromTimeframeGroupId new value for the {@value #COLUMN_NAME_FROM_TIMEFRAME_GROUP_ID} field.
     */
    public void setFromTimeframeGroupId(final String fromTimeframeGroupId) {
        this.fromTimeframeGroupId = fromTimeframeGroupId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TO_TIMEFRAME_GROUP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TO_TIMEFRAME_GROUP_ID} field.
     */
    public String getToTimeframeGroupId() {
        return toTimeframeGroupId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TO_TIMEFRAME_GROUP_ID} field with specified value.
     *
     * @param toTimeframeGroupId new value for the {@value #COLUMN_NAME_TO_TIMEFRAME_GROUP_ID} field.
     */
    public void setToTimeframeGroupId(final String toTimeframeGroupId) {
        this.toTimeframeGroupId = toTimeframeGroupId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_PRODUCT_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_PRODUCT_ID} field.
     */
    public String getFareProductId() {
        return fareProductId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_PRODUCT_ID} field with specified value.
     *
     * @param fareProductId new value for the {@value #COLUMN_NAME_FARE_PRODUCT_ID} field.
     */
    public void setFareProductId(final String fareProductId) {
        this.fareProductId = fareProductId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_RULE_PRIORITY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_RULE_PRIORITY} field.
     */
    public Integer getRulePriority() {
        return rulePriority;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_RULE_PRIORITY} field with specified value.
     *
     * @param rulePriority new value for the {@value #COLUMN_NAME_RULE_PRIORITY} field.
     */
    public void setRulePriority(final Integer rulePriority) {
        this.rulePriority = rulePriority;
    }

    /**
     * {@code leg_group_id}; ID; Optional.
     */
    @JsonbProperty(COLUMN_NAME_LEG_GROUP_ID)
    @XmlElement(name = COLUMN_NAME_LEG_GROUP_ID)
    private String legGroupId;

    /**
     * {@code network_id}; Foreign ID referencing routes.network_id or networks.network_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_NETWORK_ID)
    @XmlElement(name = COLUMN_NAME_NETWORK_ID)
    private String networkId;

    /**
     * {@code from_area_id}; Foreign ID referencing areas.area_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FROM_AREA_ID)
    @XmlElement(name = COLUMN_NAME_FROM_AREA_ID)
    private String fromAreaId;

    /**
     * {@code to_area_id}; Foreign ID referencing areas.area_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TO_AREA_ID)
    @XmlElement(name = COLUMN_NAME_TO_AREA_ID)
    private String toAreaId;

    /**
     * {@code from_timeframe_group_id}; Foreign ID referencing timeframes.timeframe_group_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FROM_TIMEFRAME_GROUP_ID)
    @XmlElement(name = COLUMN_NAME_FROM_TIMEFRAME_GROUP_ID)
    private String fromTimeframeGroupId;

    /**
     * {@code to_timeframe_group_id}; Foreign ID referencing timeframes.timeframe_group_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TO_TIMEFRAME_GROUP_ID)
    @XmlElement(name = COLUMN_NAME_TO_TIMEFRAME_GROUP_ID)
    private String toTimeframeGroupId;

    /**
     * {@code fare_product_id}; Foreign ID referencing fare_products.fare_product_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_FARE_PRODUCT_ID)
    @XmlElement(name = COLUMN_NAME_FARE_PRODUCT_ID)
    private String fareProductId;

    /**
     * {@code rule_priority}; Non-negative integer; Optional.
     */
    @JsonbProperty(COLUMN_NAME_RULE_PRIORITY)
    @XmlElement(name = COLUMN_NAME_RULE_PRIORITY)
    private Integer rulePriority;
}
