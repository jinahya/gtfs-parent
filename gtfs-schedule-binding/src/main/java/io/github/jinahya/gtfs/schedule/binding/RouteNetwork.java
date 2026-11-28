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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#route_networkstxt">route_networks.txt</a>
 */
@XmlRootElement(name = "route_network")
@XmlAccessorType(XmlAccessType.FIELD)
public class RouteNetwork {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "route_networks.txt";

    /**
     * The column name of the {@code network_id} field.
     */
    public static final String COLUMN_NAME_NETWORK_ID = "network_id";

    /**
     * The column name of the {@code route_id} field.
     */
    public static final String COLUMN_NAME_ROUTE_ID = "route_id";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_NETWORK_ID, COLUMN_NAME_ROUTE_ID);

    /**
     * Creates a new instance.
     */
    public RouteNetwork() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "networkId=" + networkId +
               ",routeId=" + routeId +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RouteNetwork that)) {
            return false;
        }
        return Objects.equals(networkId, that.networkId) &&
               Objects.equals(routeId, that.routeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(networkId, routeId);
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
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_ID} field.
     */
    public String getRouteId() {
        return routeId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_ID} field with specified value.
     *
     * @param routeId new value for the {@value #COLUMN_NAME_ROUTE_ID} field.
     */
    public void setRouteId(final String routeId) {
        this.routeId = routeId;
    }

    /**
     * {@code network_id}; Foreign ID referencing networks.network_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_NETWORK_ID)
    @XmlElement(name = COLUMN_NAME_NETWORK_ID)
    private String networkId;

    /**
     * {@code route_id}; Foreign ID referencing routes.route_id; Required.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_ID)
    @XmlElement(name = COLUMN_NAME_ROUTE_ID)
    private String routeId;
}
