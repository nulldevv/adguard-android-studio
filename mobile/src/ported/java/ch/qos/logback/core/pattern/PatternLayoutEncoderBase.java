package ch.qos.logback.core.pattern;

public class PatternLayoutEncoderBase extends ch.qos.logback.core.encoder.LayoutWrappingEncoder {
    protected boolean outputPatternAsHeader;
    String pattern;

    public PatternLayoutEncoderBase() {
        super();
        this.outputPatternAsHeader = false;
    }

    public String getPattern() {
        return this.pattern;
    }

    public boolean isOutputPatternAsHeader() {
        return this.outputPatternAsHeader;
    }

    public boolean isOutputPatternAsPresentationHeader() {
        return this.outputPatternAsHeader;
    }

    public void setLayout(ch.qos.logback.core.Layout layout) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("one cannot set the layout of ");
        Class type = this.getClass();
        String text = type.getName();
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text2);
        throw unsupportedOperationException;
    }

    public void setOutputPatternAsHeader(boolean flag) {
        this.outputPatternAsHeader = flag;
    }

    public void setOutputPatternAsPresentationHeader(boolean flag) {
        this.addWarn("[outputPatternAsPresentationHeader] property is deprecated. Please use [outputPatternAsHeader] option instead.");
        this.outputPatternAsHeader = flag;
    }

    public void setPattern(String text) {
        this.pattern = text;
    }
}
