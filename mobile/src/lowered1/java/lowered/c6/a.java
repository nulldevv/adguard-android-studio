package lowered.c6;

/** c6.a */
public final class a {
    public static String a;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;
    public static String g;
    public static String h;
    /** Lo6/P; */
    public static Object i;
    /** Lo6/P; */
    public static Object j;
    /** Lo6/P; */
    public static Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c6.e.$allocate();
                    ((api.c6.e) o0).$init();
                    o0 = ((api.c6.e) o0).d();
                    api.c6.a.a = o0;
                    o0 = api.c6.p.$allocate();
                    ((api.c6.p) o0).$init();
                    o0 = ((api.c6.p) o0).d();
                    api.c6.a.b = o0;
                    o0 = api.c6.u.$allocate();
                    ((api.c6.u) o0).$init();
                    o0 = ((api.c6.u) o0).d();
                    api.c6.a.c = o0;
                    o0 = api.c6.h.$allocate();
                    ((api.c6.h) o0).$init();
                    o0 = ((api.c6.h) o0).d();
                    api.c6.a.d = o0;
                    o0 = api.c6.D.$allocate();
                    ((api.c6.D) o0).$init();
                    o0 = ((api.c6.D) o0).d();
                    api.c6.a.e = o0;
                    o0 = api.c6.F.$allocate();
                    ((api.c6.F) o0).$init();
                    o0 = ((api.c6.F) o0).d();
                    api.c6.a.f = o0;
                    o0 = api.c6.z.$allocate();
                    ((api.c6.z) o0).$init();
                    o0 = ((api.c6.z) o0).d();
                    api.c6.a.g = o0;
                    o0 = api.c6.H.$allocate();
                    ((api.c6.H) o0).$init();
                    o0 = ((api.c6.H) o0).d();
                    api.c6.a.h = o0;
                    o0 = api.o6.P.W();
                    api.c6.a.i = o0;
                    api.c6.a.j = o0;
                    api.c6.a.k = o0;
                case 1:
                    try {
                        api.c6.a.a();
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
        api.c6.a.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.c6.d.e();
                    api.k6.o.b();
                    i0 = 1;
                    api.c6.e.p(i0);
                    api.c6.p.o(i0);
                    i1 = api.f6.a.a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.c6.h.o(i0);
                    api.c6.u.p(i0);
                    api.c6.z.m(i0);
                    api.c6.D.m(i0);
                    api.c6.F.m(i0);
                    api.c6.H.m(i0);
                    return;
            }
        }
    }
}
