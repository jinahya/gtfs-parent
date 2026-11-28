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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#levelstxt">levels.txt</a>
 */
@XmlRootElement(name = "level")
@XmlAccessorType(XmlAccessType.FIELD)
public class Level {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "levels.txt";

    /**
     * The column name of the {@code level_id} field.
     */
    public static final String COLUMN_NAME_LEVEL_ID = "level_id";

    /**
     * The column name of the {@code level_index} field.
     */
    public static final String COLUMN_NAME_LEVEL_INDEX = "level_index";

    /**
     * The column name of the {@code level_name} field.
     */
    public static final String COLUMN_NAME_LEVEL_NAME = "level_name";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_LEVEL_ID, COLUMN_NAME_LEVEL_INDEX, COLUMN_NAME_LEVEL_NAME);

    /**
     * Creates a new instance.
     */
    public Level() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "levelId=" + levelId +
               ",levelIndex=" + levelIndex +
               ",levelName=" + levelName +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Level that)) {
            return false;
        }
        return Objects.equals(levelId, that.levelId) &&
               Objects.equals(levelIndex, that.levelIndex) &&
               Objects.equals(levelName, that.levelName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(levelId, levelIndex, levelName);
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
     * Returns current value of the {@value #COLUMN_NAME_LEVEL_INDEX} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LEVEL_INDEX} field.
     */
    public Double getLevelIndex() {
        return levelIndex;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LEVEL_INDEX} field with specified value.
     *
     * @param levelIndex new value for the {@value #COLUMN_NAME_LEVEL_INDEX} field.
     */
    public void setLevelIndex(final Double levelIndex) {
        this.levelIndex = levelIndex;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_LEVEL_NAME} field.
     *
     * @return current value of the {@value #COLUMN_NAME_LEVEL_NAME} field.
     */
    public String getLevelName() {
        return levelName;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_LEVEL_NAME} field with specified value.
     *
     * @param levelName new value for the {@value #COLUMN_NAME_LEVEL_NAME} field.
     */
    public void setLevelName(final String levelName) {
        this.levelName = levelName;
    }

    /**
     * {@code level_id}; Unique ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_LEVEL_ID)
    @XmlElement(name = COLUMN_NAME_LEVEL_ID)
    private String levelId;

    /**
     * {@code level_index}; Float; Required.
     */
    @JsonbProperty(COLUMN_NAME_LEVEL_INDEX)
    @XmlElement(name = COLUMN_NAME_LEVEL_INDEX)
    private Double levelIndex;

    /**
     * {@code level_name}; Text; Optional.
     */
    @JsonbProperty(COLUMN_NAME_LEVEL_NAME)
    @XmlElement(name = COLUMN_NAME_LEVEL_NAME)
    private String levelName;
}
