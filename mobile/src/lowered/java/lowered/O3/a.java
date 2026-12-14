package lowered.O3;

/** O3.a */
public final class a {
    /** LO3/a$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** LO3/a; */
    public static volatile Object d;
    /** Ljava/util/Map; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.O3.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O3.a$a) o0).$init(o1);
        api.O3.a.b = o0;
        o0 = api.C3.q.a;
        o1 = api.O3.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.O3.a.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.O3.a) self).a = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.O3.a) self).$init();
        return;
    }

    /** a()LO3/a; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.O3.a.d;
        return o0;
    }

    /** b(LO3/a;)V */
    public static void b(Object arg1) throws Throwable {
        api.O3.a.d = arg1;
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
                        o1 = ((api.O3.a) self).e(arg1, i1);
                        if (o1 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = 1;
                        o1 = ((api.u9.X) o1).f(i3);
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
                        o1 = ((api.u9.v0) o1).w();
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
                        o0 = api.x3.e.f(o1, o0, o0);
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
                    o1 = api.O3.a.c;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to resolve fallback host with ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).warn(arg1, o0);
                    return o2;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.O3.a) self).a;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.O3.a) self).c(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.O3.a) self).a;
                    ((api.java.util.Map) o1).put(arg1, o0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** e(Ljava/lang/String;I)Lu9/X; */
    public static Object e(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.u9.L0.$allocate();
        o1 = "8.8.8.8";
        ((api.u9.L0) o0).$init(o1);
        i1 = 4;
        ((api.u9.L0) o0).a(i1);
        o1 = api.u9.j0.$allocate();
        ((api.u9.j0) o1).$init(arg1);
        iA1 = 1;
        arg1 = api.u9.v0.t(o1, arg2, iA1);
        arg1 = api.u9.X.k(arg1);
        arg1 = ((api.u9.L0) o0).d(arg1);
        return arg1;
    }
}
