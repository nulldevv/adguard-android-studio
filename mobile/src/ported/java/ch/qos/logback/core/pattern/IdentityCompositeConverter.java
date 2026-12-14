package ch.qos.logback.core.pattern;

public class IdentityCompositeConverter extends ch.qos.logback.core.pattern.CompositeConverter {
    public IdentityCompositeConverter() {
        super();
    }

    public String transform(Object object, String text) {
        return text;
    }
}
