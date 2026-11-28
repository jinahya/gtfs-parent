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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#attributionstxt">attributions.txt</a>
 */
@XmlRootElement(name = "attribution")
@XmlAccessorType(XmlAccessType.FIELD)
public class Attribution {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "attributions.txt";

    /**
     * The column name of the {@code attribution_id} field.
     */
    public static final String COLUMN_NAME_ATTRIBUTION_ID = "attribution_id";

    /**
     * The column name of the {@code agency_id} field.
     */
    public static final String COLUMN_NAME_AGENCY_ID = "agency_id";

    /**
     * The column name of the {@code route_id} field.
     */
    public static final String COLUMN_NAME_ROUTE_ID = "route_id";

    /**
     * The column name of the {@code trip_id} field.
     */
    public static final String COLUMN_NAME_TRIP_ID = "trip_id";

    /**
     * The column name of the {@code organization_name} field.
     */
    public static final String COLUMN_NAME_ORGANIZATION_NAME = "organization_name";

    /**
     * The column name of the {@code is_producer} field.
     */
    public static final String COLUMN_NAME_IS_PRODUCER = "is_producer";

    /**
     * The column name of the {@code is_operator} field.
     */
    public static final String COLUMN_NAME_IS_OPERATOR = "is_operator";

    /**
     * The column name of the {@code is_authority} field.
     */
    public static final String COLUMN_NAME_IS_AUTHORITY = "is_authority";

    /**
     * The column name of the {@code attribution_url} field.
     */
    public static final String COLUMN_NAME_ATTRIBUTION_URL = "attribution_url";

    /**
     * The column name of the {@code attribution_email} field.
     */
    public static final String COLUMN_NAME_ATTRIBUTION_EMAIL = "attribution_email";

