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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#calendar_datestxt">calendar_dates.txt</a>
 */
@XmlRootElement(name = "calendar_date")
@XmlAccessorType(XmlAccessType.FIELD)
public class CalendarDate {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "calendar_dates.txt";

    /**
     * The column name of the {@code service_id} field.
     */
    public static final String COLUMN_NAME_SERVICE_ID = "service_id";

    /**
     * The column name of the {@code date} field.
     */
    public static final String COLUMN_NAME_DATE = "date";

    /**
     * The column name of the {@code exception_type} field.
     */
    public static final String COLUMN_NAME_EXCEPTION_TYPE = "exception_type";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_SERVICE_ID, COLUMN_NAME_DATE, COLUMN_NAME_EXCEPTION_TYPE);

    /**
     * Creates a new instance.
     */
    public CalendarDate() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "serviceId=" + serviceId +
               ",date=" + date +
               ",exceptionType=" + exceptionType +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarDate that)) {
            return false;
        }
        return Objects.equals(serviceId, that.serviceId) &&
               Objects.equals(date, that.date) &&
               Objects.equals(exceptionType, that.exceptionType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(serviceId, date, exceptionType);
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
     * Returns current value of the {@value #COLUMN_NAME_DATE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DATE} field.
     */
    public String getDate() {
        return date;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DATE} field with specified value.
     *
     * @param date new value for the {@value #COLUMN_NAME_DATE} field.
     */
    public void setDate(final String date) {
        this.date = date;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_EXCEPTION_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_EXCEPTION_TYPE} field.
     */
    public Integer getExceptionType() {
        return exceptionType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_EXCEPTION_TYPE} field with specified value.
     *
     * @param exceptionType new value for the {@value #COLUMN_NAME_EXCEPTION_TYPE} field.
     */
    public void setExceptionType(final Integer exceptionType) {
        this.exceptionType = exceptionType;
    }

    /**
     * {@code service_id}; Foreign ID referencing calendar.service_id or ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_SERVICE_ID)
    @XmlElement(name = COLUMN_NAME_SERVICE_ID)
    private String serviceId;

    /**
     * {@code date}; Date; Required.
     */
    @JsonbProperty(COLUMN_NAME_DATE)
    @XmlElement(name = COLUMN_NAME_DATE)
    private String date;

    /**
     * {@code exception_type}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_EXCEPTION_TYPE)
    @XmlElement(name = COLUMN_NAME_EXCEPTION_TYPE)
    private Integer exceptionType;
}
