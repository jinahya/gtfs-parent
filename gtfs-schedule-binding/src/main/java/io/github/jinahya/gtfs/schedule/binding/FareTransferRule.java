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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#fare_transfer_rulestxt">fare_transfer_rules.txt</a>
 */
@XmlRootElement(name = "fare_transfer_rule")
@XmlAccessorType(XmlAccessType.FIELD)
public class FareTransferRule {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "fare_transfer_rules.txt";

    /**
     * The column name of the {@code from_leg_group_id} field.
     */
    public static final String COLUMN_NAME_FROM_LEG_GROUP_ID = "from_leg_group_id";

    /**
     * The column name of the {@code to_leg_group_id} field.
     */
    public static final String COLUMN_NAME_TO_LEG_GROUP_ID = "to_leg_group_id";

    /**
     * The column name of the {@code transfer_count} field.
     */
    public static final String COLUMN_NAME_TRANSFER_COUNT = "transfer_count";

    /**
     * The column name of the {@code duration_limit} field.
     */
    public static final String COLUMN_NAME_DURATION_LIMIT = "duration_limit";

    /**
     * The column name of the {@code duration_limit_type} field.
     */
    public static final String COLUMN_NAME_DURATION_LIMIT_TYPE = "duration_limit_type";

    /**
     * The column name of the {@code fare_transfer_type} field.
     */
    public static final String COLUMN_NAME_FARE_TRANSFER_TYPE = "fare_transfer_type";

    /**
     * The column name of the {@code fare_product_id} field.
     */
    public static final String COLUMN_NAME_FARE_PRODUCT_ID = "fare_product_id";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_FROM_LEG_GROUP_ID, COLUMN_NAME_TO_LEG_GROUP_ID, COLUMN_NAME_TRANSFER_COUNT, COLUMN_NAME_DURATION_LIMIT, COLUMN_NAME_DURATION_LIMIT_TYPE, COLUMN_NAME_FARE_TRANSFER_TYPE, COLUMN_NAME_FARE_PRODUCT_ID);

    /**
     * Creates a new instance.
     */
    public FareTransferRule() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "fromLegGroupId=" + fromLegGroupId +
               ",toLegGroupId=" + toLegGroupId +
               ",transferCount=" + transferCount +
               ",durationLimit=" + durationLimit +
               ",durationLimitType=" + durationLimitType +
               ",fareTransferType=" + fareTransferType +
               ",fareProductId=" + fareProductId +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FareTransferRule that)) {
            return false;
        }
        return Objects.equals(fromLegGroupId, that.fromLegGroupId) &&
               Objects.equals(toLegGroupId, that.toLegGroupId) &&
               Objects.equals(transferCount, that.transferCount) &&
               Objects.equals(durationLimit, that.durationLimit) &&
               Objects.equals(durationLimitType, that.durationLimitType) &&
               Objects.equals(fareTransferType, that.fareTransferType) &&
               Objects.equals(fareProductId, that.fareProductId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fromLegGroupId, toLegGroupId, transferCount, durationLimit, durationLimitType, fareTransferType, fareProductId);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FROM_LEG_GROUP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FROM_LEG_GROUP_ID} field.
     */
    public String getFromLegGroupId() {
        return fromLegGroupId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FROM_LEG_GROUP_ID} field with specified value.
     *
     * @param fromLegGroupId new value for the {@value #COLUMN_NAME_FROM_LEG_GROUP_ID} field.
     */
    public void setFromLegGroupId(final String fromLegGroupId) {
        this.fromLegGroupId = fromLegGroupId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TO_LEG_GROUP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TO_LEG_GROUP_ID} field.
     */
    public String getToLegGroupId() {
        return toLegGroupId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TO_LEG_GROUP_ID} field with specified value.
     *
     * @param toLegGroupId new value for the {@value #COLUMN_NAME_TO_LEG_GROUP_ID} field.
     */
    public void setToLegGroupId(final String toLegGroupId) {
        this.toLegGroupId = toLegGroupId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TRANSFER_COUNT} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRANSFER_COUNT} field.
     */
    public Integer getTransferCount() {
        return transferCount;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRANSFER_COUNT} field with specified value.
     *
     * @param transferCount new value for the {@value #COLUMN_NAME_TRANSFER_COUNT} field.
     */
    public void setTransferCount(final Integer transferCount) {
        this.transferCount = transferCount;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_DURATION_LIMIT} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DURATION_LIMIT} field.
     */
    public Integer getDurationLimit() {
        return durationLimit;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DURATION_LIMIT} field with specified value.
     *
     * @param durationLimit new value for the {@value #COLUMN_NAME_DURATION_LIMIT} field.
     */
    public void setDurationLimit(final Integer durationLimit) {
        this.durationLimit = durationLimit;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_DURATION_LIMIT_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DURATION_LIMIT_TYPE} field.
     */
    public Integer getDurationLimitType() {
        return durationLimitType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DURATION_LIMIT_TYPE} field with specified value.
     *
     * @param durationLimitType new value for the {@value #COLUMN_NAME_DURATION_LIMIT_TYPE} field.
     */
    public void setDurationLimitType(final Integer durationLimitType) {
        this.durationLimitType = durationLimitType;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_TRANSFER_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_TRANSFER_TYPE} field.
     */
    public Integer getFareTransferType() {
        return fareTransferType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_TRANSFER_TYPE} field with specified value.
     *
     * @param fareTransferType new value for the {@value #COLUMN_NAME_FARE_TRANSFER_TYPE} field.
     */
    public void setFareTransferType(final Integer fareTransferType) {
        this.fareTransferType = fareTransferType;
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
     * {@code from_leg_group_id}; Foreign ID referencing fare_leg_rules.leg_group_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FROM_LEG_GROUP_ID)
    @XmlElement(name = COLUMN_NAME_FROM_LEG_GROUP_ID)
    private String fromLegGroupId;

    /**
     * {@code to_leg_group_id}; Foreign ID referencing fare_leg_rules.leg_group_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TO_LEG_GROUP_ID)
    @XmlElement(name = COLUMN_NAME_TO_LEG_GROUP_ID)
    private String toLegGroupId;

    /**
     * {@code transfer_count}; Non-zero integer; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_TRANSFER_COUNT)
    @XmlElement(name = COLUMN_NAME_TRANSFER_COUNT)
    private Integer transferCount;

    /**
     * {@code duration_limit}; Positive integer; Optional.
     */
    @JsonbProperty(COLUMN_NAME_DURATION_LIMIT)
    @XmlElement(name = COLUMN_NAME_DURATION_LIMIT)
    private Integer durationLimit;

    /**
     * {@code duration_limit_type}; Enum; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_DURATION_LIMIT_TYPE)
    @XmlElement(name = COLUMN_NAME_DURATION_LIMIT_TYPE)
    private Integer durationLimitType;

    /**
     * {@code fare_transfer_type}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_FARE_TRANSFER_TYPE)
    @XmlElement(name = COLUMN_NAME_FARE_TRANSFER_TYPE)
    private Integer fareTransferType;

    /**
     * {@code fare_product_id}; Foreign ID referencing fare_products.fare_product_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FARE_PRODUCT_ID)
    @XmlElement(name = COLUMN_NAME_FARE_PRODUCT_ID)
    private String fareProductId;
}
