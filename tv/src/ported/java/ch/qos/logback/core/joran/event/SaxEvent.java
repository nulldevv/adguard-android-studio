package ch.qos.logback.core.joran.event;

public class SaxEvent {
    public final String localName;
    public final org.xml.sax.Locator locator;
    public final String namespaceURI;
    public final String qName;

    public SaxEvent(String text, String text2, String text3, org.xml.sax.Locator locator) {
        this.namespaceURI = text;
        this.localName = text2;
        this.qName = text3;
        org.xml.sax.helpers.LocatorImpl locatorImpl = new org.xml.sax.helpers.LocatorImpl(locator);
        this.locator = locatorImpl;
    }

    public String getLocalName() {
        return this.localName;
    }

    public org.xml.sax.Locator getLocator() {
        return this.locator;
    }

    public String getNamespaceURI() {
        return this.namespaceURI;
    }

    public String getQName() {
        return this.qName;
    }
}
