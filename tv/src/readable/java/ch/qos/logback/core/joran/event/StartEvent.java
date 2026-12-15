package ch.qos.logback.core.joran.event;

import ch.qos.logback.core.joran.spi.ElementPath;
import org.xml.sax.Attributes;
import org.xml.sax.Locator;
import org.xml.sax.helpers.AttributesImpl;

public class StartEvent extends SaxEvent {
    public final Attributes attributes;
    public final ElementPath elementPath;

    public StartEvent(ElementPath elementPath, String text, String text2, String text3, Attributes attributes, Locator locator) {
        super(text, text2, text3, locator);
        this.attributes = new AttributesImpl(attributes);
        this.elementPath = elementPath;
    }

    public Attributes getAttributes() {
        return this.attributes;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder("StartEvent(");
        builder.append(this.getQName());
        if (this.attributes != null) {
            for (int index = 0; index < this.attributes.getLength(); index++) {
                if (index > 0) {
                    builder.append(' ');
                }

                builder.append(this.attributes.getLocalName(index));
                builder.append("=\"");
                builder.append(this.attributes.getValue(index));
                builder.append("\"");
            }
        }

        builder.append(")  [");
        builder.append(super.locator.getLineNumber());
        builder.append(",");
        builder.append(super.locator.getColumnNumber());
        builder.append("]");
        return builder.toString();
    }
}
