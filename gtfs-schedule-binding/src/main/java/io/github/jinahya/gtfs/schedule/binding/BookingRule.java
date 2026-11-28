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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#booking_rulestxt">booking_rules.txt</a>
 */
@XmlRootElement(name = "booking_rule")
@XmlAccessorType(XmlAccessType.FIELD)
public class BookingRule {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "booking_rules.txt";

    /**
     * The column name of the {@code booking_rule_id} field.
     */
    public static final String COLUMN_NAME_BOOKING_RULE_ID = "booking_rule_id";

    /**
     * The column name of the {@code booking_type} field.
     */
    public static final String COLUMN_NAME_BOOKING_TYPE = "booking_type";

    /**
     * The column name of the {@code prior_notice_duration_min} field.
     */
    public static final String COLUMN_NAME_PRIOR_NOTICE_DURATION_MIN = "prior_notice_duration_min";

    /**
     * The column name of the {@code prior_notice_duration_max} field.
     */
    public static final String COLUMN_NAME_PRIOR_NOTICE_DURATION_MAX = "prior_notice_duration_max";

    /**
     * The column name of the {@code prior_notice_last_day} field.
     */
    public static final String COLUMN_NAME_PRIOR_NOTICE_LAST_DAY = "prior_notice_last_day";

    /**
     * The column name of the {@code prior_notice_last_time} field.
     */
    public static final String COLUMN_NAME_PRIOR_NOTICE_LAST_TIME = "prior_notice_last_time";

    /**
     * The column name of the {@code prior_notice_start_day} field.
     */
    public static final String COLUMN_NAME_PRIOR_NOTICE_START_DAY = "prior_notice_start_day";

    /**
     * The column name of the {@code prior_notice_start_time} field.
     */
    public static final String COLUMN_NAME_PRIOR_NOTICE_START_TIME = "prior_notice_start_time";

    /**
     * The column name of the {@code prior_notice_service_id} field.
     */
    public static final String COLUMN_NAME_PRIOR_NOTICE_SERVICE_ID = "prior_notice_service_id";

    /**
     * The column name of the {@code message} field.
     */
    public static final String COLUMN_NAME_MESSAGE = "message";

    /**
     * The column name of the {@code pickup_message} field.
     */
    public static final String COLUMN_NAME_PICKUP_MESSAGE = "pickup_message";

    /**
     * The column name of the {@code drop_off_message} field.
     */
    public static final String COLUMN_NAME_DROP_OFF_MESSAGE = "drop_off_message";

    /**
     * The column name of the {@code phone_number} field.
     */
    public static final String COLUMN_NAME_PHONE_NUMBER = "phone_number";

    /**
     * The column name of the {@code info_url} field.
     */
    public static final String COLUMN_NAME_INFO_URL = "info_url";

