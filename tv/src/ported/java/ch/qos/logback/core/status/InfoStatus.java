package ch.qos.logback.core.status;

public class InfoStatus extends ch.qos.logback.core.status.StatusBase {
    public InfoStatus(String text, Object object) {
        super(0, text, object);
    }

    public InfoStatus(String text, Object object, Throwable throwable) {
        super(0, text, object, throwable);
    }
}
