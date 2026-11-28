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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#fare_attributestxt">fare_attributes.txt</a>
 */
@XmlRootElement(name = "fare_attribute")
@XmlAccessorType(XmlAccessType.FIELD)
public class FareAttribute {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "fare_attributes.txt";

    /**
     * The column name of the {@code fare_id} field.
     */
    public static final String COLUMN_NAME_FARE_ID = "fare_id";

    /**
     * The column name of the {@code price} field.
     */
    public static final String COLUMN_NAME_PRICE = "price";

    /**
     * The column name of the {@code currency_type} field.
     */
    public static final String COLUMN_NAME_CURRENCY_TYPE = "currency_type";

    /**
     * The column name of the {@code payment_method} field.
     */
    public static final String COLUMN_NAME_PAYMENT_METHOD = "payment_method";

    /**
     * The column name of the {@code transfers} field.
     */
    public static final String COLUMN_NAME_TRANSFERS = "transfers";

    /**
     * The column name of the {@code agency_id} field.
     */
    public static final String COLUMN_NAME_AGENCY_ID = "agency_id";

    /**
     * The column name of the {@code transfer_duration} field.
     */
    public static final String COLUMN_NAME_TRANSFER_DURATION = "transfer_duration";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_FARE_ID, COLUMN_NAME_PRICE, COLUMN_NAME_CURRENCY_TYPE, COLUMN_NAME_PAYMENT_METHOD, COLUMN_NAME_TRANSFERS, COLUMN_NAME_AGENCY_ID, COLUMN_NAME_TRANSFER_DURATION);

    /**
     * Creates a new instance.
     */
    public FareAttribute() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "fareId=" + fareId +
               ",price=" + price +
               ",currencyType=" + currencyType +
               ",paymentMethod=" + paymentMethod +
               ",transfers=" + transfers +
               ",agencyId=" + agencyId +
               ",transferDuration=" + transferDuration +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FareAttribute that)) {
            return false;
        }
        return Objects.equals(fareId, that.fareId) &&
               Objects.equals(price, that.price) &&
               Objects.equals(currencyType, that.currencyType) &&
               Objects.equals(paymentMethod, that.paymentMethod) &&
               Objects.equals(transfers, that.transfers) &&
               Objects.equals(agencyId, that.agencyId) &&
               Objects.equals(transferDuration, that.transferDuration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fareId, price, currencyType, paymentMethod, transfers, agencyId, transferDuration);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_ID} field.
     */
    public String getFareId() {
        return fareId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_ID} field with specified value.
     *
     * @param fareId new value for the {@value #COLUMN_NAME_FARE_ID} field.
     */
    public void setFareId(final String fareId) {
        this.fareId = fareId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PRICE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PRICE} field.
     */
    public Double getPrice() {
        return price;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PRICE} field with specified value.
     *
     * @param price new value for the {@value #COLUMN_NAME_PRICE} field.
     */
    public void setPrice(final Double price) {
        this.price = price;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_CURRENCY_TYPE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CURRENCY_TYPE} field.
     */
    public String getCurrencyType() {
        return currencyType;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CURRENCY_TYPE} field with specified value.
     *
     * @param currencyType new value for the {@value #COLUMN_NAME_CURRENCY_TYPE} field.
     */
    public void setCurrencyType(final String currencyType) {
        this.currencyType = currencyType;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_PAYMENT_METHOD} field.
     *
     * @return current value of the {@value #COLUMN_NAME_PAYMENT_METHOD} field.
     */
    public Integer getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_PAYMENT_METHOD} field with specified value.
     *
     * @param paymentMethod new value for the {@value #COLUMN_NAME_PAYMENT_METHOD} field.
     */
    public void setPaymentMethod(final Integer paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TRANSFERS} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRANSFERS} field.
     */
    public Integer getTransfers() {
        return transfers;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRANSFERS} field with specified value.
     *
     * @param transfers new value for the {@value #COLUMN_NAME_TRANSFERS} field.
     */
    public void setTransfers(final Integer transfers) {
        this.transfers = transfers;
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
     * Returns current value of the {@value #COLUMN_NAME_TRANSFER_DURATION} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRANSFER_DURATION} field.
     */
    public Integer getTransferDuration() {
        return transferDuration;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRANSFER_DURATION} field with specified value.
     *
     * @param transferDuration new value for the {@value #COLUMN_NAME_TRANSFER_DURATION} field.
     */
    public void setTransferDuration(final Integer transferDuration) {
        this.transferDuration = transferDuration;
    }

    /**
     * {@code fare_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_FARE_ID)
    @XmlElement(name = COLUMN_NAME_FARE_ID)
    private String fareId;

    /**
     * {@code price}; Non-negative float; Required.
     */
    @JsonbProperty(COLUMN_NAME_PRICE)
    @XmlElement(name = COLUMN_NAME_PRICE)
    private Double price;

    /**
     * {@code currency_type}; Currency code; Required.
     */
    @JsonbProperty(COLUMN_NAME_CURRENCY_TYPE)
    @XmlElement(name = COLUMN_NAME_CURRENCY_TYPE)
    private String currencyType;

    /**
     * {@code payment_method}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_PAYMENT_METHOD)
    @XmlElement(name = COLUMN_NAME_PAYMENT_METHOD)
    private Integer paymentMethod;

    /**
     * {@code transfers}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_TRANSFERS)
    @XmlElement(name = COLUMN_NAME_TRANSFERS)
    private Integer transfers;

    /**
     * {@code agency_id}; Foreign ID referencing agency.agency_id; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_AGENCY_ID)
    @XmlElement(name = COLUMN_NAME_AGENCY_ID)
    private String agencyId;

    /**
     * {@code transfer_duration}; Non-negative integer; Optional.
     */
    @JsonbProperty(COLUMN_NAME_TRANSFER_DURATION)
    @XmlElement(name = COLUMN_NAME_TRANSFER_DURATION)
    private Integer transferDuration;
}