    /**
     * The column name of the {@code booking_url} field.
     */
    public static final String COLUMN_NAME_BOOKING_URL = "booking_url";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_BOOKING_RULE_ID, COLUMN_NAME_BOOKING_TYPE, COLUMN_NAME_PRIOR_NOTICE_DURATION_MIN, COLUMN_NAME_PRIOR_NOTICE_DURATION_MAX, COLUMN_NAME_PRIOR_NOTICE_LAST_DAY, COLUMN_NAME_PRIOR_NOTICE_LAST_TIME, COLUMN_NAME_PRIOR_NOTICE_START_DAY, COLUMN_NAME_PRIOR_NOTICE_START_TIME, COLUMN_NAME_PRIOR_NOTICE_SERVICE_ID, COLUMN_NAME_MESSAGE, COLUMN_NAME_PICKUP_MESSAGE, COLUMN_NAME_DROP_OFF_MESSAGE, COLUMN_NAME_PHONE_NUMBER, COLUMN_NAME_INFO_URL, COLUMN_NAME_BOOKING_URL);

    /**
     * Creates a new instance.
     */
    public BookingRule() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "bookingRuleId=" + bookingRuleId +
               ",bookingType=" + bookingType +
               ",priorNoticeDurationMin=" + priorNoticeDurationMin +
               ",priorNoticeDurationMax=" + priorNoticeDurationMax +
               ",priorNoticeLastDay=" + priorNoticeLastDay +
               ",priorNoticeLastTime=" + priorNoticeLastTime +
               ",priorNoticeStartDay=" + priorNoticeStartDay +
               ",priorNoticeStartTime=" + priorNoticeStartTime +
               ",priorNoticeServiceId=" + priorNoticeServiceId +
               ",message=" + message +
               ",pickupMessage=" + pickupMessage +
               ",dropOffMessage=" + dropOffMessage +
               ",phoneNumber=" + phoneNumber +
               ",infoUrl=" + infoUrl +
               ",bookingUrl=" + bookingUrl +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookingRule that)) {
            return false;
        }
        return Objects.equals(bookingRuleId, that.bookingRuleId) &&
               Objects.equals(bookingType, that.bookingType) &&
               Objects.equals(priorNoticeDurationMin, that.priorNoticeDurationMin) &&
               Objects.equals(priorNoticeDurationMax, that.priorNoticeDurationMax) &&
               Objects.equals(priorNoticeLastDay, that.priorNoticeLastDay) &&
               Objects.equals(priorNoticeLastTime, that.priorNoticeLastTime) &&
               Objects.equals(priorNoticeStartDay, that.priorNoticeStartDay) &&
               Objects.equals(priorNoticeStartTime, that.priorNoticeStartTime) &&
               Objects.equals(priorNoticeServiceId, that.priorNoticeServiceId) &&
               Objects.equals(message, that.message) &&
               Objects.equals(pickupMessage, that.pickupMessage) &&
               Objects.equals(dropOffMessage, that.dropOffMessage) &&
               Objects.equals(phoneNumber, that.phoneNumber) &&
               Objects.equals(infoUrl, that.infoUrl) &&
               Objects.equals(bookingUrl, that.bookingUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingRuleId, bookingType, priorNoticeDurationMin, priorNoticeDurationMax, priorNoticeLastDay, priorNoticeLastTime, priorNoticeStartDay, priorNoticeStartTime, priorNoticeServiceId, message, pickupMessage, dropOffMessage, phoneNumber, infoUrl, bookingUrl);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_BOOKING_RULE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_BOOKING_RULE_ID} field.
     */
    public String getBookingRuleId() {
        return bookingRuleId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_BOOKING_RULE_ID} field with specified value.
     *
     * @param bookingRuleId new value for the {@value #COLUMN_NAME_BOOKING_RULE_ID} field.
     */
    public void setBookingRuleId(final String bookingRuleId) {
        this.bookingRuleId = bookingRuleId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_BOOKING_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_BOOKING_TYPE} field.
     */
    public Integer getBookingType() {
        return bookingType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_BOOKING_TYPE} field with specified value.
     *
     * @param bookingType new value for the {@value #COLUMN_NAME_BOOKING_TYPE} field.
     */
    public void setBookingType(final Integer bookingType) {
        this.bookingType = bookingType;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_DURATION_MIN} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_DURATION_MIN} field.
     */
    public Integer getPriorNoticeDurationMin() {
        return priorNoticeDurationMin;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_DURATION_MIN} field with specified value.
     *
     * @param priorNoticeDurationMin new value for the {@value #COLUMN_NAME_PRIOR_NOTICE_DURATION_MIN} field.
     */
    public void setPriorNoticeDurationMin(final Integer priorNoticeDurationMin) {
        this.priorNoticeDurationMin = priorNoticeDurationMin;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_DURATION_MAX} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_DURATION_MAX} field.
     */
    public Integer getPriorNoticeDurationMax() {
        return priorNoticeDurationMax;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_DURATION_MAX} field with specified value.
     *
     * @param priorNoticeDurationMax new value for the {@value #COLUMN_NAME_PRIOR_NOTICE_DURATION_MAX} field.
     */
    public void setPriorNoticeDurationMax(final Integer priorNoticeDurationMax) {
        this.priorNoticeDurationMax = priorNoticeDurationMax;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_LAST_DAY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_LAST_DAY} field.
     */
    public Integer getPriorNoticeLastDay() {
        return priorNoticeLastDay;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_LAST_DAY} field with specified value.
     *
     * @param priorNoticeLastDay new value for the {@value #COLUMN_NAME_PRIOR_NOTICE_LAST_DAY} field.
     */
    public void setPriorNoticeLastDay(final Integer priorNoticeLastDay) {
        this.priorNoticeLastDay = priorNoticeLastDay;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_LAST_TIME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_LAST_TIME} field.
     */
    public String getPriorNoticeLastTime() {
        return priorNoticeLastTime;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_LAST_TIME} field with specified value.
     *
     * @param priorNoticeLastTime new value for the {@value #COLUMN_NAME_PRIOR_NOTICE_LAST_TIME} field.
     */
    public void setPriorNoticeLastTime(final String priorNoticeLastTime) {
        this.priorNoticeLastTime = priorNoticeLastTime;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_START_DAY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_START_DAY} field.
     */
    public Integer getPriorNoticeStartDay() {
        return priorNoticeStartDay;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_START_DAY} field with specified value.
     *
     * @param priorNoticeStartDay new value for the {@value #COLUMN_NAME_PRIOR_NOTICE_START_DAY} field.
     */
    public void setPriorNoticeStartDay(final Integer priorNoticeStartDay) {
        this.priorNoticeStartDay = priorNoticeStartDay;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_START_TIME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_START_TIME} field.
     */
    public String getPriorNoticeStartTime() {
        return priorNoticeStartTime;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_START_TIME} field with specified value.
     *
     * @param priorNoticeStartTime new value for the {@value #COLUMN_NAME_PRIOR_NOTICE_START_TIME} field.
     */
    public void setPriorNoticeStartTime(final String priorNoticeStartTime) {
        this.priorNoticeStartTime = priorNoticeStartTime;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_SERVICE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_SERVICE_ID} field.
     */
    public String getPriorNoticeServiceId() {
        return priorNoticeServiceId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PRIOR_NOTICE_SERVICE_ID} field with specified value.
     *
     * @param priorNoticeServiceId new value for the {@value #COLUMN_NAME_PRIOR_NOTICE_SERVICE_ID} field.
     */
    public void setPriorNoticeServiceId(final String priorNoticeServiceId) {
        this.priorNoticeServiceId = priorNoticeServiceId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_MESSAGE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_MESSAGE} field.
     */
    public String getMessage() {
        return message;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_MESSAGE} field with specified value.
     *
     * @param message new value for the {@value #COLUMN_NAME_MESSAGE} field.
     */
    public void setMessage(final String message) {
        this.message = message;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PICKUP_MESSAGE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PICKUP_MESSAGE} field.
     */
    public String getPickupMessage() {
        return pickupMessage;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PICKUP_MESSAGE} field with specified value.
     *
     * @param pickupMessage new value for the {@value #COLUMN_NAME_PICKUP_MESSAGE} field.
     */
    public void setPickupMessage(final String pickupMessage) {
        this.pickupMessage = pickupMessage;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_DROP_OFF_MESSAGE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_DROP_OFF_MESSAGE} field.
     */
    public String getDropOffMessage() {
        return dropOffMessage;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_DROP_OFF_MESSAGE} field with specified value.
     *
     * @param dropOffMessage new value for the {@value #COLUMN_NAME_DROP_OFF_MESSAGE} field.
     */
    public void setDropOffMessage(final String dropOffMessage) {
        this.dropOffMessage = dropOffMessage;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PHONE_NUMBER} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PHONE_NUMBER} field.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PHONE_NUMBER} field with specified value.
     *
     * @param phoneNumber new value for the {@value #COLUMN_NAME_PHONE_NUMBER} field.
     */
    public void setPhoneNumber(final String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_INFO_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_INFO_URL} field.
     */
    public String getInfoUrl() {
        return infoUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_INFO_URL} field with specified value.
     *
     * @param infoUrl new value for the {@value #COLUMN_NAME_INFO_URL} field.
     */
    public void setInfoUrl(final String infoUrl) {
        this.infoUrl = infoUrl;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_BOOKING_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_BOOKING_URL} field.
     */
    public String getBookingUrl() {
        return bookingUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_BOOKING_URL} field with specified value.
     *
     * @param bookingUrl new value for the {@value #COLUMN_NAME_BOOKING_URL} field.
     */
    public void setBookingUrl(final String bookingUrl) {
        this.bookingUrl = bookingUrl;
    }

    /**
     * {@code booking_rule_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_BOOKING_RULE_ID)
    @XmlElement(name = COLUMN_NAME_BOOKING_RULE_ID)
    private String bookingRuleId;

    /**
     * {@code booking_type}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_BOOKING_TYPE)
    @XmlElement(name = COLUMN_NAME_BOOKING_TYPE)
    private Integer bookingType;

    /**
     * {@code prior_notice_duration_min}; Integer; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_PRIOR_NOTICE_DURATION_MIN)
    @XmlElement(name = COLUMN_NAME_PRIOR_NOTICE_DURATION_MIN)
    private Integer priorNoticeDurationMin;

    /**
     * {@code prior_notice_duration_max}; Integer; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_PRIOR_NOTICE_DURATION_MAX)
    @XmlElement(name = COLUMN_NAME_PRIOR_NOTICE_DURATION_MAX)
    private Integer priorNoticeDurationMax;

    /**
     * {@code prior_notice_last_day}; Integer; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_PRIOR_NOTICE_LAST_DAY)
    @XmlElement(name = COLUMN_NAME_PRIOR_NOTICE_LAST_DAY)
    private Integer priorNoticeLastDay;

    /**
     * {@code prior_notice_last_time}; Time; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_PRIOR_NOTICE_LAST_TIME)
    @XmlElement(name = COLUMN_NAME_PRIOR_NOTICE_LAST_TIME)
    private String priorNoticeLastTime;

    /**
     * {@code prior_notice_start_day}; Integer; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_PRIOR_NOTICE_START_DAY)
    @XmlElement(name = COLUMN_NAME_PRIOR_NOTICE_START_DAY)
    private Integer priorNoticeStartDay;

    /**
     * {@code prior_notice_start_time}; Time; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_PRIOR_NOTICE_START_TIME)
    @XmlElement(name = COLUMN_NAME_PRIOR_NOTICE_START_TIME)
    private String priorNoticeStartTime;

    /**
     * {@code prior_notice_service_id}; Foreign ID referencing calendar.service_id; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_PRIOR_NOTICE_SERVICE_ID)
    @XmlElement(name = COLUMN_NAME_PRIOR_NOTICE_SERVICE_ID)
    private String priorNoticeServiceId;

    /**
     * {@code message}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_MESSAGE)
    @XmlElement(name = COLUMN_NAME_MESSAGE)
    private String message;

    /**
     * {@code pickup_message}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_PICKUP_MESSAGE)
    @XmlElement(name = COLUMN_NAME_PICKUP_MESSAGE)
    private String pickupMessage;

    /**
     * {@code drop_off_message}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_DROP_OFF_MESSAGE)
    @XmlElement(name = COLUMN_NAME_DROP_OFF_MESSAGE)
    private String dropOffMessage;

    /**
     * {@code phone_number}; Phone number; Optional.
     */
    @JsonbProperty(COLUMN_NAME_PHONE_NUMBER)
    @XmlElement(name = COLUMN_NAME_PHONE_NUMBER)
    private String phoneNumber;

    /**
     * {@code info_url}; URL; Optional.
     */
    @JsonbProperty(COLUMN_NAME_INFO_URL)
    @XmlElement(name = COLUMN_NAME_INFO_URL)
    private String infoUrl;

    /**
     * {@code booking_url}; URL; Optional.
     */
    @JsonbProperty(COLUMN_NAME_BOOKING_URL)
    @XmlElement(name = COLUMN_NAME_BOOKING_URL)
    private String bookingUrl;
}
