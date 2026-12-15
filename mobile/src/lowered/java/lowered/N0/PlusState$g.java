package lowered.N0;

/** PlusState.kt (N0.k$g) */
public final class PlusState$g {
    /** LN0/k$g; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.N0.PlusState$g.$allocate();
        ((api.N0.PlusState$g) o0).$init();
        api.N0.PlusState$g.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(LN0/k$g;Ljava/lang/String;)Ljava/util/Date; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N0.PlusState$g) arg1).d(arg2);
        return arg1;
    }

    /** d(Ljava/lang/String;)Ljava/util/Date; */
    public static Object d(Object self, Object isoDate) throws Throwable {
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
                        isoDate = ((api.java.text.DateFormat) o0).parse(isoDate);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    isoDate = null;
                case 3:
                    return isoDate;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.N0.PlusState$g) self).c(arg1);
        return arg1;
    }

    /** c(Lc4/a;)LN0/k; */
    public static Object c(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = ((api.c4.DeserializedJsonView) view).i();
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
                    o1 = api.N0.PlusState$g$a.e;
                    view = ((api.c4.DeserializedJsonView) view).k(o0, o1);
                    view = bridge.Runtime.cast(view, api.N0.PlusState$f.class);
                    if (view != null) { block = 19; continue; }
                case 8:
                    view = api.N0.PlusState$f.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.N0.PlusState$f) view).$init(o0);
                    block = 19; continue;
                case 9:
                    o1 = "cachedPaid";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    block = 17; continue;
                case 11:
                    o1 = api.N0.PlusState$g$b.e;
                    view = ((api.c4.DeserializedJsonView) view).k(o0, o1);
                    view = bridge.Runtime.cast(view, api.N0.PlusState$e.class);
                    if (view != null) { block = 19; continue; }
                case 12:
                    view = api.N0.PlusState$e.$allocate();
                    o0 = "";
                    ((api.N0.PlusState$e) view).$init(o0);
                    block = 19; continue;
                case 13:
                    view = "cachedFree";
                    iA1 = ((api.java.lang.String) o0).$equals(view);
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    view = api.N0.PlusState$d.e;
                    block = 19; continue;
                case 16:
                    view = "unknown";
                    iA1 = ((api.java.lang.String) o0).$equals(view);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    view = api.N0.PlusState$t.e;
                    block = 19; continue;
                case 18:
                    view = api.N0.PlusState$t.e;
                case 19:
                    return view;
                case 20:
                    view = api.N0.PlusState$t.e;
                    return view;
            }
        }
    }
}
