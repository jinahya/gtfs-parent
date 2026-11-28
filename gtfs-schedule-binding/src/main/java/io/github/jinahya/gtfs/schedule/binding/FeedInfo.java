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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#feed_infotxt">feed_info.txt</a>
 */
@XmlRootElement(name = "feed_info")
@XmlAccessorType(XmlAccessType.FIELD)
public class FeedInfo {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "feed_info.txt";

    /**
     * The column name of the {@code feed_publisher_name} field.
     */
    public static final String COLUMN_NAME_FEED_PUBLISHER_NAME = "feed_publisher_name";

    /**
     * The column name of the {@code feed_publisher_url} field.
     */
    public static final String COLUMN_NAME_FEED_PUBLISHER_URL = "feed_publisher_url";

    /**
     * The column name of the {@code feed_lang} field.
     */
    public static final String COLUMN_NAME_FEED_LANG = "feed_lang";

    /**
     * The column name of the {@code default_lang} field.
     */
    public static final String COLUMN_NAME_DEFAULT_LANG = "default_lang";

    /**
     * The column name of the {@code feed_start_date} field.
     */
    public static final String COLUMN_NAME_FEED_START_DATE = "feed_start_date";

    /**
     * The column name of the {@code feed_end_date} field.
     */
    public static final String COLUMN_NAME_FEED_END_DATE = "feed_end_date";

    /**
     * The column name of the {@code feed_version} field.
     */
    public static final String COLUMN_NAME_FEED_VERSION = "feed_version";

    /**
     * The column name of the {@code feed_contact_email} field.
     */
    public static final String COLUMN_NAME_FEED_CONTACT_EMAIL = "feed_contact_email";

