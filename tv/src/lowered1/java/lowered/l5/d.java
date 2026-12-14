package lowered.l5;

/** l5.d */
public final class d {
    public static String a;
    public static String b;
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
                    o0 = api.l5.a.$allocate();
                    ((api.l5.a) o0).$init();
                    o0 = ((api.l5.a) o0).d();
                    api.l5.d.a = o0;
                    o0 = api.l5.b.$allocate();
                    ((api.l5.b) o0).$init();
                    o0 = ((api.l5.b) o0).d();
                    api.l5.d.b = o0;
                    o0 = api.k5.P.W();
                    api.l5.d.c = o0;
                    o0 = api.k5.P.W();
                    api.l5.d.d = o0;
                case 1:
                    try {
                        api.l5.d.a();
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
        api.l5.d.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.l5.g.d();
                    i0 = api.b5.a.a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    api.l5.a.p(i0);
                    api.l5.b.p(i0);
                    return;
            }
        }
    }
}
