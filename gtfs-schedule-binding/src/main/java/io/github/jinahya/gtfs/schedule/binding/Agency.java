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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#agencytxt">agency.txt</a>
 */
@XmlRootElement(name = "agency")
@XmlAccessorType(XmlAccessType.FIELD)
public class Agency {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "agency.txt";

    /**
     * The column name of the {@code agency_id} field.
     */
    public static final String COLUMN_NAME_AGENCY_ID = "agency_id";

    /**
     * The column name of the {@code agency_name} field.
     */
    public static final String COLUMN_NAME_AGENCY_NAME = "agency_name";

    /**
     * The column name of the {@code agency_url} field.
     */
    public static final String COLUMN_NAME_AGENCY_URL = "agency_url";

    /**
     * The column name of the {@code agency_timezone} field.
     */
    public static final String COLUMN_NAME_AGENCY_TIMEZONE = "agency_timezone";

    /**
     * The column name of the {@code agency_lang} field.
     */
    public static final String COLUMN_NAME_AGENCY_LANG = "agency_lang";

    /**
     * The column name of the {@code agency_phone} field.
     */
    public static final String COLUMN_NAME_AGENCY_PHONE = "agency_phone";

    /**
     * The column name of the {@code agency_fare_url} field.
     */
    public static final String COLUMN_NAME_AGENCY_FARE_URL = "agency_fare_url";

    /**
     * The column name of the {@code agency_email} field.
     */
    public static final String COLUMN_NAME_AGENCY_EMAIL = "agency_email";

