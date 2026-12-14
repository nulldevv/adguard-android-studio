package ch.qos.logback.core.joran.spi;

class CAI_WithLocatorSupport extends ch.qos.logback.core.spi.ContextAwareImpl {
    public CAI_WithLocatorSupport(ch.qos.logback.core.Context context, ch.qos.logback.core.joran.spi.Interpreter interpreter) {
        super(context, (Object) interpreter);
    }

    public Object getOrigin() {
        Object object = super.getOrigin();
        ch.qos.logback.core.joran.spi.Interpreter interpreter = (ch.qos.logback.core.joran.spi.Interpreter) object;
        org.xml.sax.Locator locator = interpreter.locator;
        Class type = ch.qos.logback.core.joran.spi.Interpreter.class;
        if (locator == null) {
            StringBuilder stringBuilder = new StringBuilder();
            String text = type.getName();
            stringBuilder.append(text);
            stringBuilder.append("@NA:NA");
            String text2 = stringBuilder.toString();
            return text2;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        String text3 = type.getName();
        stringBuilder2.append(text3);
        stringBuilder2.append("@");
        int value = locator.getLineNumber();
        stringBuilder2.append(value);
        stringBuilder2.append(":");
        int value2 = locator.getColumnNumber();
        stringBuilder2.append(value2);
        String text4 = stringBuilder2.toString();
        return text4;
    }
}
