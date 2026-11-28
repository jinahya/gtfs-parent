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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#calendartxt">calendar.txt</a>
 */
@XmlRootElement(name = "calendar")
@XmlAccessorType(XmlAccessType.FIELD)
public class Calendar {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "calendar.txt";

    /**
     * The column name of the {@code service_id} field.
     */
    public static final String COLUMN_NAME_SERVICE_ID = "service_id";

    /**
     * The column name of the {@code monday} field.
     */
    public static final String COLUMN_NAME_MONDAY = "monday";

    /**
     * The column name of the {@code tuesday} field.
     */
    public static final String COLUMN_NAME_TUESDAY = "tuesday";

    /**
     * The column name of the {@code wednesday} field.
     */
    public static final String COLUMN_NAME_WEDNESDAY = "wednesday";

    /**
     * The column name of the {@code thursday} field.
     */
    public static final String COLUMN_NAME_THURSDAY = "thursday";

    /**
     * The column name of the {@code friday} field.
     */
    public static final String COLUMN_NAME_FRIDAY = "friday";

    /**
     * The column name of the {@code saturday} field.
     */
    public static final String COLUMN_NAME_SATURDAY = "saturday";

    /**
     * The column name of the {@code sunday} field.
     */
    public static final String COLUMN_NAME_SUNDAY = "sunday";

    /**
     * The column name of the {@code start_date} field.
     */
    public static final String COLUMN_NAME_START_DATE = "start_date";

    /**
     * The column name of the {@code end_date} field.
     */
    public static final String COLUMN_NAME_END_DATE = "end_date";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_SERVICE_ID, COLUMN_NAME_MONDAY, COLUMN_NAME_TUESDAY, COLUMN_NAME_WEDNESDAY, COLUMN_NAME_THURSDAY, COLUMN_NAME_FRIDAY, COLUMN_NAME_SATURDAY, COLUMN_NAME_SUNDAY, COLUMN_NAME_START_DATE, COLUMN_NAME_END_DATE);

    /**
     * Creates a new instance.
     */
    public Calendar() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "serviceId=" + serviceId +
               ",monday=" + monday +
               ",tuesday=" + tuesday +
               ",wednesday=" + wednesday +
               ",thursday=" + thursday +
               ",friday=" + friday +
               ",saturday=" + saturday +
               ",sunday=" + sunday +
               ",startDate=" + startDate +
               ",endDate=" + endDate +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Calendar that)) {
            return false;
        }
        return Objects.equals(serviceId, that.serviceId) &&
               Objects.equals(monday, that.monday) &&
               Objects.equals(tuesday, that.tuesday) &&
               Objects.equals(wednesday, that.wednesday) &&
               Objects.equals(thursday, that.thursday) &&
               Objects.equals(friday, that.friday) &&
               Objects.equals(saturday, that.saturday) &&
               Objects.equals(sunday, that.sunday) &&
               Objects.equals(startDate, that.startDate) &&
               Objects.equals(endDate, that.endDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(serviceId, monday, tuesday, wednesday, thursday, friday, saturday, sunday, startDate, endDate);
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
     * Returns current value of the {@value #COLUMN_NAME_MONDAY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_MONDAY} field.
     */
    public Integer getMonday() {
        return monday;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_MONDAY} field with specified value.
     *
     * @param monday new value for the {@value #COLUMN_NAME_MONDAY} field.
     */
    public void setMonday(final Integer monday) {
        this.monday = monday;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TUESDAY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TUESDAY} field.
     */
    public Integer getTuesday() {
        return tuesday;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TUESDAY} field with specified value.
     *
     * @param tuesday new value for the {@value #COLUMN_NAME_TUESDAY} field.
     */
    public void setTuesday(final Integer tuesday) {
        this.tuesday = tuesday;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_WEDNESDAY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_WEDNESDAY} field.
     */
    public Integer getWednesday() {
        return wednesday;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_WEDNESDAY} field with specified value.
     *
     * @param wednesday new value for the {@value #COLUMN_NAME_WEDNESDAY} field.
     */
    public void setWednesday(final Integer wednesday) {
        this.wednesday = wednesday;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_THURSDAY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_THURSDAY} field.
     */
    public Integer getThursday() {
        return thursday;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_THURSDAY} field with specified value.
     *
     * @param thursday new value for the {@value #COLUMN_NAME_THURSDAY} field.
     */
    public void setThursday(final Integer thursday) {
        this.thursday = thursday;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FRIDAY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FRIDAY} field.
     */
    public Integer getFriday() {
        return friday;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FRIDAY} field with specified value.
     *
     * @param friday new value for the {@value #COLUMN_NAME_FRIDAY} field.
     */
    public void setFriday(final Integer friday) {
        this.friday = friday;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SATURDAY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SATURDAY} field.
     */
    public Integer getSaturday() {
        return saturday;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SATURDAY} field with specified value.
     *
     * @param saturday new value for the {@value #COLUMN_NAME_SATURDAY} field.
     */
    public void setSaturday(final Integer saturday) {
        this.saturday = saturday;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SUNDAY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SUNDAY} field.
     */
    public Integer getSunday() {
        return sunday;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SUNDAY} field with specified value.
     *
     * @param sunday new value for the {@value #COLUMN_NAME_SUNDAY} field.
     */
    public void setSunday(final Integer sunday) {
        this.sunday = sunday;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_START_DATE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_START_DATE} field.
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_START_DATE} field with specified value.
     *
     * @param startDate new value for the {@value #COLUMN_NAME_START_DATE} field.
     */
    public void setStartDate(final String startDate) {
        this.startDate = startDate;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_END_DATE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_END_DATE} field.
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_END_DATE} field with specified value.
     *
     * @param endDate new value for the {@value #COLUMN_NAME_END_DATE} field.
     */
    public void setEndDate(final String endDate) {
        this.endDate = endDate;
    }

    /**
     * {@code service_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_SERVICE_ID)
    @XmlElement(name = COLUMN_NAME_SERVICE_ID)
    private String serviceId;

    /**
     * {@code monday}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_MONDAY)
    @XmlElement(name = COLUMN_NAME_MONDAY)
    private Integer monday;

    /**
     * {@code tuesday}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_TUESDAY)
    @XmlElement(name = COLUMN_NAME_TUESDAY)
    private Integer tuesday;

    /**
     * {@code wednesday}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_WEDNESDAY)
    @XmlElement(name = COLUMN_NAME_WEDNESDAY)
    private Integer wednesday;

    /**
     * {@code thursday}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_THURSDAY)
    @XmlElement(name = COLUMN_NAME_THURSDAY)
    private Integer thursday;

    /**
     * {@code friday}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_FRIDAY)
    @XmlElement(name = COLUMN_NAME_FRIDAY)
    private Integer friday;

    /**
     * {@code saturday}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_SATURDAY)
    @XmlElement(name = COLUMN_NAME_SATURDAY)
    private Integer saturday;

    /**
     * {@code sunday}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_SUNDAY)
    @XmlElement(name = COLUMN_NAME_SUNDAY)
    private Integer sunday;

    /**
     * {@code start_date}; Date; Required.
     */
    @JsonbProperty(COLUMN_NAME_START_DATE)
    @XmlElement(name = COLUMN_NAME_START_DATE)
    private String startDate;

    /**
     * {@code end_date}; Date; Required.
     */
    @JsonbProperty(COLUMN_NAME_END_DATE)
    @XmlElement(name = COLUMN_NAME_END_DATE)
    private String endDate;
}
