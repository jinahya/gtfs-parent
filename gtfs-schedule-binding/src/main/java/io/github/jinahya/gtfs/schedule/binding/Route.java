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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#routestxt">routes.txt</a>
 */
@XmlRootElement(name = "route")
@XmlAccessorType(XmlAccessType.FIELD)
public class Route {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "routes.txt";

    /**
     * The column name of the {@code route_id} field.
     */
    public static final String COLUMN_NAME_ROUTE_ID = "route_id";

    /**
     * The column name of the {@code agency_id} field.
     */
    public static final String COLUMN_NAME_AGENCY_ID = "agency_id";

    /**
     * The column name of the {@code route_short_name} field.
     */
    public static final String COLUMN_NAME_ROUTE_SHORT_NAME = "route_short_name";

    /**
     * The column name of the {@code route_long_name} field.
     */
    public static final String COLUMN_NAME_ROUTE_LONG_NAME = "route_long_name";

    /**
     * The column name of the {@code route_desc} field.
     */
    public static final String COLUMN_NAME_ROUTE_DESC = "route_desc";

    /**
     * The column name of the {@code route_type} field.
     */
    public static final String COLUMN_NAME_ROUTE_TYPE = "route_type";

    /**
     * The column name of the {@code route_url} field.
     */
    public static final String COLUMN_NAME_ROUTE_URL = "route_url";

    /**
     * The column name of the {@code route_color} field.
     */
    public static final String COLUMN_NAME_ROUTE_COLOR = "route_color";

    /**
     * The column name of the {@code route_text_color} field.
     */
    public static final String COLUMN_NAME_ROUTE_TEXT_COLOR = "route_text_color";

    /**
     * The column name of the {@code route_sort_order} field.
     */
    public static final String COLUMN_NAME_ROUTE_SORT_ORDER = "route_sort_order";

    /**
     * The column name of the {@code continuous_pickup} field.
     */
    public static final String COLUMN_NAME_CONTINUOUS_PICKUP = "continuous_pickup";

    /**
     * The column name of the {@code continuous_drop_off} field.
     */
    public static final String COLUMN_NAME_CONTINUOUS_DROP_OFF = "continuous_drop_off";

    /**
     * The column name of the {@code network_id} field.
     */
    public static final String COLUMN_NAME_NETWORK_ID = "network_id";

