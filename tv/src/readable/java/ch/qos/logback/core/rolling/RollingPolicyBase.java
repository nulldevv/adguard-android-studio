package ch.qos.logback.core.rolling;

import ch.qos.logback.core.FileAppender;
import ch.qos.logback.core.rolling.helper.CompressionMode;
import ch.qos.logback.core.rolling.helper.FileNamePattern;
import ch.qos.logback.core.spi.ContextAwareBase;

public abstract class RollingPolicyBase extends ContextAwareBase implements RollingPolicy {
    protected CompressionMode compressionMode = CompressionMode.NONE;
    FileNamePattern fileNamePattern;
    protected String fileNamePatternStr;
    private FileAppender parent;
    private boolean started;
    FileNamePattern zipEntryFileNamePattern;

    public void determineCompressionMode() {
        CompressionMode compressionMode;
        if (this.fileNamePatternStr.endsWith(".gz")) {
            this.addInfo("Will use gz compression");
            compressionMode = CompressionMode.GZ;
        } else if (this.fileNamePatternStr.endsWith(".zip")) {
            this.addInfo("Will use zip compression");
            compressionMode = CompressionMode.ZIP;
        } else {
            this.addInfo("No compression will be used");
            compressionMode = CompressionMode.NONE;
        }

        this.compressionMode = compressionMode;
    }

    public CompressionMode getCompressionMode() {
        return this.compressionMode;
    }

    public String getFileNamePattern() {
        return this.fileNamePatternStr;
    }

    public String getParentsRawFileProperty() {
        return this.parent.rawFileProperty();
    }

    public boolean isParentPrudent() {
        return this.parent.isPrudent();
    }

    public boolean isStarted() {
        return this.started;
    }

    public void setFileNamePattern(String fileNamePatternStr) {
        this.fileNamePatternStr = fileNamePatternStr;
    }

    public void setParent(FileAppender parent) {
        this.parent = parent;
    }

    public void start() {
        this.started = true;
    }

    public void stop() {
        this.started = false;
    }
}