    /**
     * The column name of the {@code feed_contact_url} field.
     */
    public static final String COLUMN_NAME_FEED_CONTACT_URL = "feed_contact_url";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_FEED_PUBLISHER_NAME, COLUMN_NAME_FEED_PUBLISHER_URL, COLUMN_NAME_FEED_LANG, COLUMN_NAME_DEFAULT_LANG, COLUMN_NAME_FEED_START_DATE, COLUMN_NAME_FEED_END_DATE, COLUMN_NAME_FEED_VERSION, COLUMN_NAME_FEED_CONTACT_EMAIL, COLUMN_NAME_FEED_CONTACT_URL);

    /**
     * Creates a new instance.
     */
    public FeedInfo() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "feedPublisherName=" + feedPublisherName +
               ",feedPublisherUrl=" + feedPublisherUrl +
               ",feedLang=" + feedLang +
               ",defaultLang=" + defaultLang +
               ",feedStartDate=" + feedStartDate +
               ",feedEndDate=" + feedEndDate +
               ",feedVersion=" + feedVersion +
               ",feedContactEmail=" + feedContactEmail +
               ",feedContactUrl=" + feedContactUrl +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedInfo that)) {
            return false;
        }
        return Objects.equals(feedPublisherName, that.feedPublisherName) &&
               Objects.equals(feedPublisherUrl, that.feedPublisherUrl) &&
               Objects.equals(feedLang, that.feedLang) &&
               Objects.equals(defaultLang, that.defaultLang) &&
               Objects.equals(feedStartDate, that.feedStartDate) &&
               Objects.equals(feedEndDate, that.feedEndDate) &&
               Objects.equals(feedVersion, that.feedVersion) &&
               Objects.equals(feedContactEmail, that.feedContactEmail) &&
               Objects.equals(feedContactUrl, that.feedContactUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(feedPublisherName, feedPublisherUrl, feedLang, defaultLang, feedStartDate, feedEndDate, feedVersion, feedContactEmail, feedContactUrl);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FEED_PUBLISHER_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FEED_PUBLISHER_NAME} field.
     */
    public String getFeedPublisherName() {
        return feedPublisherName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FEED_PUBLISHER_NAME} field with specified value.
     *
     * @param feedPublisherName new value for the {@value #COLUMN_NAME_FEED_PUBLISHER_NAME} field.
     */
    public void setFeedPublisherName(final String feedPublisherName) {
        this.feedPublisherName = feedPublisherName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FEED_PUBLISHER_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FEED_PUBLISHER_URL} field.
     */
    public String getFeedPublisherUrl() {
        return feedPublisherUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FEED_PUBLISHER_URL} field with specified value.
     *
     * @param feedPublisherUrl new value for the {@value #COLUMN_NAME_FEED_PUBLISHER_URL} field.
     */
    public void setFeedPublisherUrl(final String feedPublisherUrl) {
        this.feedPublisherUrl = feedPublisherUrl;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FEED_LANG} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FEED_LANG} field.
     */
    public String getFeedLang() {
        return feedLang;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FEED_LANG} field with specified value.
     *
     * @param feedLang new value for the {@value #COLUMN_NAME_FEED_LANG} field.
     */
    public void setFeedLang(final String feedLang) {
        this.feedLang = feedLang;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_DEFAULT_LANG} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DEFAULT_LANG} field.
     */
    public String getDefaultLang() {
        return defaultLang;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DEFAULT_LANG} field with specified value.
     *
     * @param defaultLang new value for the {@value #COLUMN_NAME_DEFAULT_LANG} field.
     */
    public void setDefaultLang(final String defaultLang) {
        this.defaultLang = defaultLang;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FEED_START_DATE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FEED_START_DATE} field.
     */
    public String getFeedStartDate() {
        return feedStartDate;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FEED_START_DATE} field with specified value.
     *
     * @param feedStartDate new value for the {@value #COLUMN_NAME_FEED_START_DATE} field.
     */
    public void setFeedStartDate(final String feedStartDate) {
        this.feedStartDate = feedStartDate;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FEED_END_DATE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FEED_END_DATE} field.
     */
    public String getFeedEndDate() {
        return feedEndDate;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FEED_END_DATE} field with specified value.
     *
     * @param feedEndDate new value for the {@value #COLUMN_NAME_FEED_END_DATE} field.
     */
    public void setFeedEndDate(final String feedEndDate) {
        this.feedEndDate = feedEndDate;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FEED_VERSION} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FEED_VERSION} field.
     */
    public String getFeedVersion() {
        return feedVersion;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FEED_VERSION} field with specified value.
     *
     * @param feedVersion new value for the {@value #COLUMN_NAME_FEED_VERSION} field.
     */
    public void setFeedVersion(final String feedVersion) {
        this.feedVersion = feedVersion;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FEED_CONTACT_EMAIL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FEED_CONTACT_EMAIL} field.
     */
    public String getFeedContactEmail() {
        return feedContactEmail;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FEED_CONTACT_EMAIL} field with specified value.
     *
     * @param feedContactEmail new value for the {@value #COLUMN_NAME_FEED_CONTACT_EMAIL} field.
     */
    public void setFeedContactEmail(final String feedContactEmail) {
        this.feedContactEmail = feedContactEmail;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FEED_CONTACT_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FEED_CONTACT_URL} field.
     */
    public String getFeedContactUrl() {
        return feedContactUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FEED_CONTACT_URL} field with specified value.
     *
     * @param feedContactUrl new value for the {@value #COLUMN_NAME_FEED_CONTACT_URL} field.
     */
    public void setFeedContactUrl(final String feedContactUrl) {
        this.feedContactUrl = feedContactUrl;
    }

    /**
     * {@code feed_publisher_name}; Text; Required.
     */
    @JsonbProperty(COLUMN_NAME_FEED_PUBLISHER_NAME)
    @XmlElement(name = COLUMN_NAME_FEED_PUBLISHER_NAME)
    private String feedPublisherName;

    /**
     * {@code feed_publisher_url}; URL; Required.
     */
    @JsonbProperty(COLUMN_NAME_FEED_PUBLISHER_URL)
    @XmlElement(name = COLUMN_NAME_FEED_PUBLISHER_URL)
    private String feedPublisherUrl;

    /**
     * {@code feed_lang}; Language code; Required.
     */
    @JsonbProperty(COLUMN_NAME_FEED_LANG)
    @XmlElement(name = COLUMN_NAME_FEED_LANG)
    private String feedLang;

    /**
     * {@code default_lang}; Language code; Optional.
     */
    @JsonbProperty(COLUMN_NAME_DEFAULT_LANG)
    @XmlElement(name = COLUMN_NAME_DEFAULT_LANG)
    private String defaultLang;

    /**
     * {@code feed_start_date}; Date; Recommended.
     */
    @JsonbProperty(COLUMN_NAME_FEED_START_DATE)
    @XmlElement(name = COLUMN_NAME_FEED_START_DATE)
    private String feedStartDate;

    /**
     * {@code feed_end_date}; Date; Recommended.
     */
    @JsonbProperty(COLUMN_NAME_FEED_END_DATE)
    @XmlElement(name = COLUMN_NAME_FEED_END_DATE)
    private String feedEndDate;

    /**
     * {@code feed_version}; Text; Recommended.
     */
    @JsonbProperty(COLUMN_NAME_FEED_VERSION)
    @XmlElement(name = COLUMN_NAME_FEED_VERSION)
    private String feedVersion;

    /**
     * {@code feed_contact_email}; Email; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FEED_CONTACT_EMAIL)
    @XmlElement(name = COLUMN_NAME_FEED_CONTACT_EMAIL)
    private String feedContactEmail;

    /**
     * {@code feed_contact_url}; URL; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FEED_CONTACT_URL)
    @XmlElement(name = COLUMN_NAME_FEED_CONTACT_URL)
    private String feedContactUrl;
}