    /**
     * The column name of the {@code cemv_support} field.
     */
    public static final String COLUMN_NAME_CEMV_SUPPORT = "cemv_support";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_ROUTE_ID, COLUMN_NAME_AGENCY_ID, COLUMN_NAME_ROUTE_SHORT_NAME, COLUMN_NAME_ROUTE_LONG_NAME, COLUMN_NAME_ROUTE_DESC, COLUMN_NAME_ROUTE_TYPE, COLUMN_NAME_ROUTE_URL, COLUMN_NAME_ROUTE_COLOR, COLUMN_NAME_ROUTE_TEXT_COLOR, COLUMN_NAME_ROUTE_SORT_ORDER, COLUMN_NAME_CONTINUOUS_PICKUP, COLUMN_NAME_CONTINUOUS_DROP_OFF, COLUMN_NAME_NETWORK_ID, COLUMN_NAME_CEMV_SUPPORT);

    /**
     * Creates a new instance.
     */
    public Route() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "routeId=" + routeId +
               ",agencyId=" + agencyId +
               ",routeShortName=" + routeShortName +
               ",routeLongName=" + routeLongName +
               ",routeDesc=" + routeDesc +
               ",routeType=" + routeType +
               ",routeUrl=" + routeUrl +
               ",routeColor=" + routeColor +
               ",routeTextColor=" + routeTextColor +
               ",routeSortOrder=" + routeSortOrder +
               ",continuousPickup=" + continuousPickup +
               ",continuousDropOff=" + continuousDropOff +
               ",networkId=" + networkId +
               ",cemvSupport=" + cemvSupport +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Route that)) {
            return false;
        }
        return Objects.equals(routeId, that.routeId) &&
               Objects.equals(agencyId, that.agencyId) &&
               Objects.equals(routeShortName, that.routeShortName) &&
               Objects.equals(routeLongName, that.routeLongName) &&
               Objects.equals(routeDesc, that.routeDesc) &&
               Objects.equals(routeType, that.routeType) &&
               Objects.equals(routeUrl, that.routeUrl) &&
               Objects.equals(routeColor, that.routeColor) &&
               Objects.equals(routeTextColor, that.routeTextColor) &&
               Objects.equals(routeSortOrder, that.routeSortOrder) &&
               Objects.equals(continuousPickup, that.continuousPickup) &&
               Objects.equals(continuousDropOff, that.continuousDropOff) &&
               Objects.equals(networkId, that.networkId) &&
               Objects.equals(cemvSupport, that.cemvSupport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(routeId, agencyId, routeShortName, routeLongName, routeDesc, routeType, routeUrl, routeColor, routeTextColor, routeSortOrder, continuousPickup, continuousDropOff, networkId, cemvSupport);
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
     * Returns current value of the {@value #COLUMN_NAME_AGENCY_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AGENCY_ID} field.
     */
    public String getAgencyId() {
        return agencyId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AGENCY_ID} field with specified value.
     *
     * @param agencyId new value for the {@value #COLUMN_NAME_AGENCY_ID} field.
     */
    public void setAgencyId(final String agencyId) {
        this.agencyId = agencyId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_SHORT_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_SHORT_NAME} field.
     */
    public String getRouteShortName() {
        return routeShortName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_SHORT_NAME} field with specified value.
     *
     * @param routeShortName new value for the {@value #COLUMN_NAME_ROUTE_SHORT_NAME} field.
     */
    public void setRouteShortName(final String routeShortName) {
        this.routeShortName = routeShortName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_LONG_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_LONG_NAME} field.
     */
    public String getRouteLongName() {
        return routeLongName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_LONG_NAME} field with specified value.
     *
     * @param routeLongName new value for the {@value #COLUMN_NAME_ROUTE_LONG_NAME} field.
     */
    public void setRouteLongName(final String routeLongName) {
        this.routeLongName = routeLongName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_DESC} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_DESC} field.
     */
    public String getRouteDesc() {
        return routeDesc;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_DESC} field with specified value.
     *
     * @param routeDesc new value for the {@value #COLUMN_NAME_ROUTE_DESC} field.
     */
    public void setRouteDesc(final String routeDesc) {
        this.routeDesc = routeDesc;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_TYPE} field.
     */
    public Integer getRouteType() {
        return routeType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_TYPE} field with specified value.
     *
     * @param routeType new value for the {@value #COLUMN_NAME_ROUTE_TYPE} field.
     */
    public void setRouteType(final Integer routeType) {
        this.routeType = routeType;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_URL} field.
     */
    public String getRouteUrl() {
        return routeUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_URL} field with specified value.
     *
     * @param routeUrl new value for the {@value #COLUMN_NAME_ROUTE_URL} field.
     */
    public void setRouteUrl(final String routeUrl) {
        this.routeUrl = routeUrl;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_COLOR} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_COLOR} field.
     */
    public String getRouteColor() {
        return routeColor;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_COLOR} field with specified value.
     *
     * @param routeColor new value for the {@value #COLUMN_NAME_ROUTE_COLOR} field.
     */
    public void setRouteColor(final String routeColor) {
        this.routeColor = routeColor;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_TEXT_COLOR} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_TEXT_COLOR} field.
     */
    public String getRouteTextColor() {
        return routeTextColor;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_TEXT_COLOR} field with specified value.
     *
     * @param routeTextColor new value for the {@value #COLUMN_NAME_ROUTE_TEXT_COLOR} field.
     */
    public void setRouteTextColor(final String routeTextColor) {
        this.routeTextColor = routeTextColor;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ROUTE_SORT_ORDER} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ROUTE_SORT_ORDER} field.
     */
    public Integer getRouteSortOrder() {
        return routeSortOrder;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ROUTE_SORT_ORDER} field with specified value.
     *
     * @param routeSortOrder new value for the {@value #COLUMN_NAME_ROUTE_SORT_ORDER} field.
     */
    public void setRouteSortOrder(final Integer routeSortOrder) {
        this.routeSortOrder = routeSortOrder;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_CONTINUOUS_PICKUP} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CONTINUOUS_PICKUP} field.
     */
    public Integer getContinuousPickup() {
        return continuousPickup;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CONTINUOUS_PICKUP} field with specified value.
     *
     * @param continuousPickup new value for the {@value #COLUMN_NAME_CONTINUOUS_PICKUP} field.
     */
    public void setContinuousPickup(final Integer continuousPickup) {
        this.continuousPickup = continuousPickup;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_CONTINUOUS_DROP_OFF} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CONTINUOUS_DROP_OFF} field.
     */
    public Integer getContinuousDropOff() {
        return continuousDropOff;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CONTINUOUS_DROP_OFF} field with specified value.
     *
     * @param continuousDropOff new value for the {@value #COLUMN_NAME_CONTINUOUS_DROP_OFF} field.
     */
    public void setContinuousDropOff(final Integer continuousDropOff) {
        this.continuousDropOff = continuousDropOff;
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
     * Returns current value of the {@value #COLUMN_NAME_CEMV_SUPPORT} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CEMV_SUPPORT} field.
     */
    public Integer getCemvSupport() {
        return cemvSupport;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CEMV_SUPPORT} field with specified value.
     *
     * @param cemvSupport new value for the {@value #COLUMN_NAME_CEMV_SUPPORT} field.
     */
    public void setCemvSupport(final Integer cemvSupport) {
        this.cemvSupport = cemvSupport;
    }

    /**
     * {@code route_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_ID)
    @XmlElement(name = COLUMN_NAME_ROUTE_ID)
    private String routeId;

    /**
     * {@code agency_id}; Foreign ID referencing agency.agency_id; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_ID)
    @XmlElement(name = COLUMN_NAME_AGENCY_ID)
    private String agencyId;

    /**
     * {@code route_short_name}; Text; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_SHORT_NAME)
    @XmlElement(name = COLUMN_NAME_ROUTE_SHORT_NAME)
    private String routeShortName;

    /**
     * {@code route_long_name}; Text; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_LONG_NAME)
    @XmlElement(name = COLUMN_NAME_ROUTE_LONG_NAME)
    private String routeLongName;

    /**
     * {@code route_desc}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_DESC)
    @XmlElement(name = COLUMN_NAME_ROUTE_DESC)
    private String routeDesc;

    /**
     * {@code route_type}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_TYPE)
    @XmlElement(name = COLUMN_NAME_ROUTE_TYPE)
    private Integer routeType;

    /**
     * {@code route_url}; URL; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_URL)
    @XmlElement(name = COLUMN_NAME_ROUTE_URL)
    private String routeUrl;

    /**
     * {@code route_color}; Color; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_COLOR)
    @XmlElement(name = COLUMN_NAME_ROUTE_COLOR)
    private String routeColor;

    /**
     * {@code route_text_color}; Color; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_TEXT_COLOR)
    @XmlElement(name = COLUMN_NAME_ROUTE_TEXT_COLOR)
    private String routeTextColor;

    /**
     * {@code route_sort_order}; Non-negative integer; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_SORT_ORDER)
    @XmlElement(name = COLUMN_NAME_ROUTE_SORT_ORDER)
    private Integer routeSortOrder;

    /**
     * {@code continuous_pickup}; Enum; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_CONTINUOUS_PICKUP)
    @XmlElement(name = COLUMN_NAME_CONTINUOUS_PICKUP)
    private Integer continuousPickup;

    /**
     * {@code continuous_drop_off}; Enum; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_CONTINUOUS_DROP_OFF)
    @XmlElement(name = COLUMN_NAME_CONTINUOUS_DROP_OFF)
    private Integer continuousDropOff;

    /**
     * {@code network_id}; ID; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_NETWORK_ID)
    @XmlElement(name = COLUMN_NAME_NETWORK_ID)
    private String networkId;

    /**
     * {@code cemv_support}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_CEMV_SUPPORT)
    @XmlElement(name = COLUMN_NAME_CEMV_SUPPORT)
    private Integer cemvSupport;
}
