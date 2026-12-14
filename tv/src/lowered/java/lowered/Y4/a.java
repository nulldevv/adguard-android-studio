package lowered.Y4;

/** Y4.a */
public final class a {
    public static String a;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;
    public static String g;
    public static String h;
    /** Lk5/P; */
    public static Object i;
    /** Lk5/P; */
    public static Object j;
    /** Lk5/P; */
    public static Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Y4.e.$allocate();
                    ((api.Y4.e) o0).$init();
                    o0 = ((api.Y4.e) o0).d();
                    api.Y4.a.a = o0;
                    o0 = api.Y4.p.$allocate();
                    ((api.Y4.p) o0).$init();
                    o0 = ((api.Y4.p) o0).d();
                    api.Y4.a.b = o0;
                    o0 = api.Y4.u.$allocate();
                    ((api.Y4.u) o0).$init();
                    o0 = ((api.Y4.u) o0).d();
                    api.Y4.a.c = o0;
                    o0 = api.Y4.h.$allocate();
                    ((api.Y4.h) o0).$init();
                    o0 = ((api.Y4.h) o0).d();
                    api.Y4.a.d = o0;
                    o0 = api.Y4.D.$allocate();
                    ((api.Y4.D) o0).$init();
                    o0 = ((api.Y4.D) o0).d();
                    api.Y4.a.e = o0;
                    o0 = api.Y4.F.$allocate();
                    ((api.Y4.F) o0).$init();
                    o0 = ((api.Y4.F) o0).d();
                    api.Y4.a.f = o0;
                    o0 = api.Y4.z.$allocate();
                    ((api.Y4.z) o0).$init();
                    o0 = ((api.Y4.z) o0).d();
                    api.Y4.a.g = o0;
                    o0 = api.Y4.H.$allocate();
                    ((api.Y4.H) o0).$init();
                    o0 = ((api.Y4.H) o0).d();
                    api.Y4.a.h = o0;
                    o0 = api.k5.P.W();
                    api.Y4.a.i = o0;
                    api.Y4.a.j = o0;
                    api.Y4.a.k = o0;
                case 1:
                    try {
                        api.Y4.a.a();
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
        api.Y4.a.b();
        return;
    }

    /** b()V */
    public static void b() throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.Y4.d.e();
                    api.g5.o.b();
                    i0 = 1;
                    api.Y4.e.p(i0);
                    api.Y4.p.o(i0);
                    i1 = api.b5.a.a();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.Y4.h.o(i0);
                    api.Y4.u.p(i0);
                    api.Y4.z.m(i0);
                    api.Y4.D.m(i0);
                    api.Y4.F.m(i0);
                    api.Y4.H.m(i0);
                    return;
            }
        }
    }
}
