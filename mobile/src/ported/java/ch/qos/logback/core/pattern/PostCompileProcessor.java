package ch.qos.logback.core.pattern;

public interface PostCompileProcessor {
    void process(ch.qos.logback.core.Context context, ch.qos.logback.core.pattern.Converter converter);
}
