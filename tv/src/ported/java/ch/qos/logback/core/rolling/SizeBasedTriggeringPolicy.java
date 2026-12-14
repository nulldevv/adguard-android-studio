package ch.qos.logback.core.rolling;

public class SizeBasedTriggeringPolicy extends ch.qos.logback.core.rolling.TriggeringPolicyBase {
    public static final long DEFAULT_MAX_FILE_SIZE = 10485760L;
    public static final String SEE_SIZE_FORMAT = "http://logback.qos.ch/codes.html#sbtp_size_format";
    private ch.qos.logback.core.util.InvocationGate invocationGate;
    ch.qos.logback.core.util.FileSize maxFileSize;

    public SizeBasedTriggeringPolicy() {
        super();
        ch.qos.logback.core.util.FileSize fileSize = new ch.qos.logback.core.util.FileSize(10485760L);
        this.maxFileSize = fileSize;
        ch.qos.logback.core.util.DefaultInvocationGate defaultInvocationGate = new ch.qos.logback.core.util.DefaultInvocationGate();
        this.invocationGate = defaultInvocationGate;
    }

    public ch.qos.logback.core.util.FileSize getMaxFileSize() {
        return this.maxFileSize;
    }

    public boolean isTriggeringEvent(java.io.File file, Object object) {
        long value = System.currentTimeMillis();
        ch.qos.logback.core.util.InvocationGate invocationGate2 = this.invocationGate;
        boolean flag = invocationGate2.isTooSoon(value);
        if (!flag) {
            long value2 = file.length();
            ch.qos.logback.core.util.FileSize fileSize = this.maxFileSize;
            long value3 = fileSize.getSize();
            int value4 = Long.compare(value2, value3);
            if (value4 < 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    public void setMaxFileSize(ch.qos.logback.core.util.FileSize fileSize) {
        this.maxFileSize = fileSize;
    }
}
