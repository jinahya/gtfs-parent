package io.github.jinahya.gtfs.schedule.binding;

/**
 * Constants for Jakarta XML Binding.
 */
final class JakartaXmlBindingConstants {

    /**
     * The namespace URI of all elements bound by this package.
     */
    public static final String NAMESPACE_URI = "https://jinahya.github.io/gtfs/schedule";

    /**
     * The preferred prefix for the {@link #NAMESPACE_URI}.
     */
    public static final String NAMESPACE_PREFIX = "gtfs";

    private JakartaXmlBindingConstants() {
        throw new AssertionError("instantiation is not allowed");
    }
}
