package T7;

/** addToStdlib.kt */
public final class a {
    public static final java.util.concurrent.ConcurrentHashMap a;

    private a() {}

    static {
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = new java.util.concurrent.ConcurrentHashMap();
        a = concurrentHashMap;
    }

    public static final Void a(String message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        String text = message.toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }

    public static Void b(String text, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return T7.a.a(text);
        }
        return T7.a.a("should not be called");
    }
}
