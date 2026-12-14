package ch.qos.logback.core.boolex;

public class EvaluationException extends Exception {
    private static final long serialVersionUID = 1L;

    public EvaluationException(String text) {
        super(text);
    }

    public EvaluationException(String text, Throwable throwable) {
        super(text, throwable);
    }

    public EvaluationException(Throwable throwable) {
        super(throwable);
    }
}
