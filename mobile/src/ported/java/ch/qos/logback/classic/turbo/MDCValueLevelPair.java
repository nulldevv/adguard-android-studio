package ch.qos.logback.classic.turbo;

public class MDCValueLevelPair {
    private ch.qos.logback.classic.Level level;
    private String value;

    public MDCValueLevelPair() {}

    public ch.qos.logback.classic.Level getLevel() {
        return this.level;
    }

    public String getValue() {
        return this.value;
    }

    public void setLevel(ch.qos.logback.classic.Level level) {
        this.level = level;
    }

    public void setValue(String text) {
        this.value = text;
    }
}
