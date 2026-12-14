package lowered.g5;

/** g5.o */
public final class o {
    public static String a;
    /** Lk5/P; */
    public static Object b;
    /** Lk5/P; */
    public static Object c;
    /** Lk5/P; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g5.k.$allocate();
                    ((api.g5.k) o0).$init();
                    o0 = ((api.g5.k) o0).d();
                    api.g5.o.a = o0;
                    o0 = api.k5.P.W();
                    api.g5.o.b = o0;
                    api.g5.o.c = o0;
                    api.g5.o.d = o0;
                case 1:
                    try {
                        api.g5.o.a();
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
        api.g5.o.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.g5.r.f();
                    api.g5.h.d();
                    i0 = 1;
                    api.g5.k.p(i0);
                    i1 = api.b5.a.a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.g5.c.o(i0);
                    return;
            }
        }
    }
}
