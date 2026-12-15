package ch.qos.logback.core.pattern;

public abstract class CompositeConverter extends DynamicConverter {
    Converter childConverter;

    public String convert(Object value) {
        StringBuilder builder = new StringBuilder();

        for (Converter childConverter = this.childConverter; childConverter != null; childConverter = childConverter.next) {
            childConverter.write(builder, value);
        }

        return this.transform(value, builder.toString());
    }

    public Converter getChildConverter() {
        return this.childConverter;
    }

    public void setChildConverter(Converter childConverter) {
        this.childConverter = childConverter;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("CompositeConverter<");
        FormatInfo formatInfo = super.formattingInfo;
        if (formatInfo != null) {
            builder.append(formatInfo);
        }

        if (this.childConverter != null) {
            builder.append(", children: ");
            builder.append(this.childConverter);
        }

        builder.append(">");
        return builder.toString();
    }

    public abstract String transform(Object value, String text);
}
