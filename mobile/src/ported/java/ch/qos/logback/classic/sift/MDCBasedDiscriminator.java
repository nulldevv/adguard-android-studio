package ch.qos.logback.classic.sift;

public class MDCBasedDiscriminator extends ch.qos.logback.core.sift.AbstractDiscriminator {
    private String defaultValue;
    private String key;

    public MDCBasedDiscriminator() {
        super();
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    public String getDiscriminatingValue(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        java.util.Map map = iLoggingEvent.getMDCPropertyMap();
        if (map != null) {
            String text = this.key;
            Object object = map.get((Object) text);
            String text2 = (String) object;
            if (text2 != null) {
                return text2;
            }
            return this.defaultValue;
        }
        return this.defaultValue;
    }

    public String getDiscriminatingValue(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.getDiscriminatingValue(iLoggingEvent);
    }

    public String getKey() {
        return this.key;
    }

    public void setDefaultValue(String text) {
        this.defaultValue = text;
    }

    public void setKey(String text) {
        this.key = text;
    }

    public void start() {
        String text = this.key;
        boolean flag = ch.qos.logback.core.util.OptionHelper.isEmpty(text);
        if (!flag) {
            String text2 = this.defaultValue;
            boolean flag2 = ch.qos.logback.core.util.OptionHelper.isEmpty(text2);
            if (!flag2) {
                if (0 != 0) {
                    return;
                }
                this.started = true;
                return;
            }
            int value = (0 + 1);
            this.addError("The \"DefaultValue\" property must be set");
            if (value != 0) {
                return;
            }
            this.started = true;
            return;
        }
        this.addError("The \"Key\" property must be set");
        String text3 = this.defaultValue;
        boolean flag3 = ch.qos.logback.core.util.OptionHelper.isEmpty(text3);
        if (!flag3) {
            if (1 != 0) {
                return;
            }
            this.started = true;
            return;
        }
        int value2 = (1 + 1);
        this.addError("The \"DefaultValue\" property must be set");
        if (value2 != 0) {
            return;
        }
        this.started = true;
    }
}
