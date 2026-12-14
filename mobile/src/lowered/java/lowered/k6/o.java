package lowered.k6;

/** k6.o */
public final class o {
    public static String a;
    /** Lo6/P; */
    public static Object b;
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
                    o0 = api.k6.k.$allocate();
                    ((api.k6.k) o0).$init();
                    o0 = ((api.k6.k) o0).d();
                    api.k6.o.a = o0;
                    o0 = api.o6.P.W();
                    api.k6.o.b = o0;
                    api.k6.o.c = o0;
                    api.k6.o.d = o0;
                case 1:
                    try {
                        api.k6.o.a();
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
        api.k6.o.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.k6.r.f();
                    api.k6.h.d();
                    i0 = 1;
                    api.k6.k.p(i0);
                    i1 = api.f6.a.a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.k6.c.o(i0);
                    return;
            }
        }
    }
}
