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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#stopstxt">stops.txt</a>
 */
@XmlRootElement(name = "stop")
@XmlAccessorType(XmlAccessType.FIELD)
public class Stop {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "stops.txt";

    /**
     * The column name of the {@code stop_id} field.
     */
    public static final String COLUMN_NAME_STOP_ID = "stop_id";

    /**
     * The column name of the {@code stop_code} field.
     */
    public static final String COLUMN_NAME_STOP_CODE = "stop_code";

    /**
     * The column name of the {@code stop_name} field.
     */
    public static final String COLUMN_NAME_STOP_NAME = "stop_name";

    /**
     * The column name of the {@code tts_stop_name} field.
     */
    public static final String COLUMN_NAME_TTS_STOP_NAME = "tts_stop_name";

    /**
     * The column name of the {@code stop_desc} field.
     */
    public static final String COLUMN_NAME_STOP_DESC = "stop_desc";

    /**
     * The column name of the {@code stop_lat} field.
     */
    public static final String COLUMN_NAME_STOP_LAT = "stop_lat";

    /**
     * The column name of the {@code stop_lon} field.
     */
    public static final String COLUMN_NAME_STOP_LON = "stop_lon";

    /**
     * The column name of the {@code zone_id} field.
     */
    public static final String COLUMN_NAME_ZONE_ID = "zone_id";

    /**
     * The column name of the {@code stop_url} field.
     */
    public static final String COLUMN_NAME_STOP_URL = "stop_url";

    /**
     * The column name of the {@code location_type} field.
     */
    public static final String COLUMN_NAME_LOCATION_TYPE = "location_type";

    /**
     * The column name of the {@code parent_station} field.
     */
    public static final String COLUMN_NAME_PARENT_STATION = "parent_station";

    /**
     * The column name of the {@code stop_timezone} field.
     */
    public static final String COLUMN_NAME_STOP_TIMEZONE = "stop_timezone";

    /**
     * The column name of the {@code wheelchair_boarding} field.
     */
    public static final String COLUMN_NAME_WHEELCHAIR_BOARDING = "wheelchair_boarding";

    /**
     * The column name of the {@code level_id} field.
     */
    public static final String COLUMN_NAME_LEVEL_ID = "level_id";

    /**
     * The column name of the {@code platform_code} field.
     */
    public static final String COLUMN_NAME_PLATFORM_CODE = "platform_code";

