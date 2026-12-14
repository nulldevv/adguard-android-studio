package lowered.h6;

/** h6.b */
public final class b {
    public static String a;
    /** Lo6/P; */
    public static Object b;
    /** Lo6/P; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h6.a.$allocate();
                    ((api.h6.a) o0).$init();
                    o0 = ((api.h6.a) o0).d();
                    api.h6.b.a = o0;
                    o0 = api.o6.P.W();
                    api.h6.b.b = o0;
                    o0 = api.o6.P.W();
                    api.h6.b.c = o0;
                case 1:
                    try {
                        api.h6.b.a();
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
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.h6.c.e();
                    i0 = api.f6.a.a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    api.h6.a.m(i0);
                    return;
            }
        }
    }
}
