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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#timeframestxt">timeframes.txt</a>
 */
@XmlRootElement(name = "timeframe")
@XmlAccessorType(XmlAccessType.FIELD)
public class Timeframe {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "timeframes.txt";

    /**
     * The column name of the {@code timeframe_group_id} field.
     */
    public static final String COLUMN_NAME_TIMEFRAME_GROUP_ID = "timeframe_group_id";

    /**
     * The column name of the {@code start_time} field.
     */
    public static final String COLUMN_NAME_START_TIME = "start_time";

    /**
     * The column name of the {@code end_time} field.
     */
    public static final String COLUMN_NAME_END_TIME = "end_time";

    /**
     * The column name of the {@code service_id} field.
     */
    public static final String COLUMN_NAME_SERVICE_ID = "service_id";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_TIMEFRAME_GROUP_ID, COLUMN_NAME_START_TIME, COLUMN_NAME_END_TIME, COLUMN_NAME_SERVICE_ID);

    /**
     * Creates a new instance.
     */
    public Timeframe() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "timeframeGroupId=" + timeframeGroupId +
               ",startTime=" + startTime +
               ",endTime=" + endTime +
               ",serviceId=" + serviceId +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeframe that)) {
            return false;
        }
        return Objects.equals(timeframeGroupId, that.timeframeGroupId) &&
               Objects.equals(startTime, that.startTime) &&
               Objects.equals(endTime, that.endTime) &&
               Objects.equals(serviceId, that.serviceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timeframeGroupId, startTime, endTime, serviceId);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TIMEFRAME_GROUP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TIMEFRAME_GROUP_ID} field.
     */
    public String getTimeframeGroupId() {
        return timeframeGroupId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TIMEFRAME_GROUP_ID} field with specified value.
     *
     * @param timeframeGroupId new value for the {@value #COLUMN_NAME_TIMEFRAME_GROUP_ID} field.
     */
    public void setTimeframeGroupId(final String timeframeGroupId) {
        this.timeframeGroupId = timeframeGroupId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_START_TIME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_START_TIME} field.
     */
    public String getStartTime() {
        return startTime;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_START_TIME} field with specified value.
     *
     * @param startTime new value for the {@value #COLUMN_NAME_START_TIME} field.
     */
    public void setStartTime(final String startTime) {
        this.startTime = startTime;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_END_TIME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_END_TIME} field.
     */
    public String getEndTime() {
        return endTime;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_END_TIME} field with specified value.
     *
     * @param endTime new value for the {@value #COLUMN_NAME_END_TIME} field.
     */
    public void setEndTime(final String endTime) {
        this.endTime = endTime;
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
     * {@code timeframe_group_id}; ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_TIMEFRAME_GROUP_ID)
    @XmlElement(name = COLUMN_NAME_TIMEFRAME_GROUP_ID)
    private String timeframeGroupId;

    /**
     * {@code start_time}; Local time; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_START_TIME)
    @XmlElement(name = COLUMN_NAME_START_TIME)
    private String startTime;

    /**
     * {@code end_time}; Local time; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_END_TIME)
    @XmlElement(name = COLUMN_NAME_END_TIME)
    private String endTime;

    /**
     * {@code service_id}; Foreign ID referencing calendar.service_id or calendar_dates.service_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_SERVICE_ID)
    @XmlElement(name = COLUMN_NAME_SERVICE_ID)
    private String serviceId;
}
