package lowered.N0;

/** N0.k$g */
public final class k$g {
    /** LN0/k$g; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.N0.k$g.$allocate();
        ((api.N0.k$g) o0).$init();
        api.N0.k$g.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(LN0/k$g;Ljava/lang/String;)Ljava/util/Date; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N0.k$g) arg1).d(arg2);
        return arg1;
    }

    /** d(Ljava/lang/String;)Ljava/util/Date; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.text.SimpleDateFormat.$allocate();
                        o1 = "yyyy-MM-dd\'T\'HH:mm:ssZ";
                        o2 = api.java.util.Locale.US;
                        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
                        arg1 = ((api.java.text.DateFormat) o0).parse(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.N0.k$g) self).c(arg1);
        return arg1;
    }

    /** c(Lc4/a;)LN0/k; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.c4.a) arg1).i();
                    if (o0 == null) { block = 20; continue; }
                case 1:
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    switch (i1) {
                        case -284840886: block = 16; continue;
                        case 32336558: block = 13; continue;
                        case 32618254: block = 9; continue;
                        case 1015366420: block = 5; continue;
                    }
                case 4:
                    block = 17; continue;
                case 5:
                    o1 = "cachedTrial";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    o1 = api.N0.k$g$a.e;
                    arg1 = ((api.c4.a) arg1).k(o0, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.N0.k$f.class);
                    if (arg1 != null) { block = 19; continue; }
                case 8:
                    arg1 = api.N0.k$f.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.N0.k$f) arg1).$init(o0);
                    block = 19; continue;
                case 9:
                    o1 = "cachedPaid";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    block = 17; continue;
                case 11:
                    o1 = api.N0.k$g$b.e;
                    arg1 = ((api.c4.a) arg1).k(o0, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.N0.k$e.class);
                    if (arg1 != null) { block = 19; continue; }
                case 12:
                    arg1 = api.N0.k$e.$allocate();
                    o0 = "";
                    ((api.N0.k$e) arg1).$init(o0);
                    block = 19; continue;
                case 13:
                    arg1 = "cachedFree";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    arg1 = api.N0.k$d.e;
                    block = 19; continue;
                case 16:
                    arg1 = "unknown";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    arg1 = api.N0.k$t.e;
                    block = 19; continue;
                case 18:
                    arg1 = api.N0.k$t.e;
                case 19:
                    return arg1;
                case 20:
                    arg1 = api.N0.k$t.e;
                    return arg1;
            }
        }
    }
}
