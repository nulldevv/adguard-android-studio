package j7;

/** CoroutineContextImpl.kt */
public final class h implements j7.g, java.io.Serializable {
    public static final j7.h e;

    static {
        j7.h item = new j7.h();
        e = item;
    }

    public h() {}

    public Object fold(Object object, kotlin.jvm.functions.Function2 operation) {
        kotlin.jvm.internal.p.g((Object) operation, "operation");
        return object;
    }

    public j7.g$b get(j7.g$c key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    public j7.g minusKey(j7.g$c key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        return this;
    }

    public j7.g plus(j7.g context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        return context;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
