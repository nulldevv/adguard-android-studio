package ch.qos.logback.classic.encoder;

public class PatternLayoutEncoder extends ch.qos.logback.core.pattern.PatternLayoutEncoderBase {
    public PatternLayoutEncoder() {
        super();
    }

    public void start() {
        ch.qos.logback.classic.PatternLayout patternLayout = new ch.qos.logback.classic.PatternLayout();
        ch.qos.logback.core.Context context2 = this.context;
        ((ch.qos.logback.core.LayoutBase) patternLayout).setContext(context2);
        String text = this.getPattern();
        ((ch.qos.logback.core.pattern.PatternLayoutBase) patternLayout).setPattern(text);
        boolean flag = this.outputPatternAsHeader;
        ((ch.qos.logback.core.pattern.PatternLayoutBase) patternLayout).setOutputPatternAsHeader(flag);
        ((ch.qos.logback.core.pattern.PatternLayoutBase) patternLayout).start();
        this.layout = patternLayout;
        super.start();
    }
}
