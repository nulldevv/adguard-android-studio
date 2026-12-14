package androidx.work;

/** Operation.java */
public final class Operation$State$FAILURE extends androidx.work.Operation$State {
    private final Throwable mThrowable;

    public Operation$State$FAILURE(Throwable throwable) {
        super();
        this.mThrowable = throwable;
    }

    public Throwable getThrowable() {
        return this.mThrowable;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FAILURE (");
        Throwable throwable = this.mThrowable;
        String text = throwable.getMessage();
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
