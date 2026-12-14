package r6;

/** CoroutineContextImpl.kt */
public final class h implements r6.g, java.io.Serializable {
    public static final r6.h e;

    static {
        r6.h item = new r6.h();
        e = item;
    }

    public h() {}

    public Object fold(Object object, kotlin.jvm.functions.Function2 operation) {
        kotlin.jvm.internal.p.f((Object) operation, "operation");
        return object;
    }

    public r6.g$b get(r6.g$c key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    public r6.g minusKey(r6.g$c key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        return this;
    }

    public r6.g plus(r6.g context) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        return context;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
