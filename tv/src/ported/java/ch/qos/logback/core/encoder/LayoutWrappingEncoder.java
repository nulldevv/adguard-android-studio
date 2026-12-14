package ch.qos.logback.core.encoder;

public class LayoutWrappingEncoder extends ch.qos.logback.core.encoder.EncoderBase {
    private java.nio.charset.Charset charset;
    Boolean immediateFlush;
    protected ch.qos.logback.core.Layout layout;
    ch.qos.logback.core.Appender parent;

    public LayoutWrappingEncoder() {
        super();
        this.immediateFlush = null;
    }

    private void appendIfNotNull(StringBuilder stringBuilder, String text) {
        if (text == null) {
            return;
        }
        stringBuilder.append(text);
    }

    private byte[] convertToBytes(String text) {
        java.nio.charset.Charset charset2 = this.charset;
        if (charset2 != null) {
            return text.getBytes(charset2);
        }
        return text.getBytes();
    }

    public byte[] encode(Object object) {
        ch.qos.logback.core.Layout layout2 = this.layout;
        String text = layout2.doLayout(object);
        return this.convertToBytes(text);
    }

    public byte[] footerBytes() {
        ch.qos.logback.core.Layout layout2 = this.layout;
        if (layout2 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            ch.qos.logback.core.Layout layout3 = this.layout;
            String text = layout3.getPresentationFooter();
            this.appendIfNotNull(stringBuilder, text);
            ch.qos.logback.core.Layout layout4 = this.layout;
            String text2 = layout4.getFileFooter();
            this.appendIfNotNull(stringBuilder, text2);
            String text3 = stringBuilder.toString();
            return this.convertToBytes(text3);
        }
        return null;
    }

    public java.nio.charset.Charset getCharset() {
        return this.charset;
    }

    public ch.qos.logback.core.Layout getLayout() {
        return this.layout;
    }

    public byte[] headerBytes() {
        ch.qos.logback.core.Layout layout2 = this.layout;
        if (layout2 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            ch.qos.logback.core.Layout layout3 = this.layout;
            String text = layout3.getFileHeader();
            this.appendIfNotNull(stringBuilder, text);
            ch.qos.logback.core.Layout layout4 = this.layout;
            String text2 = layout4.getPresentationHeader();
            this.appendIfNotNull(stringBuilder, text2);
            int value = stringBuilder.length();
            if (value <= 0) {
                String text3 = stringBuilder.toString();
                return this.convertToBytes(text3);
            }
            String text4 = ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
            stringBuilder.append(text4);
            String text5 = stringBuilder.toString();
            return this.convertToBytes(text5);
        }
        return null;
    }

    public boolean isStarted() {
        return false;
    }

    public void setCharset(java.nio.charset.Charset charset) {
        this.charset = charset;
    }

    public void setImmediateFlush(boolean flag) {
        this.addWarn("As of version 1.2.0 \"immediateFlush\" property should be set within the enclosing Appender.");
        this.addWarn("Please move \"immediateFlush\" property into the enclosing appender.");
        Boolean item = Boolean.valueOf(flag);
        this.immediateFlush = item;
    }

    public void setLayout(ch.qos.logback.core.Layout layout) {
        this.layout = layout;
    }

    public void setParent(ch.qos.logback.core.Appender appender) {
        this.parent = appender;
    }

    public void start() {
        Boolean item = this.immediateFlush;
        if (item == null) {
            this.started = true;
            return;
        }
        ch.qos.logback.core.Appender appender = this.parent;
        boolean flag = appender instanceof ch.qos.logback.core.OutputStreamAppender;
        if (!flag) {
            this.addError("Could not set the \"immediateFlush\" property of the enclosing appender.");
            this.started = true;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Setting the \"immediateFlush\" property of the enclosing appender to ");
        Boolean item2 = this.immediateFlush;
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        this.addWarn(text);
        ch.qos.logback.core.Appender appender2 = this.parent;
        ch.qos.logback.core.OutputStreamAppender outputStreamAppender = (ch.qos.logback.core.OutputStreamAppender) appender2;
        Boolean item3 = this.immediateFlush;
        boolean flag2 = item3.booleanValue();
        outputStreamAppender.setImmediateFlush(flag2);
        this.started = true;
    }

    public void stop() {
        this.started = false;
    }
}
