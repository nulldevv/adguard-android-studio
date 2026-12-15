package ch.qos.logback.core.rolling.helper;

import ch.qos.logback.core.pattern.DynamicConverter;
import ch.qos.logback.core.util.CachingDateFormatter;
import ch.qos.logback.core.util.DatePatternToRegexUtil;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

public class DateTokenConverter extends DynamicConverter implements MonoTypedConverter {
    public static final String AUXILIARY_TOKEN = "AUX";
    public static final String CONVERTER_KEY = "d";
    public static final String DEFAULT_DATE_PATTERN = "yyyy-MM-dd";
    private CachingDateFormatter cdf;
    private String datePattern;
    private boolean primary = true;
    private TimeZone timeZone;

    public String convert(Object value) {
        if (value != null) {
            if (value instanceof Date) {
                return this.convert((Date)value);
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

    public String convert(Date date) {
        return this.cdf.format(date.getTime());
    }

    public String getDatePattern() {
        return this.datePattern;
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public boolean isApplicable(Object value) {
        return value instanceof Date;
    }

    public boolean isPrimary() {
        return this.primary;
    }

    public void start() {
        String firstOption = this.getFirstOption();
        this.datePattern = firstOption;
        if (firstOption == null) {
            this.datePattern = "yyyy-MM-dd";
        }

        List optionList = this.getOptionList();
        if (optionList != null) {
            for (int index = 1; index < optionList.size(); index++) {
                String text = (String)optionList.get(index);
                if ("AUX".equalsIgnoreCase(text)) {
                    this.primary = false;
                } else {
                    this.timeZone = TimeZone.getTimeZone(text);
                }
            }
        }

        CachingDateFormatter cachingDateFormatter = new CachingDateFormatter(this.datePattern);
        this.cdf = cachingDateFormatter;
        TimeZone timeZone = this.timeZone;
        if (timeZone != null) {
            cachingDateFormatter.setTimeZone(timeZone);
        }
    }

    public String toRegex() {
        return new DatePatternToRegexUtil(this.datePattern).toRegex();
    }
}