    /**
     * The column name of the {@code cemv_support} field.
     */
    public static final String COLUMN_NAME_CEMV_SUPPORT = "cemv_support";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_AGENCY_ID, COLUMN_NAME_AGENCY_NAME, COLUMN_NAME_AGENCY_URL, COLUMN_NAME_AGENCY_TIMEZONE, COLUMN_NAME_AGENCY_LANG, COLUMN_NAME_AGENCY_PHONE, COLUMN_NAME_AGENCY_FARE_URL, COLUMN_NAME_AGENCY_EMAIL, COLUMN_NAME_CEMV_SUPPORT);

    /**
     * Creates a new instance.
     */
    public Agency() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "agencyId=" + agencyId +
               ",agencyName=" + agencyName +
               ",agencyUrl=" + agencyUrl +
               ",agencyTimezone=" + agencyTimezone +
               ",agencyLang=" + agencyLang +
               ",agencyPhone=" + agencyPhone +
               ",agencyFareUrl=" + agencyFareUrl +
               ",agencyEmail=" + agencyEmail +
               ",cemvSupport=" + cemvSupport +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Agency that)) {
            return false;
        }
        return Objects.equals(agencyId, that.agencyId) &&
               Objects.equals(agencyName, that.agencyName) &&
               Objects.equals(agencyUrl, that.agencyUrl) &&
               Objects.equals(agencyTimezone, that.agencyTimezone) &&
               Objects.equals(agencyLang, that.agencyLang) &&
               Objects.equals(agencyPhone, that.agencyPhone) &&
               Objects.equals(agencyFareUrl, that.agencyFareUrl) &&
               Objects.equals(agencyEmail, that.agencyEmail) &&
               Objects.equals(cemvSupport, that.cemvSupport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agencyId, agencyName, agencyUrl, agencyTimezone, agencyLang, agencyPhone, agencyFareUrl, agencyEmail, cemvSupport);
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
     * Returns current value of the {@value #COLUMN_NAME_AGENCY_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AGENCY_NAME} field.
     */
    public String getAgencyName() {
        return agencyName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AGENCY_NAME} field with specified value.
     *
     * @param agencyName new value for the {@value #COLUMN_NAME_AGENCY_NAME} field.
     */
    public void setAgencyName(final String agencyName) {
        this.agencyName = agencyName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_AGENCY_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AGENCY_URL} field.
     */
    public String getAgencyUrl() {
        return agencyUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AGENCY_URL} field with specified value.
     *
     * @param agencyUrl new value for the {@value #COLUMN_NAME_AGENCY_URL} field.
     */
    public void setAgencyUrl(final String agencyUrl) {
        this.agencyUrl = agencyUrl;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_AGENCY_TIMEZONE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AGENCY_TIMEZONE} field.
     */
    public String getAgencyTimezone() {
        return agencyTimezone;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AGENCY_TIMEZONE} field with specified value.
     *
     * @param agencyTimezone new value for the {@value #COLUMN_NAME_AGENCY_TIMEZONE} field.
     */
    public void setAgencyTimezone(final String agencyTimezone) {
        this.agencyTimezone = agencyTimezone;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_AGENCY_LANG} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AGENCY_LANG} field.
     */
    public String getAgencyLang() {
        return agencyLang;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AGENCY_LANG} field with specified value.
     *
     * @param agencyLang new value for the {@value #COLUMN_NAME_AGENCY_LANG} field.
     */
    public void setAgencyLang(final String agencyLang) {
        this.agencyLang = agencyLang;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_AGENCY_PHONE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AGENCY_PHONE} field.
     */
    public String getAgencyPhone() {
        return agencyPhone;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AGENCY_PHONE} field with specified value.
     *
     * @param agencyPhone new value for the {@value #COLUMN_NAME_AGENCY_PHONE} field.
     */
    public void setAgencyPhone(final String agencyPhone) {
        this.agencyPhone = agencyPhone;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_AGENCY_FARE_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AGENCY_FARE_URL} field.
     */
    public String getAgencyFareUrl() {
        return agencyFareUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AGENCY_FARE_URL} field with specified value.
     *
     * @param agencyFareUrl new value for the {@value #COLUMN_NAME_AGENCY_FARE_URL} field.
     */
    public void setAgencyFareUrl(final String agencyFareUrl) {
        this.agencyFareUrl = agencyFareUrl;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_AGENCY_EMAIL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AGENCY_EMAIL} field.
     */
    public String getAgencyEmail() {
        return agencyEmail;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AGENCY_EMAIL} field with specified value.
     *
     * @param agencyEmail new value for the {@value #COLUMN_NAME_AGENCY_EMAIL} field.
     */
    public void setAgencyEmail(final String agencyEmail) {
        this.agencyEmail = agencyEmail;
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
     * {@code agency_id}; Unique ID; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_ID)
    @XmlElement(name = COLUMN_NAME_AGENCY_ID)
    private String agencyId;

    /**
     * {@code agency_name}; Text; Required.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_NAME)
    @XmlElement(name = COLUMN_NAME_AGENCY_NAME)
    private String agencyName;

    /**
     * {@code agency_url}; URL; Required.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_URL)
    @XmlElement(name = COLUMN_NAME_AGENCY_URL)
    private String agencyUrl;

    /**
     * {@code agency_timezone}; Timezone; Required.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_TIMEZONE)
    @XmlElement(name = COLUMN_NAME_AGENCY_TIMEZONE)
    private String agencyTimezone;

    /**
     * {@code agency_lang}; Language code; Optional.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_LANG)
    @XmlElement(name = COLUMN_NAME_AGENCY_LANG)
    private String agencyLang;

    /**
     * {@code agency_phone}; Phone number; Optional.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_PHONE)
    @XmlElement(name = COLUMN_NAME_AGENCY_PHONE)
    private String agencyPhone;

    /**
     * {@code agency_fare_url}; URL; Optional.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_FARE_URL)
    @XmlElement(name = COLUMN_NAME_AGENCY_FARE_URL)
    private String agencyFareUrl;

    /**
     * {@code agency_email}; Email; Optional.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_EMAIL)
    @XmlElement(name = COLUMN_NAME_AGENCY_EMAIL)
    private String agencyEmail;

    /**
     * {@code cemv_support}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_CEMV_SUPPORT)
    @XmlElement(name = COLUMN_NAME_CEMV_SUPPORT)
    private Integer cemvSupport;
}
