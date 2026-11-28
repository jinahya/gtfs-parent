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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#rider_categoriestxt">rider_categories.txt</a>
 */
@XmlRootElement(name = "rider_category")
@XmlAccessorType(XmlAccessType.FIELD)
public class RiderCategory {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "rider_categories.txt";

    /**
     * The column name of the {@code rider_category_id} field.
     */
    public static final String COLUMN_NAME_RIDER_CATEGORY_ID = "rider_category_id";

    /**
     * The column name of the {@code rider_category_name} field.
     */
    public static final String COLUMN_NAME_RIDER_CATEGORY_NAME = "rider_category_name";

    /**
     * The column name of the {@code is_default_fare_category} field.
     */
    public static final String COLUMN_NAME_IS_DEFAULT_FARE_CATEGORY = "is_default_fare_category";

    /**
     * The column name of the {@code eligibility_url} field.
     */
    public static final String COLUMN_NAME_ELIGIBILITY_URL = "eligibility_url";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_RIDER_CATEGORY_ID, COLUMN_NAME_RIDER_CATEGORY_NAME, COLUMN_NAME_IS_DEFAULT_FARE_CATEGORY, COLUMN_NAME_ELIGIBILITY_URL);

    /**
     * Creates a new instance.
     */
    public RiderCategory() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "riderCategoryId=" + riderCategoryId +
               ",riderCategoryName=" + riderCategoryName +
               ",isDefaultFareCategory=" + isDefaultFareCategory +
               ",eligibilityUrl=" + eligibilityUrl +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiderCategory that)) {
            return false;
        }
        return Objects.equals(riderCategoryId, that.riderCategoryId) &&
               Objects.equals(riderCategoryName, that.riderCategoryName) &&
               Objects.equals(isDefaultFareCategory, that.isDefaultFareCategory) &&
               Objects.equals(eligibilityUrl, that.eligibilityUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(riderCategoryId, riderCategoryName, isDefaultFareCategory, eligibilityUrl);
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
     * Returns current value of the {@value #COLUMN_NAME_RIDER_CATEGORY_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_RIDER_CATEGORY_NAME} field.
     */
    public String getRiderCategoryName() {
        return riderCategoryName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_RIDER_CATEGORY_NAME} field with specified value.
     *
     * @param riderCategoryName new value for the {@value #COLUMN_NAME_RIDER_CATEGORY_NAME} field.
     */
    public void setRiderCategoryName(final String riderCategoryName) {
        this.riderCategoryName = riderCategoryName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_IS_DEFAULT_FARE_CATEGORY} field.
     *
     * @return current value of the {@value #COLUMN_NAME_IS_DEFAULT_FARE_CATEGORY} field.
     */
    public Integer getIsDefaultFareCategory() {
        return isDefaultFareCategory;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_IS_DEFAULT_FARE_CATEGORY} field with specified value.
     *
     * @param isDefaultFareCategory new value for the {@value #COLUMN_NAME_IS_DEFAULT_FARE_CATEGORY} field.
     */
    public void setIsDefaultFareCategory(final Integer isDefaultFareCategory) {
        this.isDefaultFareCategory = isDefaultFareCategory;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_ELIGIBILITY_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_ELIGIBILITY_URL} field.
     */
    public String getEligibilityUrl() {
        return eligibilityUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_ELIGIBILITY_URL} field with specified value.
     *
     * @param eligibilityUrl new value for the {@value #COLUMN_NAME_ELIGIBILITY_URL} field.
     */
    public void setEligibilityUrl(final String eligibilityUrl) {
        this.eligibilityUrl = eligibilityUrl;
    }

    /**
     * {@code rider_category_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_RIDER_CATEGORY_ID)
    @XmlElement(name = COLUMN_NAME_RIDER_CATEGORY_ID)
    private String riderCategoryId;

    /**
     * {@code rider_category_name}; Text; Required.
     */
    @JsonbProperty(COLUMN_NAME_RIDER_CATEGORY_NAME)
    @XmlElement(name = COLUMN_NAME_RIDER_CATEGORY_NAME)
    private String riderCategoryName;

    /**
     * {@code is_default_fare_category}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_IS_DEFAULT_FARE_CATEGORY)
    @XmlElement(name = COLUMN_NAME_IS_DEFAULT_FARE_CATEGORY)
    private Integer isDefaultFareCategory;

    /**
     * {@code eligibility_url}; URL; Optional.
     */
    @JsonbProperty(COLUMN_NAME_ELIGIBILITY_URL)
    @XmlElement(name = COLUMN_NAME_ELIGIBILITY_URL)
    private String eligibilityUrl;
}
