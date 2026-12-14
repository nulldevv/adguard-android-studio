package t6;

/** ContinuationImpl.kt */
public final class c implements r6.d {
    public static final t6.c e;

    static {
        t6.c item = new t6.c();
        e = item;
    }

    public c() {}

    public r6.g getContext() {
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
