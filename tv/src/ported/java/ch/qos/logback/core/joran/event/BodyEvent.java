package ch.qos.logback.core.joran.event;

public class BodyEvent extends ch.qos.logback.core.joran.event.SaxEvent {
    private String text;

    public BodyEvent(String text, org.xml.sax.Locator locator) {
        super((String) null, (String) null, (String) null, locator);
        this.text = text;
    }

    public void append(String text) {
        StringBuilder stringBuilder = new StringBuilder();
        String text2 = this.text;
        stringBuilder.append(text2);
        stringBuilder.append(text);
        String text3 = stringBuilder.toString();
        this.text = text3;
    }

    public String getText() {
        String text2 = this.text;
        if (text2 == null) {
            return text2;
        }
        return text2.trim();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BodyEvent(");
        String text = this.getText();
        stringBuilder.append(text);
        stringBuilder.append(")");
        org.xml.sax.Locator locator2 = this.locator;
        int value = locator2.getLineNumber();
        stringBuilder.append(value);
        stringBuilder.append(",");
        org.xml.sax.Locator locator3 = this.locator;
        int value2 = locator3.getColumnNumber();
        stringBuilder.append(value2);
        return stringBuilder.toString();
    }
}
