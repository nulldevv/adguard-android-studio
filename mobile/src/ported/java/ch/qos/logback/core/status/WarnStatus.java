package ch.qos.logback.core.status;

public class WarnStatus extends ch.qos.logback.core.status.StatusBase {
    public WarnStatus(String text, Object object) {
        super(1, text, object);
    }

    public WarnStatus(String text, Object object, Throwable throwable) {
        super(1, text, object, throwable);
    }
}
