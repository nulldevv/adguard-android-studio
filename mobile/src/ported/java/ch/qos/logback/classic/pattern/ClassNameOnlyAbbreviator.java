package ch.qos.logback.classic.pattern;

public class ClassNameOnlyAbbreviator implements ch.qos.logback.classic.pattern.Abbreviator {
    public ClassNameOnlyAbbreviator() {}

    public String abbreviate(String text) {
        int value = text.lastIndexOf(46);
        if (value == -1) {
            return text;
        }
        int value2 = (value + 1);
        int value3 = text.length();
        return text.substring(value2, value3);
    }
}
