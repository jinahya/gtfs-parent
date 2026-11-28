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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#frequenciestxt">frequencies.txt</a>
 */
@XmlRootElement(name = "frequency")
@XmlAccessorType(XmlAccessType.FIELD)
public class Frequency {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "frequencies.txt";

    /**
     * The column name of the {@code trip_id} field.
     */
    public static final String COLUMN_NAME_TRIP_ID = "trip_id";

    /**
     * The column name of the {@code start_time} field.
     */
    public static final String COLUMN_NAME_START_TIME = "start_time";

    /**
     * The column name of the {@code end_time} field.
     */
    public static final String COLUMN_NAME_END_TIME = "end_time";

    /**
     * The column name of the {@code headway_secs} field.
     */
    public static final String COLUMN_NAME_HEADWAY_SECS = "headway_secs";

    /**
     * The column name of the {@code exact_times} field.
     */
    public static final String COLUMN_NAME_EXACT_TIMES = "exact_times";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_TRIP_ID, COLUMN_NAME_START_TIME, COLUMN_NAME_END_TIME, COLUMN_NAME_HEADWAY_SECS, COLUMN_NAME_EXACT_TIMES);

    /**
     * Creates a new instance.
     */
    public Frequency() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "tripId=" + tripId +
               ",startTime=" + startTime +
               ",endTime=" + endTime +
               ",headwaySecs=" + headwaySecs +
               ",exactTimes=" + exactTimes +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Frequency that)) {
            return false;
        }
        return Objects.equals(tripId, that.tripId) &&
               Objects.equals(startTime, that.startTime) &&
               Objects.equals(endTime, that.endTime) &&
               Objects.equals(headwaySecs, that.headwaySecs) &&
               Objects.equals(exactTimes, that.exactTimes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tripId, startTime, endTime, headwaySecs, exactTimes);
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
     * Returns current value of the {@value #COLUMN_NAME_HEADWAY_SECS} field.
     *
     * @return current value of the {@value #COLUMN_NAME_HEADWAY_SECS} field.
     */
    public Integer getHeadwaySecs() {
        return headwaySecs;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_HEADWAY_SECS} field with specified value.
     *
     * @param headwaySecs new value for the {@value #COLUMN_NAME_HEADWAY_SECS} field.
     */
    public void setHeadwaySecs(final Integer headwaySecs) {
        this.headwaySecs = headwaySecs;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_EXACT_TIMES} field.
     *
     * @return current value of the {@value #COLUMN_NAME_EXACT_TIMES} field.
     */
    public Integer getExactTimes() {
        return exactTimes;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_EXACT_TIMES} field with specified value.
     *
     * @param exactTimes new value for the {@value #COLUMN_NAME_EXACT_TIMES} field.
     */
    public void setExactTimes(final Integer exactTimes) {
        this.exactTimes = exactTimes;
    }

    /**
     * {@code trip_id}; Foreign ID referencing trips.trip_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_TRIP_ID)
    @XmlElement(name = COLUMN_NAME_TRIP_ID)
    private String tripId;

    /**
     * {@code start_time}; Time; Required.
     */
    @JsonbProperty(COLUMN_NAME_START_TIME)
    @XmlElement(name = COLUMN_NAME_START_TIME)
    private String startTime;

    /**
     * {@code end_time}; Time; Required.
     */
    @JsonbProperty(COLUMN_NAME_END_TIME)
    @XmlElement(name = COLUMN_NAME_END_TIME)
    private String endTime;

    /**
     * {@code headway_secs}; Positive integer; Required.
     */
    @JsonbProperty(COLUMN_NAME_HEADWAY_SECS)
    @XmlElement(name = COLUMN_NAME_HEADWAY_SECS)
    private Integer headwaySecs;

    /**
     * {@code exact_times}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_EXACT_TIMES)
    @XmlElement(name = COLUMN_NAME_EXACT_TIMES)
    private Integer exactTimes;
}
