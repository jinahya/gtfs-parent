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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#translationstxt">translations.txt</a>
 */
@XmlRootElement(name = "translation")
@XmlAccessorType(XmlAccessType.FIELD)
public class Translation {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "translations.txt";

    /**
     * The column name of the {@code table_name} field.
     */
    public static final String COLUMN_NAME_TABLE_NAME = "table_name";

    /**
     * The column name of the {@code field_name} field.
     */
    public static final String COLUMN_NAME_FIELD_NAME = "field_name";

    /**
     * The column name of the {@code language} field.
     */
    public static final String COLUMN_NAME_LANGUAGE = "language";

    /**
     * The column name of the {@code translation} field.
     */
    public static final String COLUMN_NAME_TRANSLATION = "translation";

    /**
     * The column name of the {@code record_id} field.
     */
    public static final String COLUMN_NAME_RECORD_ID = "record_id";

    /**
     * The column name of the {@code record_sub_id} field.
     */
    public static final String COLUMN_NAME_RECORD_SUB_ID = "record_sub_id";

    /**
     * The column name of the {@code field_value} field.
     */
    public static final String COLUMN_NAME_FIELD_VALUE = "field_value";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_TABLE_NAME, COLUMN_NAME_FIELD_NAME, COLUMN_NAME_LANGUAGE, COLUMN_NAME_TRANSLATION, COLUMN_NAME_RECORD_ID, COLUMN_NAME_RECORD_SUB_ID, COLUMN_NAME_FIELD_VALUE);

    /**
     * Creates a new instance.
     */
    public Translation() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "tableName=" + tableName +
               ",fieldName=" + fieldName +
               ",language=" + language +
               ",translation=" + translation +
               ",recordId=" + recordId +
               ",recordSubId=" + recordSubId +
               ",fieldValue=" + fieldValue +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Translation that)) {
            return false;
        }
        return Objects.equals(tableName, that.tableName) &&
               Objects.equals(fieldName, that.fieldName) &&
               Objects.equals(language, that.language) &&
               Objects.equals(translation, that.translation) &&
               Objects.equals(recordId, that.recordId) &&
               Objects.equals(recordSubId, that.recordSubId) &&
               Objects.equals(fieldValue, that.fieldValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tableName, fieldName, language, translation, recordId, recordSubId, fieldValue);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TABLE_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TABLE_NAME} field.
     */
    public Integer getTableName() {
        return tableName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TABLE_NAME} field with specified value.
     *
     * @param tableName new value for the {@value #COLUMN_NAME_TABLE_NAME} field.
     */
    public void setTableName(final Integer tableName) {
        this.tableName = tableName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FIELD_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FIELD_NAME} field.
     */
    public String getFieldName() {
        return fieldName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FIELD_NAME} field with specified value.
     *
     * @param fieldName new value for the {@value #COLUMN_NAME_FIELD_NAME} field.
     */
    public void setFieldName(final String fieldName) {
        this.fieldName = fieldName;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LANGUAGE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LANGUAGE} field.
     */
    public String getLanguage() {
        return language;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LANGUAGE} field with specified value.
     *
     * @param language new value for the {@value #COLUMN_NAME_LANGUAGE} field.
     */
    public void setLanguage(final String language) {
        this.language = language;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_TRANSLATION} field.
     *
     * @return current value of the {@value #COLUMN_NAME_TRANSLATION} field.
     */
    public String getTranslation() {
        return translation;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_TRANSLATION} field with specified value.
     *
     * @param translation new value for the {@value #COLUMN_NAME_TRANSLATION} field.
     */
    public void setTranslation(final String translation) {
        this.translation = translation;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_RECORD_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_RECORD_ID} field.
     */
    public String getRecordId() {
        return recordId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_RECORD_ID} field with specified value.
     *
     * @param recordId new value for the {@value #COLUMN_NAME_RECORD_ID} field.
     */
    public void setRecordId(final String recordId) {
        this.recordId = recordId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_RECORD_SUB_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_RECORD_SUB_ID} field.
     */
    public String getRecordSubId() {
        return recordSubId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_RECORD_SUB_ID} field with specified value.
     *
     * @param recordSubId new value for the {@value #COLUMN_NAME_RECORD_SUB_ID} field.
     */
    public void setRecordSubId(final String recordSubId) {
        this.recordSubId = recordSubId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_FIELD_VALUE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_FIELD_VALUE} field.
     */
    public String getFieldValue() {
        return fieldValue;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_FIELD_VALUE} field with specified value.
     *
     * @param fieldValue new value for the {@value #COLUMN_NAME_FIELD_VALUE} field.
     */
    public void setFieldValue(final String fieldValue) {
        this.fieldValue = fieldValue;
    }

    // -----------------------------------------------------------------------------------------------------------------
    /**
     * {@code table_name}; Enum; Required.
     */
    @JsonbProperty(COLUMN_NAME_TABLE_NAME)
    @XmlElement(name = COLUMN_NAME_TABLE_NAME)
    private Integer tableName;

    /**
     * {@code field_name}; Text; Required.
     */
    @JsonbProperty(COLUMN_NAME_FIELD_NAME)
    @XmlElement(name = COLUMN_NAME_FIELD_NAME)
    private String fieldName;

    /**
     * {@code language}; Language code; Required.
     */
    @JsonbProperty(COLUMN_NAME_LANGUAGE)
    @XmlElement(name = COLUMN_NAME_LANGUAGE)
    private String language;

    /**
     * {@code translation}; Text or URL or Email or Phone number; Required.
     */
    @JsonbProperty(COLUMN_NAME_TRANSLATION)
    @XmlElement(name = COLUMN_NAME_TRANSLATION)
    private String translation;

    /**
     * {@code record_id}; Foreign ID; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_RECORD_ID)
    @XmlElement(name = COLUMN_NAME_RECORD_ID)
    private String recordId;

    /**
     * {@code record_sub_id}; Foreign ID; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_RECORD_SUB_ID)
    @XmlElement(name = COLUMN_NAME_RECORD_SUB_ID)
    private String recordSubId;

    /**
     * {@code field_value}; Text or URL or Email or Phone number; Conditionally Required.
     */
    @JsonbProperty(COLUMN_NAME_FIELD_VALUE)
    @XmlElement(name = COLUMN_NAME_FIELD_VALUE)
    private String fieldValue;
}