    /**
     * The column name of the {@code stop_access} field.
     */
    public static final String COLUMN_NAME_STOP_ACCESS = "stop_access";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_STOP_ID, COLUMN_NAME_STOP_CODE, COLUMN_NAME_STOP_NAME, COLUMN_NAME_TTS_STOP_NAME, COLUMN_NAME_STOP_DESC, COLUMN_NAME_STOP_LAT, COLUMN_NAME_STOP_LON, COLUMN_NAME_ZONE_ID, COLUMN_NAME_STOP_URL, COLUMN_NAME_LOCATION_TYPE, COLUMN_NAME_PARENT_STATION, COLUMN_NAME_STOP_TIMEZONE, COLUMN_NAME_WHEELCHAIR_BOARDING, COLUMN_NAME_LEVEL_ID, COLUMN_NAME_PLATFORM_CODE, COLUMN_NAME_STOP_ACCESS);

    /**
     * Creates a new instance.
     */
    public Stop() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "stopId=" + stopId +
               ",stopCode=" + stopCode +
               ",stopName=" + stopName +
               ",ttsStopName=" + ttsStopName +
               ",stopDesc=" + stopDesc +
               ",stopLat=" + stopLat +
               ",stopLon=" + stopLon +
               ",zoneId=" + zoneId +
               ",stopUrl=" + stopUrl +
               ",locationType=" + locationType +
               ",parentStation=" + parentStation +
               ",stopTimezone=" + stopTimezone +
               ",wheelchairBoarding=" + wheelchairBoarding +
               ",levelId=" + levelId +
               ",platformCode=" + platformCode +
               ",stopAccess=" + stopAccess +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Stop that)) {
            return false;
        }
        return Objects.equals(stopId, that.stopId) &&
               Objects.equals(stopCode, that.stopCode) &&
               Objects.equals(stopName, that.stopName) &&
               Objects.equals(ttsStopName, that.ttsStopName) &&
               Objects.equals(stopDesc, that.stopDesc) &&
               Objects.equals(stopLat, that.stopLat) &&
               Objects.equals(stopLon, that.stopLon) &&
               Objects.equals(zoneId, that.zoneId) &&
               Objects.equals(stopUrl, that.stopUrl) &&
               Objects.equals(locationType, that.locationType) &&
               Objects.equals(parentStation, that.parentStation) &&
               Objects.equals(stopTimezone, that.stopTimezone) &&
               Objects.equals(wheelchairBoarding, that.wheelchairBoarding) &&
               Objects.equals(levelId, that.levelId) &&
               Objects.equals(platformCode, that.platformCode) &&
               Objects.equals(stopAccess, that.stopAccess);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stopId, stopCode, stopName, ttsStopName, stopDesc, stopLat, stopLon, zoneId, stopUrl, locationType, parentStation, stopTimezone, wheelchairBoarding, levelId, platformCode, stopAccess);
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
     * Returns current value of the {@value #COLUMN_NAME_STOP_CODE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_CODE} field.
     */
    public String getStopCode() {
        return stopCode;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_CODE} field with specified value.
     *
     * @param stopCode new value for the {@value #COLUMN_NAME_STOP_CODE} field.
     */
    public void setStopCode(final String stopCode) {
        this.stopCode = stopCode;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_NAME} field.
     */
    public String getStopName() {
        return stopName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_NAME} field with specified value.
     *
     * @param stopName new value for the {@value #COLUMN_NAME_STOP_NAME} field.
     */
    public void setStopName(final String stopName) {
        this.stopName = stopName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TTS_STOP_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TTS_STOP_NAME} field.
     */
    public String getTtsStopName() {
        return ttsStopName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TTS_STOP_NAME} field with specified value.
     *
     * @param ttsStopName new value for the {@value #COLUMN_NAME_TTS_STOP_NAME} field.
     */
    public void setTtsStopName(final String ttsStopName) {
        this.ttsStopName = ttsStopName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_DESC} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_DESC} field.
     */
    public String getStopDesc() {
        return stopDesc;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_DESC} field with specified value.
     *
     * @param stopDesc new value for the {@value #COLUMN_NAME_STOP_DESC} field.
     */
    public void setStopDesc(final String stopDesc) {
        this.stopDesc = stopDesc;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_LAT} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_LAT} field.
     */
    public Double getStopLat() {
        return stopLat;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_LAT} field with specified value.
     *
     * @param stopLat new value for the {@value #COLUMN_NAME_STOP_LAT} field.
     */
    public void setStopLat(final Double stopLat) {
        this.stopLat = stopLat;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_LON} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_LON} field.
     */
    public Double getStopLon() {
        return stopLon;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_LON} field with specified value.
     *
     * @param stopLon new value for the {@value #COLUMN_NAME_STOP_LON} field.
     */
    public void setStopLon(final Double stopLon) {
        this.stopLon = stopLon;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ZONE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ZONE_ID} field.
     */
    public String getZoneId() {
        return zoneId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ZONE_ID} field with specified value.
     *
     * @param zoneId new value for the {@value #COLUMN_NAME_ZONE_ID} field.
     */
    public void setZoneId(final String zoneId) {
        this.zoneId = zoneId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_URL} field.
     */
    public String getStopUrl() {
        return stopUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_URL} field with specified value.
     *
     * @param stopUrl new value for the {@value #COLUMN_NAME_STOP_URL} field.
     */
    public void setStopUrl(final String stopUrl) {
        this.stopUrl = stopUrl;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LOCATION_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LOCATION_TYPE} field.
     */
    public Integer getLocationType() {
        return locationType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LOCATION_TYPE} field with specified value.
     *
     * @param locationType new value for the {@value #COLUMN_NAME_LOCATION_TYPE} field.
     */
    public void setLocationType(final Integer locationType) {
        this.locationType = locationType;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PARENT_STATION} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PARENT_STATION} field.
     */
    public String getParentStation() {
        return parentStation;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PARENT_STATION} field with specified value.
     *
     * @param parentStation new value for the {@value #COLUMN_NAME_PARENT_STATION} field.
     */
    public void setParentStation(final String parentStation) {
        this.parentStation = parentStation;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_TIMEZONE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_TIMEZONE} field.
     */
    public String getStopTimezone() {
        return stopTimezone;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_TIMEZONE} field with specified value.
     *
     * @param stopTimezone new value for the {@value #COLUMN_NAME_STOP_TIMEZONE} field.
     */
    public void setStopTimezone(final String stopTimezone) {
        this.stopTimezone = stopTimezone;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_WHEELCHAIR_BOARDING} field.
     *
     * @return current value of the {@value #COLUMN_NAME_WHEELCHAIR_BOARDING} field.
     */
    public Integer getWheelchairBoarding() {
        return wheelchairBoarding;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_WHEELCHAIR_BOARDING} field with specified value.
     *
     * @param wheelchairBoarding new value for the {@value #COLUMN_NAME_WHEELCHAIR_BOARDING} field.
     */
    public void setWheelchairBoarding(final Integer wheelchairBoarding) {
        this.wheelchairBoarding = wheelchairBoarding;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LEVEL_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LEVEL_ID} field.
     */
    public String getLevelId() {
        return levelId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LEVEL_ID} field with specified value.
     *
     * @param levelId new value for the {@value #COLUMN_NAME_LEVEL_ID} field.
     */
    public void setLevelId(final String levelId) {
        this.levelId = levelId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PLATFORM_CODE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PLATFORM_CODE} field.
     */
    public String getPlatformCode() {
        return platformCode;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PLATFORM_CODE} field with specified value.
     *
     * @param platformCode new value for the {@value #COLUMN_NAME_PLATFORM_CODE} field.
     */
    public void setPlatformCode(final String platformCode) {
        this.platformCode = platformCode;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_STOP_ACCESS} field.
     *
     * @return current value of the {@value #COLUMN_NAME_STOP_ACCESS} field.
     */
    public Integer getStopAccess() {
        return stopAccess;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_STOP_ACCESS} field with specified value.
     *
     * @param stopAccess new value for the {@value #COLUMN_NAME_STOP_ACCESS} field.
     */
    public void setStopAccess(final Integer stopAccess) {
        this.stopAccess = stopAccess;
    }

    /**
     * {@code stop_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_STOP_ID)
    @XmlElement(name = COLUMN_NAME_STOP_ID)
    private String stopId;

    /**
     * {@code stop_code}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_STOP_CODE)
    @XmlElement(name = COLUMN_NAME_STOP_CODE)
    private String stopCode;

    /**
     * {@code stop_name}; Text; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_STOP_NAME)
    @XmlElement(name = COLUMN_NAME_STOP_NAME)
    private String stopName;

    /**
     * {@code tts_stop_name}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TTS_STOP_NAME)
    @XmlElement(name = COLUMN_NAME_TTS_STOP_NAME)
    private String ttsStopName;

    /**
     * {@code stop_desc}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_STOP_DESC)
    @XmlElement(name = COLUMN_NAME_STOP_DESC)
    private String stopDesc;

    /**
     * {@code stop_lat}; Latitude; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_STOP_LAT)
    @XmlElement(name = COLUMN_NAME_STOP_LAT)
    private Double stopLat;

    /**
     * {@code stop_lon}; Longitude; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_STOP_LON)
    @XmlElement(name = COLUMN_NAME_STOP_LON)
    private Double stopLon;

    /**
     * {@code zone_id}; ID; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ZONE_ID)
    @XmlElement(name = COLUMN_NAME_ZONE_ID)
    private String zoneId;

    /**
     * {@code stop_url}; URL; Optional.
     */
    @JsonbProperty(COLUMN_NAME_STOP_URL)
    @XmlElement(name = COLUMN_NAME_STOP_URL)
    private String stopUrl;

    /**
     * {@code location_type}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_LOCATION_TYPE)
    @XmlElement(name = COLUMN_NAME_LOCATION_TYPE)
    private Integer locationType;

    /**
     * {@code parent_station}; Foreign ID referencing stops.stop_id; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_PARENT_STATION)
    @XmlElement(name = COLUMN_NAME_PARENT_STATION)
    private String parentStation;

    /**
     * {@code stop_timezone}; Timezone; Optional.
     */
    @JsonbProperty(COLUMN_NAME_STOP_TIMEZONE)
    @XmlElement(name = COLUMN_NAME_STOP_TIMEZONE)
    private String stopTimezone;

    /**
     * {@code wheelchair_boarding}; Enum; Optional.
     */
    @JsonbProperty(COLUMN_NAME_WHEELCHAIR_BOARDING)
    @XmlElement(name = COLUMN_NAME_WHEELCHAIR_BOARDING)
    private Integer wheelchairBoarding;

    /**
     * {@code level_id}; Foreign ID referencing levels.level_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_LEVEL_ID)
    @XmlElement(name = COLUMN_NAME_LEVEL_ID)
    private String levelId;

    /**
     * {@code platform_code}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_PLATFORM_CODE)
    @XmlElement(name = COLUMN_NAME_PLATFORM_CODE)
    private String platformCode;

    /**
     * {@code stop_access}; Enum; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_STOP_ACCESS)
    @XmlElement(name = COLUMN_NAME_STOP_ACCESS)
    private Integer stopAccess;
}
