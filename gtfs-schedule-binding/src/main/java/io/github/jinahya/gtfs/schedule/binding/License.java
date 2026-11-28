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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#licensestxt">licenses.txt</a>
 */
@XmlRootElement(name = "license")
@XmlAccessorType(XmlAccessType.FIELD)
public class License {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "licenses.txt";

    /**
     * The column name of the {@code licensed_table_name} field.
     */
    public static final String COLUMN_NAME_LICENSED_TABLE_NAME = "licensed_table_name";

    /**
     * The column name of the {@code license_spdx_id} field.
     */
    public static final String COLUMN_NAME_LICENSE_SPDX_ID = "license_spdx_id";

    /**
     * The column name of the {@code custom_license_url} field.
     */
    public static final String COLUMN_NAME_CUSTOM_LICENSE_URL = "custom_license_url";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_LICENSED_TABLE_NAME, COLUMN_NAME_LICENSE_SPDX_ID, COLUMN_NAME_CUSTOM_LICENSE_URL);

    /**
     * Creates a new instance.
     */
    public License() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "licensedTableName=" + licensedTableName +
               ",licenseSpdxId=" + licenseSpdxId +
               ",customLicenseUrl=" + customLicenseUrl +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof License that)) {
            return false;
        }
        return Objects.equals(licensedTableName, that.licensedTableName) &&
               Objects.equals(licenseSpdxId, that.licenseSpdxId) &&
               Objects.equals(customLicenseUrl, that.customLicenseUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(licensedTableName, licenseSpdxId, customLicenseUrl);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LICENSED_TABLE_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LICENSED_TABLE_NAME} field.
     */
    public String getLicensedTableName() {
        return licensedTableName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LICENSED_TABLE_NAME} field with specified value.
     *
     * @param licensedTableName new value for the {@value #COLUMN_NAME_LICENSED_TABLE_NAME} field.
     */
    public void setLicensedTableName(final String licensedTableName) {
        this.licensedTableName = licensedTableName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LICENSE_SPDX_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LICENSE_SPDX_ID} field.
     */
    public String getLicenseSpdxId() {
        return licenseSpdxId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LICENSE_SPDX_ID} field with specified value.
     *
     * @param licenseSpdxId new value for the {@value #COLUMN_NAME_LICENSE_SPDX_ID} field.
     */
    public void setLicenseSpdxId(final String licenseSpdxId) {
        this.licenseSpdxId = licenseSpdxId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_CUSTOM_LICENSE_URL} field.
     *
     * @return current value of the {@value #COLUMN_NAME_CUSTOM_LICENSE_URL} field.
     */
    public String getCustomLicenseUrl() {
        return customLicenseUrl;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_CUSTOM_LICENSE_URL} field with specified value.
     *
     * @param customLicenseUrl new value for the {@value #COLUMN_NAME_CUSTOM_LICENSE_URL} field.
     */
    public void setCustomLicenseUrl(final String customLicenseUrl) {
        this.customLicenseUrl = customLicenseUrl;
    }

    /**
     * {@code licensed_table_name}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_LICENSED_TABLE_NAME)
    @XmlElement(name = COLUMN_NAME_LICENSED_TABLE_NAME)
    private String licensedTableName;

    /**
     * {@code license_spdx_id}; SPDX ID; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_LICENSE_SPDX_ID)
    @XmlElement(name = COLUMN_NAME_LICENSE_SPDX_ID)
    private String licenseSpdxId;

    /**
     * {@code custom_license_url}; URL; Conditionally Forbidden.
     */
    @JsonbProperty(COLUMN_NAME_CUSTOM_LICENSE_URL)
    @XmlElement(name = COLUMN_NAME_CUSTOM_LICENSE_URL)
    private String customLicenseUrl;
}
