package Y3;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/** JsonerNativeLoader.kt */
public final class a {
    public static final a a;
    public static final UnsatisfiedLinkError b;

    static {
        a = new a();
        b = d(a, "jsoner_jni", null, 2, null);
    }

    public static UnsatisfiedLinkError d(a loader, String name, Function1 load, int mask, Object marker) {
        if ((mask & 2) != 0) {
            load = a$a.e;
        }
        return loader.c(name, load);
    }

    public final void a() {
        e("jsoner_jni", b);
    }

    public final UnsatisfiedLinkError b() {
        return b;
    }

    public final UnsatisfiedLinkError c(String name, Function1 load) {
        p.g(name, "name");
        p.g(load, "load");
        try {
            load.invoke(name);
            return null;
        } catch (UnsatisfiedLinkError e) {
            return e;
        }
    }

    public final void e(String name, UnsatisfiedLinkError cause) {
        p.g(name, "name");
        if (cause == null) {
            return;
        }
        UnsatisfiedLinkError failure = new UnsatisfiedLinkError("'" + name + "' is not loaded: " + cause.getMessage());
        failure.initCause(cause);
        throw failure;
    }
}
