package ch.qos.logback.core.rolling;

import ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage;
import ch.qos.logback.core.util.FileSize;

public class SizeAndTimeBasedRollingPolicy extends TimeBasedRollingPolicy {
    FileSize maxFileSize;

    public void setMaxFileSize(FileSize maxFileSize) {
        this.maxFileSize = maxFileSize;
    }

    public void start() {
        SizeAndTimeBasedFNATP sizeAndTimeBasedFNATP = new SizeAndTimeBasedFNATP(SizeAndTimeBasedFNATP$Usage.EMBEDDED);
        String text;
        if (this.maxFileSize == null) {
            text = "maxFileSize property is mandatory";
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("Archive files will be limited to [");
            builder.append(this.maxFileSize);
            builder.append("] each.");
            this.addInfo(builder.toString());
            sizeAndTimeBasedFNATP.setMaxFileSize(this.maxFileSize);
            super.timeBasedFileNamingAndTriggeringPolicy = sizeAndTimeBasedFNATP;
            if (this.isUnboundedTotalSizeCap() || super.totalSizeCap.getSize() >= this.maxFileSize.getSize()) {
                super.start();
                return;
            }

            StringBuilder builder2 = new StringBuilder();
            builder2.append("totalSizeCap of [");
            builder2.append(super.totalSizeCap);
            builder2.append("] is smaller than maxFileSize [");
            builder2.append(this.maxFileSize);
            builder2.append("] which is non-sensical");
            text = builder2.toString();
        }

        this.addError(text);
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("c.q.l.core.rolling.SizeAndTimeBasedRollingPolicy@");
        builder.append(this.hashCode());
        return builder.toString();
    }
}
