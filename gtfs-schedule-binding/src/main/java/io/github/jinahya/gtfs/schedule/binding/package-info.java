/**
 * GTFS data binding for Jakarta XML Binding and Jakarta JSON Binding.
 * <p>
 * All XML elements are qualified with the {@code https://jinahya.github.io/gtfs/schedule} namespace, with the preferred prefix {@code gtfs}.
 */
@XmlSchema(namespace = NAMESPACE_URI,
           elementFormDefault = XmlNsForm.QUALIFIED,
           xmlns = @XmlNs(prefix = NAMESPACE_PREFIX, namespaceURI = NAMESPACE_URI))
package io.github.jinahya.gtfs.schedule.binding;

import jakarta.xml.bind.annotation.XmlNs;
import jakarta.xml.bind.annotation.XmlNsForm;
import jakarta.xml.bind.annotation.XmlSchema;

import static io.github.jinahya.gtfs.schedule.binding.JakartaXmlBindingConstants.NAMESPACE_PREFIX;
import static io.github.jinahya.gtfs.schedule.binding.JakartaXmlBindingConstants.NAMESPACE_URI;
