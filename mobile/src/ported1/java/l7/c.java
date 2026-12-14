package l7;

/** ContinuationImpl.kt */
public final class c implements j7.d {
    public static final l7.c e;

    static {
        l7.c item = new l7.c();
        e = item;
    }

    public c() {}

    public j7.g getContext() {
        String text = "This continuation is already complete".toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }

    public void resumeWith(Object object) {
        String text = "This continuation is already complete".toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
