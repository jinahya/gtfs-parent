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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#pathwaystxt">pathways.txt</a>
 */
@XmlRootElement(name = "pathway")
@XmlAccessorType(XmlAccessType.FIELD)
public class Pathway {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "pathways.txt";

    /**
     * The column name of the {@code pathway_id} field.
     */
    public static final String COLUMN_NAME_PATHWAY_ID = "pathway_id";

    /**
     * The column name of the {@code from_stop_id} field.
     */
    public static final String COLUMN_NAME_FROM_STOP_ID = "from_stop_id";

    /**
     * The column name of the {@code to_stop_id} field.
     */
    public static final String COLUMN_NAME_TO_STOP_ID = "to_stop_id";

    /**
     * The column name of the {@code pathway_mode} field.
     */
    public static final String COLUMN_NAME_PATHWAY_MODE = "pathway_mode";

    /**
     * The column name of the {@code is_bidirectional} field.
     */
    public static final String COLUMN_NAME_IS_BIDIRECTIONAL = "is_bidirectional";

    /**
     * The column name of the {@code length} field.
     */
    public static final String COLUMN_NAME_LENGTH = "length";

    /**
     * The column name of the {@code traversal_time} field.
     */
    public static final String COLUMN_NAME_TRAVERSAL_TIME = "traversal_time";

    /**
     * The column name of the {@code stair_count} field.
     */
    public static final String COLUMN_NAME_STAIR_COUNT = "stair_count";

    /**
     * The column name of the {@code max_slope} field.
     */
    public static final String COLUMN_NAME_MAX_SLOPE = "max_slope";

    /**
     * The column name of the {@code min_width} field.
     */
    public static final String COLUMN_NAME_MIN_WIDTH = "min_width";

    /**
     * The column name of the {@code signposted_as} field.
     */
    public static final String COLUMN_NAME_SIGNPOSTED_AS = "signposted_as";

