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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#stop_areastxt">stop_areas.txt</a>
 */
@XmlRootElement(name = "stop_area")
@XmlAccessorType(XmlAccessType.FIELD)
public class StopArea {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "stop_areas.txt";

    /**
     * The column name of the {@code area_id} field.
     */
    public static final String COLUMN_NAME_AREA_ID = "area_id";

    /**
     * The column name of the {@code stop_id} field.
     */
    public static final String COLUMN_NAME_STOP_ID = "stop_id";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_AREA_ID, COLUMN_NAME_STOP_ID);

    /**
     * Creates a new instance.
     */
    public StopArea() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "areaId=" + areaId +
               ",stopId=" + stopId +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StopArea that)) {
            return false;
        }
        return Objects.equals(areaId, that.areaId) &&
               Objects.equals(stopId, that.stopId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(areaId, stopId);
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
     * Returns current value of the {@value #COLUMN_NAME_STOP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_ID} field.
     */
    public String getStopId() {
        return stopId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_ID} field with specified value.
     *
     * @param stopId new value for the {@value #COLUMN_NAME_STOP_ID} field.
     */
    public void setStopId(final String stopId) {
        this.stopId = stopId;
    }

    /**
     * {@code area_id}; Foreign ID referencing areas.area_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_AREA_ID)
    @XmlElement(name = COLUMN_NAME_AREA_ID)
    private String areaId;

    /**
     * {@code stop_id}; Foreign ID referencing stops.stop_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_STOP_ID)
    @XmlElement(name = COLUMN_NAME_STOP_ID)
    private String stopId;
}
