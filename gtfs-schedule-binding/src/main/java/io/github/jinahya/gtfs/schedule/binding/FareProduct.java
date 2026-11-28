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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#fare_productstxt">fare_products.txt</a>
 */
@XmlRootElement(name = "fare_product")
@XmlAccessorType(XmlAccessType.FIELD)
public class FareProduct {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "fare_products.txt";

    /**
     * The column name of the {@code fare_product_id} field.
     */
    public static final String COLUMN_NAME_FARE_PRODUCT_ID = "fare_product_id";

    /**
     * The column name of the {@code fare_product_name} field.
     */
    public static final String COLUMN_NAME_FARE_PRODUCT_NAME = "fare_product_name";

    /**
     * The column name of the {@code rider_category_id} field.
     */
    public static final String COLUMN_NAME_RIDER_CATEGORY_ID = "rider_category_id";

    /**
     * The column name of the {@code fare_media_id} field.
     */
    public static final String COLUMN_NAME_FARE_MEDIA_ID = "fare_media_id";

    /**
     * The column name of the {@code amount} field.
     */
    public static final String COLUMN_NAME_AMOUNT = "amount";

    /**
     * The column name of the {@code currency} field.
     */
    public static final String COLUMN_NAME_CURRENCY = "currency";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_FARE_PRODUCT_ID, COLUMN_NAME_FARE_PRODUCT_NAME, COLUMN_NAME_RIDER_CATEGORY_ID, COLUMN_NAME_FARE_MEDIA_ID, COLUMN_NAME_AMOUNT, COLUMN_NAME_CURRENCY);

    /**
     * Creates a new instance.
     */
    public FareProduct() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "fareProductId=" + fareProductId +
               ",fareProductName=" + fareProductName +
               ",riderCategoryId=" + riderCategoryId +
               ",fareMediaId=" + fareMediaId +
               ",amount=" + amount +
               ",currency=" + currency +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FareProduct that)) {
            return false;
        }
        return Objects.equals(fareProductId, that.fareProductId) &&
               Objects.equals(fareProductName, that.fareProductName) &&
               Objects.equals(riderCategoryId, that.riderCategoryId) &&
               Objects.equals(fareMediaId, that.fareMediaId) &&
               Objects.equals(amount, that.amount) &&
               Objects.equals(currency, that.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fareProductId, fareProductName, riderCategoryId, fareMediaId, amount, currency);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_PRODUCT_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_PRODUCT_ID} field.
     */
    public String getFareProductId() {
        return fareProductId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_PRODUCT_ID} field with specified value.
     *
     * @param fareProductId new value for the {@value #COLUMN_NAME_FARE_PRODUCT_ID} field.
     */
    public void setFareProductId(final String fareProductId) {
        this.fareProductId = fareProductId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_PRODUCT_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_PRODUCT_NAME} field.
     */
    public String getFareProductName() {
        return fareProductName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_PRODUCT_NAME} field with specified value.
     *
     * @param fareProductName new value for the {@value #COLUMN_NAME_FARE_PRODUCT_NAME} field.
     */
    public void setFareProductName(final String fareProductName) {
        this.fareProductName = fareProductName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_RIDER_CATEGORY_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_RIDER_CATEGORY_ID} field.
     */
    public String getRiderCategoryId() {
        return riderCategoryId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_RIDER_CATEGORY_ID} field with specified value.
     *
     * @param riderCategoryId new value for the {@value #COLUMN_NAME_RIDER_CATEGORY_ID} field.
     */
    public void setRiderCategoryId(final String riderCategoryId) {
        this.riderCategoryId = riderCategoryId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FARE_MEDIA_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FARE_MEDIA_ID} field.
     */
    public String getFareMediaId() {
        return fareMediaId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FARE_MEDIA_ID} field with specified value.
     *
     * @param fareMediaId new value for the {@value #COLUMN_NAME_FARE_MEDIA_ID} field.
     */
    public void setFareMediaId(final String fareMediaId) {
        this.fareMediaId = fareMediaId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_AMOUNT} field.
     *
     * @return current value of the {@value #COLUMN_NAME_AMOUNT} field.
     */
    public java.math.BigDecimal getAmount() {
        return amount;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_AMOUNT} field with specified value.
     *
     * @param amount new value for the {@value #COLUMN_NAME_AMOUNT} field.
     */
    public void setAmount(final java.math.BigDecimal amount) {
        this.amount = amount;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_CURRENCY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CURRENCY} field.
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CURRENCY} field with specified value.
     *
     * @param currency new value for the {@value #COLUMN_NAME_CURRENCY} field.
     */
    public void setCurrency(final String currency) {
        this.currency = currency;
    }

    /**
     * {@code fare_product_id}; ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_FARE_PRODUCT_ID)
    @XmlElement(name = COLUMN_NAME_FARE_PRODUCT_ID)
    private String fareProductId;

    /**
     * {@code fare_product_name}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FARE_PRODUCT_NAME)
    @XmlElement(name = COLUMN_NAME_FARE_PRODUCT_NAME)
    private String fareProductName;

    /**
     * {@code rider_category_id}; Foreign ID referencing rider_categories.rider_category_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_RIDER_CATEGORY_ID)
    @XmlElement(name = COLUMN_NAME_RIDER_CATEGORY_ID)
    private String riderCategoryId;

    /**
     * {@code fare_media_id}; Foreign ID referencing fare_media.fare_media_id; Optional.
     */
    @JsonbProperty(COLUMN_NAME_FARE_MEDIA_ID)
    @XmlElement(name = COLUMN_NAME_FARE_MEDIA_ID)
    private String fareMediaId;

    /**
     * {@code amount}; Currency amount; Required.
     */
    @JsonbProperty(COLUMN_NAME_AMOUNT)
    @XmlElement(name = COLUMN_NAME_AMOUNT)
    private java.math.BigDecimal amount;

    /**
     * {@code currency}; Currency code; Required.
     */
    @JsonbProperty(COLUMN_NAME_CURRENCY)
    @XmlElement(name = COLUMN_NAME_CURRENCY)
    private String currency;
}
