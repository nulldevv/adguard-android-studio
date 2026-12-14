package ch.qos.logback.core.joran.event;

public class EndEvent extends ch.qos.logback.core.joran.event.SaxEvent {
    public EndEvent(String text, String text2, String text3, org.xml.sax.Locator locator) {
        super(text, text2, text3, locator);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("  EndEvent(");
        String text = this.getQName();
        stringBuilder.append(text);
        stringBuilder.append(")  [");
        org.xml.sax.Locator locator2 = this.locator;
        int value = locator2.getLineNumber();
        stringBuilder.append(value);
        stringBuilder.append(",");
        org.xml.sax.Locator locator3 = this.locator;
        int value2 = locator3.getColumnNumber();
        stringBuilder.append(value2);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
