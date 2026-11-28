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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#location_groupstxt">location_groups.txt</a>
 */
@XmlRootElement(name = "location_group")
@XmlAccessorType(XmlAccessType.FIELD)
public class LocationGroup {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "location_groups.txt";

    /**
     * The column name of the {@code location_group_id} field.
     */
    public static final String COLUMN_NAME_LOCATION_GROUP_ID = "location_group_id";

    /**
     * The column name of the {@code location_group_name} field.
     */
    public static final String COLUMN_NAME_LOCATION_GROUP_NAME = "location_group_name";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_LOCATION_GROUP_ID, COLUMN_NAME_LOCATION_GROUP_NAME);

    /**
     * Creates a new instance.
     */
    public LocationGroup() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "locationGroupId=" + locationGroupId +
               ",locationGroupName=" + locationGroupName +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationGroup that)) {
            return false;
        }
        return Objects.equals(locationGroupId, that.locationGroupId) &&
               Objects.equals(locationGroupName, that.locationGroupName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(locationGroupId, locationGroupName);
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
     * Returns current value of the {@value #COLUMN_NAME_LOCATION_GROUP_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LOCATION_GROUP_NAME} field.
     */
    public String getLocationGroupName() {
        return locationGroupName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LOCATION_GROUP_NAME} field with specified value.
     *
     * @param locationGroupName new value for the {@value #COLUMN_NAME_LOCATION_GROUP_NAME} field.
     */
    public void setLocationGroupName(final String locationGroupName) {
        this.locationGroupName = locationGroupName;
    }

    /**
     * {@code location_group_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_LOCATION_GROUP_ID)
    @XmlElement(name = COLUMN_NAME_LOCATION_GROUP_ID)
    private String locationGroupId;

    /**
     * {@code location_group_name}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_LOCATION_GROUP_NAME)
    @XmlElement(name = COLUMN_NAME_LOCATION_GROUP_NAME)
    private String locationGroupName;
}
