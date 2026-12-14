package lowered.x5;

/** x5.r */
public final class r {
    /** Lx5/r; */
    public static Object a;
    /** LC3/n; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.x5.r.$allocate();
        ((api.x5.r) o0).$init();
        api.x5.r.a = o0;
        o0 = api.C3.q.a;
        o1 = api.x5.r.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.x5.r.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)[B */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "path";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.x5.r.b;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.x5.r.class;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "/assets";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        o2 = ((api.java.lang.Class) o2).getResourceAsStream(o3);
                        if (o2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        api.kotlin.jvm.internal.p.d(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o3 = api.q7.b.c(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        api.q7.c.a(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o1 = o3;
                    block = 12; continue;
                case 6:
                    o2 = caughtError;
                    block = 11; continue;
                case 7:
                    o3 = caughtError;
                case 8:
                    try {
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    o4 = caughtError;
                case 10:
                    try {
                        api.q7.c.a(o2, o3);
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The error occurred while getting the APK resource as a byte array by the \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = "\' path";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o0).error(arg1, o2);
                case 12:
                    return o1;
            }
        }
    }

    /** b()LC3/n; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.x5.r.b;
        return o0;
    }
}
