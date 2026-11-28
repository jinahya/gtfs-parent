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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#location_group_stopstxt">location_group_stops.txt</a>
 */
@XmlRootElement(name = "location_group_stop")
@XmlAccessorType(XmlAccessType.FIELD)
public class LocationGroupStop {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "location_group_stops.txt";

    /**
     * The column name of the {@code location_group_id} field.
     */
    public static final String COLUMN_NAME_LOCATION_GROUP_ID = "location_group_id";

    /**
     * The column name of the {@code stop_id} field.
     */
    public static final String COLUMN_NAME_STOP_ID = "stop_id";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_LOCATION_GROUP_ID, COLUMN_NAME_STOP_ID);

    /**
     * Creates a new instance.
     */
    public LocationGroupStop() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "locationGroupId=" + locationGroupId +
               ",stopId=" + stopId +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationGroupStop that)) {
            return false;
        }
        return Objects.equals(locationGroupId, that.locationGroupId) &&
               Objects.equals(stopId, that.stopId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(locationGroupId, stopId);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LOCATION_GROUP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LOCATION_GROUP_ID} field.
     */
    public String getLocationGroupId() {
        return locationGroupId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LOCATION_GROUP_ID} field with specified value.
     *
     * @param locationGroupId new value for the {@value #COLUMN_NAME_LOCATION_GROUP_ID} field.
     */
    public void setLocationGroupId(final String locationGroupId) {
        this.locationGroupId = locationGroupId;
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
     * {@code location_group_id}; Foreign ID referencing location_groups.location_group_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_LOCATION_GROUP_ID)
    @XmlElement(name = COLUMN_NAME_LOCATION_GROUP_ID)
    private String locationGroupId;

    /**
     * {@code stop_id}; Foreign ID referencing stops.stop_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_STOP_ID)
    @XmlElement(name = COLUMN_NAME_STOP_ID)
    private String stopId;
}