    /**
     * The column name of the {@code reversed_signposted_as} field.
     */
    public static final String COLUMN_NAME_REVERSED_SIGNPOSTED_AS = "reversed_signposted_as";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_PATHWAY_ID, COLUMN_NAME_FROM_STOP_ID, COLUMN_NAME_TO_STOP_ID, COLUMN_NAME_PATHWAY_MODE, COLUMN_NAME_IS_BIDIRECTIONAL, COLUMN_NAME_LENGTH, COLUMN_NAME_TRAVERSAL_TIME, COLUMN_NAME_STAIR_COUNT, COLUMN_NAME_MAX_SLOPE, COLUMN_NAME_MIN_WIDTH, COLUMN_NAME_SIGNPOSTED_AS, COLUMN_NAME_REVERSED_SIGNPOSTED_AS);

    /**
     * Creates a new instance.
     */
    public Pathway() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "pathwayId=" + pathwayId +
               ",fromStopId=" + fromStopId +
               ",toStopId=" + toStopId +
               ",pathwayMode=" + pathwayMode +
               ",isBidirectional=" + isBidirectional +
               ",length=" + length +
               ",traversalTime=" + traversalTime +
               ",stairCount=" + stairCount +
               ",maxSlope=" + maxSlope +
               ",minWidth=" + minWidth +
               ",signpostedAs=" + signpostedAs +
               ",reversedSignpostedAs=" + reversedSignpostedAs +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pathway that)) {
            return false;
        }
        return Objects.equals(pathwayId, that.pathwayId) &&
               Objects.equals(fromStopId, that.fromStopId) &&
               Objects.equals(toStopId, that.toStopId) &&
               Objects.equals(pathwayMode, that.pathwayMode) &&
               Objects.equals(isBidirectional, that.isBidirectional) &&
               Objects.equals(length, that.length) &&
               Objects.equals(traversalTime, that.traversalTime) &&
               Objects.equals(stairCount, that.stairCount) &&
               Objects.equals(maxSlope, that.maxSlope) &&
               Objects.equals(minWidth, that.minWidth) &&
               Objects.equals(signpostedAs, that.signpostedAs) &&
               Objects.equals(reversedSignpostedAs, that.reversedSignpostedAs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pathwayId, fromStopId, toStopId, pathwayMode, isBidirectional, length, traversalTime, stairCount, maxSlope, minWidth, signpostedAs, reversedSignpostedAs);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PATHWAY_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PATHWAY_ID} field.
     */
    public String getPathwayId() {
        return pathwayId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PATHWAY_ID} field with specified value.
     *
     * @param pathwayId new value for the {@value #COLUMN_NAME_PATHWAY_ID} field.
     */
    public void setPathwayId(final String pathwayId) {
        this.pathwayId = pathwayId;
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
     * Returns current value of the {@value #COLUMN_NAME_PATHWAY_MODE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PATHWAY_MODE} field.
     */
    public Integer getPathwayMode() {
        return pathwayMode;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PATHWAY_MODE} field with specified value.
     *
     * @param pathwayMode new value for the {@value #COLUMN_NAME_PATHWAY_MODE} field.
     */
    public void setPathwayMode(final Integer pathwayMode) {
        this.pathwayMode = pathwayMode;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_IS_BIDIRECTIONAL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_IS_BIDIRECTIONAL} field.
     */
    public Integer getIsBidirectional() {
        return isBidirectional;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_IS_BIDIRECTIONAL} field with specified value.
     *
     * @param isBidirectional new value for the {@value #COLUMN_NAME_IS_BIDIRECTIONAL} field.
     */
    public void setIsBidirectional(final Integer isBidirectional) {
        this.isBidirectional = isBidirectional;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LENGTH} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LENGTH} field.
     */
    public Double getLength() {
        return length;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LENGTH} field with specified value.
     *
     * @param length new value for the {@value #COLUMN_NAME_LENGTH} field.
     */
    public void setLength(final Double length) {
        this.length = length;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TRAVERSAL_TIME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRAVERSAL_TIME} field.
     */
    public Integer getTraversalTime() {
        return traversalTime;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRAVERSAL_TIME} field with specified value.
     *
     * @param traversalTime new value for the {@value #COLUMN_NAME_TRAVERSAL_TIME} field.
     */
    public void setTraversalTime(final Integer traversalTime) {
        this.traversalTime = traversalTime;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STAIR_COUNT} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STAIR_COUNT} field.
     */
    public Integer getStairCount() {
        return stairCount;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STAIR_COUNT} field with specified value.
     *
     * @param stairCount new value for the {@value #COLUMN_NAME_STAIR_COUNT} field.
     */
    public void setStairCount(final Integer stairCount) {
        this.stairCount = stairCount;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_MAX_SLOPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_MAX_SLOPE} field.
     */
    public Double getMaxSlope() {
        return maxSlope;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_MAX_SLOPE} field with specified value.
     *
     * @param maxSlope new value for the {@value #COLUMN_NAME_MAX_SLOPE} field.
     */
    public void setMaxSlope(final Double maxSlope) {
        this.maxSlope = maxSlope;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_MIN_WIDTH} field.
     *
     * @return current value of the {@value #COLUMN_NAME_MIN_WIDTH} field.
     */
    public Double getMinWidth() {
        return minWidth;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_MIN_WIDTH} field with specified value.
     *
     * @param minWidth new value for the {@value #COLUMN_NAME_MIN_WIDTH} field.
     */
    public void setMinWidth(final Double minWidth) {
        this.minWidth = minWidth;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SIGNPOSTED_AS} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SIGNPOSTED_AS} field.
     */
    public String getSignpostedAs() {
        return signpostedAs;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SIGNPOSTED_AS} field with specified value.
     *
     * @param signpostedAs new value for the {@value #COLUMN_NAME_SIGNPOSTED_AS} field.
     */
    public void setSignpostedAs(final String signpostedAs) {
        this.signpostedAs = signpostedAs;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_REVERSED_SIGNPOSTED_AS} field.
     *
     * @return current value of the {@value #COLUMN_NAME_REVERSED_SIGNPOSTED_AS} field.
     */
    public String getReversedSignpostedAs() {
        return reversedSignpostedAs;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_REVERSED_SIGNPOSTED_AS} field with specified value.
     *
     * @param reversedSignpostedAs new value for the {@value #COLUMN_NAME_REVERSED_SIGNPOSTED_AS} field.
     */
    public void setReversedSignpostedAs(final String reversedSignpostedAs) {
        this.reversedSignpostedAs = reversedSignpostedAs;
    }

    /**
     * {@code pathway_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_PATHWAY_ID)
    @XmlElement(name = COLUMN_NAME_PATHWAY_ID)
    private String pathwayId;

    /**
     * {@code from_stop_id}; Foreign ID referencing stops.stop_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_FROM_STOP_ID)
    @XmlElement(name = COLUMN_NAME_FROM_STOP_ID)
    private String fromStopId;

    /**
     * {@code to_stop_id}; Foreign ID referencing stops.stop_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_TO_STOP_ID)
    @XmlElement(name = COLUMN_NAME_TO_STOP_ID)
    private String toStopId;

    /**
     * {@code pathway_mode}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_PATHWAY_MODE)
    @XmlElement(name = COLUMN_NAME_PATHWAY_MODE)
    private Integer pathwayMode;

    /**
     * {@code is_bidirectional}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_IS_BIDIRECTIONAL)
    @XmlElement(name = COLUMN_NAME_IS_BIDIRECTIONAL)
    private Integer isBidirectional;

    /**
     * {@code length}; Non-negative float; Optional.
     */
    @JsonbProperty(COLUMN_NAME_LENGTH)
    @XmlElement(name = COLUMN_NAME_LENGTH)
    private Double length;

    /**
     * {@code traversal_time}; Positive integer; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TRAVERSAL_TIME)
    @XmlElement(name = COLUMN_NAME_TRAVERSAL_TIME)
    private Integer traversalTime;

    /**
     * {@code stair_count}; Non-null integer; Optional.
     */
    @JsonbProperty(COLUMN_NAME_STAIR_COUNT)
    @XmlElement(name = COLUMN_NAME_STAIR_COUNT)
    private Integer stairCount;

    /**
     * {@code max_slope}; Float; Optional.
     */
    @JsonbProperty(COLUMN_NAME_MAX_SLOPE)
    @XmlElement(name = COLUMN_NAME_MAX_SLOPE)
    private Double maxSlope;

    /**
     * {@code min_width}; Positive float; Optional.
     */
    @JsonbProperty(COLUMN_NAME_MIN_WIDTH)
    @XmlElement(name = COLUMN_NAME_MIN_WIDTH)
    private Double minWidth;

    /**
     * {@code signposted_as}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_SIGNPOSTED_AS)
    @XmlElement(name = COLUMN_NAME_SIGNPOSTED_AS)
    private String signpostedAs;

    /**
     * {@code reversed_signposted_as}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_REVERSED_SIGNPOSTED_AS)
    @XmlElement(name = COLUMN_NAME_REVERSED_SIGNPOSTED_AS)
    private String reversedSignpostedAs;
}
