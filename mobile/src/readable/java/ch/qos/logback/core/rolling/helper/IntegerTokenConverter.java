package ch.qos.logback.core.rolling.helper;

import ch.qos.logback.core.pattern.DynamicConverter;
import ch.qos.logback.core.pattern.FormatInfo;

public class IntegerTokenConverter extends DynamicConverter implements MonoTypedConverter {
    public static final String CONVERTER_KEY = "i";

    public String convert(int number) {
        String text = Integer.toString(number);
        FormatInfo formattingInfo = this.getFormattingInfo();
        if (formattingInfo == null) {
            return text;
        } else {
            int min = formattingInfo.getMin();
            StringBuilder builder = new StringBuilder();

            for (int index = text.length(); index < min; index++) {
                builder.append('0');
            }

            builder.append(text);
            return builder.toString();
        }
    }

    public String convert(Object value) {
        if (value != null) {
            if (value instanceof Integer) {
                return this.convert(((Integer)value).intValue());
            } else {
                StringBuilder builder = new StringBuilder();
                builder.append("Cannot convert ");
                builder.append(value);
                builder.append(" of type");
                builder.append(value.getClass().getName());
                throw new IllegalArgumentException(builder.toString());
            }
        } else {
            throw new IllegalArgumentException("Null argument forbidden");
        }
    }

    public boolean isApplicable(Object value) {
        return value instanceof Integer;
    }
}
