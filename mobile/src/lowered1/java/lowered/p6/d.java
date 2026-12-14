package lowered.p6;

/** p6.d */
public final class d {
    public static String a;
    public static String b;
    /** Lo6/P; */
    public static Object c;
    /** Lo6/P; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.p6.a.$allocate();
                    ((api.p6.a) o0).$init();
                    o0 = ((api.p6.a) o0).d();
                    api.p6.d.a = o0;
                    o0 = api.p6.b.$allocate();
                    ((api.p6.b) o0).$init();
                    o0 = ((api.p6.b) o0).d();
                    api.p6.d.b = o0;
                    o0 = api.o6.P.W();
                    api.p6.d.c = o0;
                    o0 = api.o6.P.W();
                    api.p6.d.d = o0;
                case 1:
                    try {
                        api.p6.d.a();
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.ExceptionInInitializerError.$allocate();
                    ((api.java.lang.ExceptionInInitializerError) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** a()V */
    public static void a() throws Throwable {
        api.p6.d.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.p6.g.d();
                    i0 = api.f6.a.a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    api.p6.a.p(i0);
                    api.p6.b.p(i0);
                    return;
            }
        }
    }
}
