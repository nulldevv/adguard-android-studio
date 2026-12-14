package ch.qos.logback.core.joran.action;

public abstract class Action extends ch.qos.logback.core.spi.ContextAwareBase {
    public static final String ACTION_CLASS_ATTRIBUTE = "actionClass";
    public static final String CLASS_ATTRIBUTE = "class";
    public static final String FILE_ATTRIBUTE = "file";
    public static final String KEY_ATTRIBUTE = "key";
    public static final String NAME_ATTRIBUTE = "name";
    public static final String PATTERN_ATTRIBUTE = "pattern";
    public static final String SCOPE_ATTRIBUTE = "scope";
    public static final String VALUE_ATTRIBUTE = "value";

    public Action() {
        super();
    }

    public abstract void begin(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text, org.xml.sax.Attributes attributes);

    public void body(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text) {

    }

    public abstract void end(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text);

    public int getColumnNumber(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext) {
        ch.qos.logback.core.joran.spi.Interpreter interpreter = interpretationContext.getJoranInterpreter();
        org.xml.sax.Locator locator = interpreter.getLocator();
        if (locator == null) {
            return -1;
        }
        return locator.getColumnNumber();
    }

    public String getLineColStr(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("line: ");
        int value = this.getLineNumber(interpretationContext);
        stringBuilder.append(value);
        stringBuilder.append(", column: ");
        int value2 = this.getColumnNumber(interpretationContext);
        stringBuilder.append(value2);
        return stringBuilder.toString();
    }

    public int getLineNumber(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext) {
        ch.qos.logback.core.joran.spi.Interpreter interpreter = interpretationContext.getJoranInterpreter();
        org.xml.sax.Locator locator = interpreter.getLocator();
        if (locator == null) {
            return -1;
        }
        return locator.getLineNumber();
    }

    public String toString() {
        Class type = this.getClass();
        return type.getName();
    }
}
