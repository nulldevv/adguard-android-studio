package ch.qos.logback.core.rolling;

public class RolloverFailure extends ch.qos.logback.core.LogbackException {
    private static final long serialVersionUID = -4407533730831239458L;

    public RolloverFailure(String text) {
        super(text);
    }

    public RolloverFailure(String text, Throwable throwable) {
        super(text, throwable);
    }
}
