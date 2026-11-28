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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#fare_mediatxt">fare_media.txt</a>
 */
@XmlRootElement(name = "fare_media")
@XmlAccessorType(XmlAccessType.FIELD)
public class FareMedia {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "fare_media.txt";

    /**
     * The column name of the {@code fare_media_id} field.
     */
    public static final String COLUMN_NAME_FARE_MEDIA_ID = "fare_media_id";

    /**
     * The column name of the {@code fare_media_name} field.
     */
    public static final String COLUMN_NAME_FARE_MEDIA_NAME = "fare_media_name";

    /**
     * The column name of the {@code fare_media_type} field.
     */
    public static final String COLUMN_NAME_FARE_MEDIA_TYPE = "fare_media_type";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_FARE_MEDIA_ID, COLUMN_NAME_FARE_MEDIA_NAME, COLUMN_NAME_FARE_MEDIA_TYPE);

    /**
     * Creates a new instance.
     */
    public FareMedia() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "fareMediaId=" + fareMediaId +
               ",fareMediaName=" + fareMediaName +
               ",fareMediaType=" + fareMediaType +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FareMedia that)) {
            return false;
        }
        return Objects.equals(fareMediaId, that.fareMediaId) &&
               Objects.equals(fareMediaName, that.fareMediaName) &&
               Objects.equals(fareMediaType, that.fareMediaType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fareMediaId, fareMediaName, fareMediaType);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_MEDIA_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_MEDIA_ID} field.
     */
    public String getFareMediaId() {
        return fareMediaId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_MEDIA_ID} field with specified value.
     *
     * @param fareMediaId new value for the {@value #COLUMN_NAME_FARE_MEDIA_ID} field.
     */
    public void setFareMediaId(final String fareMediaId) {
        this.fareMediaId = fareMediaId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_MEDIA_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_MEDIA_NAME} field.
     */
    public String getFareMediaName() {
        return fareMediaName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_MEDIA_NAME} field with specified value.
     *
     * @param fareMediaName new value for the {@value #COLUMN_NAME_FARE_MEDIA_NAME} field.
     */
    public void setFareMediaName(final String fareMediaName) {
        this.fareMediaName = fareMediaName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_MEDIA_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_MEDIA_TYPE} field.
     */
    public Integer getFareMediaType() {
        return fareMediaType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_MEDIA_TYPE} field with specified value.
     *
     * @param fareMediaType new value for the {@value #COLUMN_NAME_FARE_MEDIA_TYPE} field.
     */
    public void setFareMediaType(final Integer fareMediaType) {
        this.fareMediaType = fareMediaType;
    }

    /**
     * {@code fare_media_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_FARE_MEDIA_ID)
    @XmlElement(name = COLUMN_NAME_FARE_MEDIA_ID)
    private String fareMediaId;

    /**
     * {@code fare_media_name}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FARE_MEDIA_NAME)
    @XmlElement(name = COLUMN_NAME_FARE_MEDIA_NAME)
    private String fareMediaName;

    /**
     * {@code fare_media_type}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_FARE_MEDIA_TYPE)
    @XmlElement(name = COLUMN_NAME_FARE_MEDIA_TYPE)
    private Integer fareMediaType;
}
