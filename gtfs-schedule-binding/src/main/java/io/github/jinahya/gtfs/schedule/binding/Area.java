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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#areastxt">areas.txt</a>
 */
@XmlRootElement(name = "area")
@XmlAccessorType(XmlAccessType.FIELD)
public class Area {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "areas.txt";

    /**
     * The column name of the {@code area_id} field.
     */
    public static final String COLUMN_NAME_AREA_ID = "area_id";

    /**
     * The column name of the {@code area_name} field.
     */
    public static final String COLUMN_NAME_AREA_NAME = "area_name";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_AREA_ID, COLUMN_NAME_AREA_NAME);

    /**
     * Creates a new instance.
     */
    public Area() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "areaId=" + areaId +
               ",areaName=" + areaName +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Area that)) {
            return false;
        }
        return Objects.equals(areaId, that.areaId) &&
               Objects.equals(areaName, that.areaName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(areaId, areaName);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_AREA_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AREA_ID} field.
     */
    public String getAreaId() {
        return areaId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AREA_ID} field with specified value.
     *
     * @param areaId new value for the {@value #COLUMN_NAME_AREA_ID} field.
     */
    public void setAreaId(final String areaId) {
        this.areaId = areaId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_AREA_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AREA_NAME} field.
     */
    public String getAreaName() {
        return areaName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AREA_NAME} field with specified value.
     *
     * @param areaName new value for the {@value #COLUMN_NAME_AREA_NAME} field.
     */
    public void setAreaName(final String areaName) {
        this.areaName = areaName;
    }

    /**
     * {@code area_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_AREA_ID)
    @XmlElement(name = COLUMN_NAME_AREA_ID)
    private String areaId;

    /**
     * {@code area_name}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_AREA_NAME)
    @XmlElement(name = COLUMN_NAME_AREA_NAME)
    private String areaName;
}
