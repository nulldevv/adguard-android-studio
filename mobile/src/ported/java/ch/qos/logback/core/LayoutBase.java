package ch.qos.logback.core;

public abstract class LayoutBase extends ch.qos.logback.core.spi.ContextAwareBase implements ch.qos.logback.core.Layout {
    String fileFooter;
    String fileHeader;
    String presentationFooter;
    String presentationHeader;
    protected boolean started;

    public LayoutBase() {
        super();
    }

    public String getContentType() {
        return "text/plain";
    }

    public ch.qos.logback.core.Context getContext() {
        return this.context;
    }

    public String getFileFooter() {
        return this.fileFooter;
    }

    public String getFileHeader() {
        return this.fileHeader;
    }

    public String getPresentationFooter() {
        return this.presentationFooter;
    }

    public String getPresentationHeader() {
        return this.presentationHeader;
    }

    public boolean isStarted() {
        return this.started;
    }

    public void setContext(ch.qos.logback.core.Context context) {
        this.context = context;
    }

    public void setFileFooter(String text) {
        this.fileFooter = text;
    }

    public void setFileHeader(String text) {
        this.fileHeader = text;
    }

    public void setPresentationFooter(String text) {
        this.presentationFooter = text;
    }

    public void setPresentationHeader(String text) {
        this.presentationHeader = text;
    }

    public void start() {
        this.started = true;
    }

    public void stop() {
        this.started = false;
    }
}
