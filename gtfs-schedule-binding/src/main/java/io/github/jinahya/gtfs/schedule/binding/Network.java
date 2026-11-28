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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#networkstxt">networks.txt</a>
 */
@XmlRootElement(name = "network")
@XmlAccessorType(XmlAccessType.FIELD)
public class Network {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "networks.txt";

    /**
     * The column name of the {@code network_id} field.
     */
    public static final String COLUMN_NAME_NETWORK_ID = "network_id";

    /**
     * The column name of the {@code network_name} field.
     */
    public static final String COLUMN_NAME_NETWORK_NAME = "network_name";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_NETWORK_ID, COLUMN_NAME_NETWORK_NAME);

    /**
     * Creates a new instance.
     */
    public Network() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "networkId=" + networkId +
               ",networkName=" + networkName +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Network that)) {
            return false;
        }
        return Objects.equals(networkId, that.networkId) &&
               Objects.equals(networkName, that.networkName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(networkId, networkName);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_NETWORK_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_NETWORK_ID} field.
     */
    public String getNetworkId() {
        return networkId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_NETWORK_ID} field with specified value.
     *
     * @param networkId new value for the {@value #COLUMN_NAME_NETWORK_ID} field.
     */
    public void setNetworkId(final String networkId) {
        this.networkId = networkId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_NETWORK_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_NETWORK_NAME} field.
     */
    public String getNetworkName() {
        return networkName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_NETWORK_NAME} field with specified value.
     *
     * @param networkName new value for the {@value #COLUMN_NAME_NETWORK_NAME} field.
     */
    public void setNetworkName(final String networkName) {
        this.networkName = networkName;
    }

    /**
     * {@code network_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_NETWORK_ID)
    @XmlElement(name = COLUMN_NAME_NETWORK_ID)
    private String networkId;

    /**
     * {@code network_name}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_NETWORK_NAME)
    @XmlElement(name = COLUMN_NAME_NETWORK_NAME)
    private String networkName;
}
