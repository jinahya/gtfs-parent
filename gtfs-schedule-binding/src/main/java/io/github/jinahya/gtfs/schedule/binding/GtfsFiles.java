package io.github.jinahya.gtfs.schedule.binding;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * The registry of the dataset files and their binding classes.
 */
public final class GtfsFiles {

    /**
     * The binding classes of all dataset files, mapped by file names, in the order defined by the specification.
     */
    public static final Map<String, Class<?>> TYPES = Collections.unmodifiableMap(
            List.<Map.Entry<String, Class<?>>>of(
            Map.entry(Agency.FILE_NAME, Agency.class),
            Map.entry(Stop.FILE_NAME, Stop.class),
            Map.entry(Route.FILE_NAME, Route.class),
            Map.entry(Trip.FILE_NAME, Trip.class),
            Map.entry(StopTime.FILE_NAME, StopTime.class),
            Map.entry(Calendar.FILE_NAME, Calendar.class),
            Map.entry(CalendarDate.FILE_NAME, CalendarDate.class),
            Map.entry(FareAttribute.FILE_NAME, FareAttribute.class),
            Map.entry(FareRule.FILE_NAME, FareRule.class),
            Map.entry(Timeframe.FILE_NAME, Timeframe.class),
            Map.entry(RiderCategory.FILE_NAME, RiderCategory.class),
            Map.entry(FareMedia.FILE_NAME, FareMedia.class),
            Map.entry(FareProduct.FILE_NAME, FareProduct.class),
            Map.entry(FareLegRule.FILE_NAME, FareLegRule.class),
            Map.entry(FareLegJoinRule.FILE_NAME, FareLegJoinRule.class),
            Map.entry(FareTransferRule.FILE_NAME, FareTransferRule.class),
            Map.entry(Area.FILE_NAME, Area.class),
            Map.entry(StopArea.FILE_NAME, StopArea.class),
            Map.entry(Network.FILE_NAME, Network.class),
            Map.entry(RouteNetwork.FILE_NAME, RouteNetwork.class),
            Map.entry(Shape.FILE_NAME, Shape.class),
            Map.entry(Frequency.FILE_NAME, Frequency.class),
            Map.entry(Transfer.FILE_NAME, Transfer.class),
            Map.entry(Pathway.FILE_NAME, Pathway.class),
            Map.entry(Level.FILE_NAME, Level.class),
            Map.entry(LocationGroup.FILE_NAME, LocationGroup.class),
            Map.entry(LocationGroupStop.FILE_NAME, LocationGroupStop.class),
            Map.entry(BookingRule.FILE_NAME, BookingRule.class),
            Map.entry(Translation.FILE_NAME, Translation.class),
            Map.entry(FeedInfo.FILE_NAME, FeedInfo.class),
            Map.entry(Attribution.FILE_NAME, Attribution.class),
            Map.entry(License.FILE_NAME, License.class)
            ).stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a,
                                                LinkedHashMap::new)));

    /**
     * Returns the binding class of specified file name.
     *
     * @param fileName the file name, e.g. {@code stops.txt}.
     * @return an optional of the binding class; empty if {@code fileName} is not a dataset file.
     */
    public static Optional<Class<?>> typeOf(final String fileName) {
        return Optional.ofNullable(TYPES.get(fileName));
    }

    private GtfsFiles() {
        throw new AssertionError("instantiation is not allowed");
    }
}
