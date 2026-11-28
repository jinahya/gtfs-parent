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
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#shapestxt">shapes.txt</a>
 */
@XmlRootElement(name = "shape")
@XmlAccessorType(XmlAccessType.FIELD)
public class Shape {

    /**
     * The name of the file.
     */
    public static final String FILE_NAME = "shapes.txt";

    /**
     * The column name of the {@code shape_id} field.
     */
    public static final String COLUMN_NAME_SHAPE_ID = "shape_id";

    /**
     * The column name of the {@code shape_pt_lat} field.
     */
    public static final String COLUMN_NAME_SHAPE_PT_LAT = "shape_pt_lat";

    /**
     * The column name of the {@code shape_pt_lon} field.
     */
    public static final String COLUMN_NAME_SHAPE_PT_LON = "shape_pt_lon";

    /**
     * The column name of the {@code shape_pt_sequence} field.
     */
    public static final String COLUMN_NAME_SHAPE_PT_SEQUENCE = "shape_pt_sequence";

    /**
     * The column name of the {@code shape_dist_traveled} field.
     */
    public static final String COLUMN_NAME_SHAPE_DIST_TRAVELED = "shape_dist_traveled";

    /**
     * The names of all columns, in the order defined by the specification.
     */
    public static final List<String> COLUMN_NAMES = List.of(COLUMN_NAME_SHAPE_ID, COLUMN_NAME_SHAPE_PT_LAT, COLUMN_NAME_SHAPE_PT_LON, COLUMN_NAME_SHAPE_PT_SEQUENCE, COLUMN_NAME_SHAPE_DIST_TRAVELED);

    /**
     * Creates a new instance.
     */
    public Shape() {
        super();
    }

    @Override
    public String toString() {
        return super.toString() + '{' +
               "shapeId=" + shapeId +
               ",shapePtLat=" + shapePtLat +
               ",shapePtLon=" + shapePtLon +
               ",shapePtSequence=" + shapePtSequence +
               ",shapeDistTraveled=" + shapeDistTraveled +
               '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shape that)) {
            return false;
        }
        return Objects.equals(shapeId, that.shapeId) &&
               Objects.equals(shapePtLat, that.shapePtLat) &&
               Objects.equals(shapePtLon, that.shapePtLon) &&
               Objects.equals(shapePtSequence, that.shapePtSequence) &&
               Objects.equals(shapeDistTraveled, that.shapeDistTraveled);
    }

    @Override
    public int hashCode() {
        return Objects.hash(shapeId, shapePtLat, shapePtLon, shapePtSequence, shapeDistTraveled);
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SHAPE_ID} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SHAPE_ID} field.
     */
    public String getShapeId() {
        return shapeId;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SHAPE_ID} field with specified value.
     *
     * @param shapeId new value for the {@value #COLUMN_NAME_SHAPE_ID} field.
     */
    public void setShapeId(final String shapeId) {
        this.shapeId = shapeId;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SHAPE_PT_LAT} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SHAPE_PT_LAT} field.
     */
    public Double getShapePtLat() {
        return shapePtLat;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SHAPE_PT_LAT} field with specified value.
     *
     * @param shapePtLat new value for the {@value #COLUMN_NAME_SHAPE_PT_LAT} field.
     */
    public void setShapePtLat(final Double shapePtLat) {
        this.shapePtLat = shapePtLat;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SHAPE_PT_LON} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SHAPE_PT_LON} field.
     */
    public Double getShapePtLon() {
        return shapePtLon;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SHAPE_PT_LON} field with specified value.
     *
     * @param shapePtLon new value for the {@value #COLUMN_NAME_SHAPE_PT_LON} field.
     */
    public void setShapePtLon(final Double shapePtLon) {
        this.shapePtLon = shapePtLon;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SHAPE_PT_SEQUENCE} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SHAPE_PT_SEQUENCE} field.
     */
    public Integer getShapePtSequence() {
        return shapePtSequence;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SHAPE_PT_SEQUENCE} field with specified value.
     *
     * @param shapePtSequence new value for the {@value #COLUMN_NAME_SHAPE_PT_SEQUENCE} field.
     */
    public void setShapePtSequence(final Integer shapePtSequence) {
        this.shapePtSequence = shapePtSequence;
    }

    /**
     * Returns current value of the {@value #COLUMN_NAME_SHAPE_DIST_TRAVELED} field.
     *
     * @return current value of the {@value #COLUMN_NAME_SHAPE_DIST_TRAVELED} field.
     */
    public Double getShapeDistTraveled() {
        return shapeDistTraveled;
    }

    /**
     * Replaces current value of the {@value #COLUMN_NAME_SHAPE_DIST_TRAVELED} field with specified value.
     *
     * @param shapeDistTraveled new value for the {@value #COLUMN_NAME_SHAPE_DIST_TRAVELED} field.
     */
    public void setShapeDistTraveled(final Double shapeDistTraveled) {
        this.shapeDistTraveled = shapeDistTraveled;
    }

    /**
     * {@code shape_id}; ID; Required.
     */
    @JsonbProperty(COLUMN_NAME_SHAPE_ID)
    @XmlElement(name = COLUMN_NAME_SHAPE_ID)
    private String shapeId;

    /**
     * {@code shape_pt_lat}; Latitude; Required.
     */
    @JsonbProperty(COLUMN_NAME_SHAPE_PT_LAT)
    @XmlElement(name = COLUMN_NAME_SHAPE_PT_LAT)
    private Double shapePtLat;

    /**
     * {@code shape_pt_lon}; Longitude; Required.
     */
    @JsonbProperty(COLUMN_NAME_SHAPE_PT_LON)
    @XmlElement(name = COLUMN_NAME_SHAPE_PT_LON)
    private Double shapePtLon;

    /**
     * {@code shape_pt_sequence}; Non-negative integer; Required.
     */
    @JsonbProperty(COLUMN_NAME_SHAPE_PT_SEQUENCE)
    @XmlElement(name = COLUMN_NAME_SHAPE_PT_SEQUENCE)
    private Integer shapePtSequence;

    /**
     * {@code shape_dist_traveled}; Non-negative float; Optional.
     */
    @JsonbProperty(COLUMN_NAME_SHAPE_DIST_TRAVELED)
    @XmlElement(name = COLUMN_NAME_SHAPE_DIST_TRAVELED)
    private Double shapeDistTraveled;
}