    /**
     * The column name of the {@code attribution_phone} field.
     */
    public static final String COLUMN_NAME_ATTRIBUTION_PHONE = "attribution_phone";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_ATTRIBUTION_ID, COLUMN_NAME_AGENCY_ID, COLUMN_NAME_ROUTE_ID, COLUMN_NAME_TRIP_ID, COLUMN_NAME_ORGANIZATION_NAME, COLUMN_NAME_IS_PRODUCER, COLUMN_NAME_IS_OPERATOR, COLUMN_NAME_IS_AUTHORITY, COLUMN_NAME_ATTRIBUTION_URL, COLUMN_NAME_ATTRIBUTION_EMAIL, COLUMN_NAME_ATTRIBUTION_PHONE);

    /**
     * Creates a new instance.
     */
    public Attribution() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "attributionId=" + attributionId +
               ",agencyId=" + agencyId +
               ",routeId=" + routeId +
               ",tripId=" + tripId +
               ",organizationName=" + organizationName +
               ",isProducer=" + isProducer +
               ",isOperator=" + isOperator +
               ",isAuthority=" + isAuthority +
               ",attributionUrl=" + attributionUrl +
               ",attributionEmail=" + attributionEmail +
               ",attributionPhone=" + attributionPhone +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Attribution that)) {
            return false;
        }
        return Objects.equals(attributionId, that.attributionId) &&
               Objects.equals(agencyId, that.agencyId) &&
               Objects.equals(routeId, that.routeId) &&
               Objects.equals(tripId, that.tripId) &&
               Objects.equals(organizationName, that.organizationName) &&
               Objects.equals(isProducer, that.isProducer) &&
               Objects.equals(isOperator, that.isOperator) &&
               Objects.equals(isAuthority, that.isAuthority) &&
               Objects.equals(attributionUrl, that.attributionUrl) &&
               Objects.equals(attributionEmail, that.attributionEmail) &&
               Objects.equals(attributionPhone, that.attributionPhone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attributionId, agencyId, routeId, tripId, organizationName, isProducer, isOperator, isAuthority, attributionUrl, attributionEmail, attributionPhone);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ATTRIBUTION_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ATTRIBUTION_ID} field.
     */
    public String getAttributionId() {
        return attributionId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ATTRIBUTION_ID} field with specified value.
     *
     * @param attributionId new value for the {@value #COLUMN_NAME_ATTRIBUTION_ID} field.
     */
    public void setAttributionId(final String attributionId) {
        this.attributionId = attributionId;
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
     * Returns current value of the {@value #COLUMN_NAME_TRIP_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRIP_ID} field.
     */
    public String getTripId() {
        return tripId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRIP_ID} field with specified value.
     *
     * @param tripId new value for the {@value #COLUMN_NAME_TRIP_ID} field.
     */
    public void setTripId(final String tripId) {
        this.tripId = tripId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ORGANIZATION_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ORGANIZATION_NAME} field.
     */
    public String getOrganizationName() {
        return organizationName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ORGANIZATION_NAME} field with specified value.
     *
     * @param organizationName new value for the {@value #COLUMN_NAME_ORGANIZATION_NAME} field.
     */
    public void setOrganizationName(final String organizationName) {
        this.organizationName = organizationName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_IS_PRODUCER} field.
     *
     * @return current value of the {@value #COLUMN_NAME_IS_PRODUCER} field.
     */
    public Integer getIsProducer() {
        return isProducer;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_IS_PRODUCER} field with specified value.
     *
     * @param isProducer new value for the {@value #COLUMN_NAME_IS_PRODUCER} field.
     */
    public void setIsProducer(final Integer isProducer) {
        this.isProducer = isProducer;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_IS_OPERATOR} field.
     *
     * @return current value of the {@value #COLUMN_NAME_IS_OPERATOR} field.
     */
    public Integer getIsOperator() {
        return isOperator;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_IS_OPERATOR} field with specified value.
     *
     * @param isOperator new value for the {@value #COLUMN_NAME_IS_OPERATOR} field.
     */
    public void setIsOperator(final Integer isOperator) {
        this.isOperator = isOperator;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_IS_AUTHORITY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_IS_AUTHORITY} field.
     */
    public Integer getIsAuthority() {
        return isAuthority;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_IS_AUTHORITY} field with specified value.
     *
     * @param isAuthority new value for the {@value #COLUMN_NAME_IS_AUTHORITY} field.
     */
    public void setIsAuthority(final Integer isAuthority) {
        this.isAuthority = isAuthority;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ATTRIBUTION_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ATTRIBUTION_URL} field.
     */
    public String getAttributionUrl() {
        return attributionUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ATTRIBUTION_URL} field with specified value.
     *
     * @param attributionUrl new value for the {@value #COLUMN_NAME_ATTRIBUTION_URL} field.
     */
    public void setAttributionUrl(final String attributionUrl) {
        this.attributionUrl = attributionUrl;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ATTRIBUTION_EMAIL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ATTRIBUTION_EMAIL} field.
     */
    public String getAttributionEmail() {
        return attributionEmail;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ATTRIBUTION_EMAIL} field with specified value.
     *
     * @param attributionEmail new value for the {@value #COLUMN_NAME_ATTRIBUTION_EMAIL} field.
     */
    public void setAttributionEmail(final String attributionEmail) {
        this.attributionEmail = attributionEmail;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ATTRIBUTION_PHONE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ATTRIBUTION_PHONE} field.
     */
    public String getAttributionPhone() {
        return attributionPhone;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ATTRIBUTION_PHONE} field with specified value.
     *
     * @param attributionPhone new value for the {@value #COLUMN_NAME_ATTRIBUTION_PHONE} field.
     */
    public void setAttributionPhone(final String attributionPhone) {
        this.attributionPhone = attributionPhone;
    }

    /**
     * {@code attribution_id}; Unique ID; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ATTRIBUTION_ID)
    @XmlElement(name = COLUMN_NAME_ATTRIBUTION_ID)
    private String attributionId;

    /**
     * {@code agency_id}; Foreign ID referencing agency.agency_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_ID)
    @XmlElement(name = COLUMN_NAME_AGENCY_ID)
    private String agencyId;

    /**
     * {@code route_id}; Foreign ID referencing routes.route_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ROUTE_ID)
    @XmlElement(name = COLUMN_NAME_ROUTE_ID)
    private String routeId;

    /**
     * {@code trip_id}; Foreign ID referencing trips.trip_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TRIP_ID)
    @XmlElement(name = COLUMN_NAME_TRIP_ID)
    private String tripId;

    /**
     * {@code organization_name}; Text; Required.
     */
    @JsonbProperty(COLUMN_NAME_ORGANIZATION_NAME)
    @XmlElement(name = COLUMN_NAME_ORGANIZATION_NAME)
    private String organizationName;

    /**
     * {@code is_producer}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_IS_PRODUCER)
    @XmlElement(name = COLUMN_NAME_IS_PRODUCER)
    private Integer isProducer;

    /**
     * {@code is_operator}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_IS_OPERATOR)
    @XmlElement(name = COLUMN_NAME_IS_OPERATOR)
    private Integer isOperator;

    /**
     * {@code is_authority}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_IS_AUTHORITY)
    @XmlElement(name = COLUMN_NAME_IS_AUTHORITY)
    private Integer isAuthority;

    /**
     * {@code attribution_url}; URL; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ATTRIBUTION_URL)
    @XmlElement(name = COLUMN_NAME_ATTRIBUTION_URL)
    private String attributionUrl;

    /**
     * {@code attribution_email}; Email; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ATTRIBUTION_EMAIL)
    @XmlElement(name = COLUMN_NAME_ATTRIBUTION_EMAIL)
    private String attributionEmail;

    /**
     * {@code attribution_phone}; Phone number; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ATTRIBUTION_PHONE)
    @XmlElement(name = COLUMN_NAME_ATTRIBUTION_PHONE)
    private String attributionPhone;
}
