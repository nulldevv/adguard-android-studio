package ch.qos.logback.core.pattern;

public final class LiteralConverter extends ch.qos.logback.core.pattern.Converter {
    String literal;

    public LiteralConverter(String text) {
        super();
        this.literal = text;
    }

    public String convert(Object object) {
        return this.literal;
    }
}
