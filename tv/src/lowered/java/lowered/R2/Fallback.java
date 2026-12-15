package lowered.R2;

/** Fallback.kt (R2.a) */
public final class Fallback {
    /** LR2/a$a; */
    public static Object b;
    /** LF2/n; */
    public static Object c;
    /** LR2/a; */
    public static volatile Object d;
    /** Ljava/util/Map; */
    public Object cache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.R2.Fallback$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.R2.Fallback$a) o0).$init(o1);
        api.R2.Fallback.b = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.R2.Fallback.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.R2.Fallback.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.R2.Fallback) self).cache = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.R2.Fallback) self).$init();
        return;
    }

    /** a()LR2/a; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.R2.Fallback.d;
        return o0;
    }

    /** b(LR2/a;)V */
    public static void b(Object arg1) throws Throwable {
        api.R2.Fallback.d = arg1;
        return;
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\"";
                    i1 = 16;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o1 = ((api.R2.Fallback) self).e(arg1, i1);
                        if (o1 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = 1;
                        o1 = ((api.x8.Message) o1).f(i3);
                        if (o1 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i3 = 0;
                        o3 = null;
                        o1 = ((Object[]) o1)[i3];
                        if (o1 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.x8.Record) o1).w();
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (o1 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o0 = api.A2.CharSequenceExtensions.f(o1, o0, o0);
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = "https://";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    return arg1;
                case 10:
                    return o2;
                case 11:
                    o1 = api.R2.Fallback.c;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to resolve fallback host with ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).warn(arg1, o0);
                    return o2;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object self, Object host) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.f(host, o0);
                    o0 = ((api.R2.Fallback) self).cache;
                    o0 = ((api.java.util.Map) o0).get(host);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.R2.Fallback) self).c(host);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.R2.Fallback) self).cache;
                    ((api.java.util.Map) o1).put(host, o0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** e(Ljava/lang/String;I)Lx8/X; */
    public static Object e(Object self, Object name, int reqType) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.x8.SimpleResolver.$allocate();
        o1 = "8.8.8.8";
        ((api.x8.SimpleResolver) o0).$init(o1);
        i1 = 4;
        ((api.x8.SimpleResolver) o0).a(i1);
        o1 = api.x8.Name.$allocate();
        ((api.x8.Name) o1).$init(name);
        iA1 = 1;
        name = api.x8.Record.t(o1, reqType, iA1);
        name = api.x8.Message.k(name);
        name = ((api.x8.SimpleResolver) o0).b(name);
        return name;
    }
}
