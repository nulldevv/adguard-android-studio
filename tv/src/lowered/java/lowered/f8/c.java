package lowered.f8;

/** f8.c */
public final class c {
    /** LB6/o; */
    public static Object a;
    /** Lc8/F; */
    public static Object b;
    /** Lc8/F; */
    public static Object c;
    /** Lc8/F; */
    public static Object d;
    /** Lc8/F; */
    public static Object e;
    /** Lc8/F; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.f8.c$a.e;
        api.f8.c.a = o0;
        o0 = api.c8.F.$allocate();
        o1 = "STATE_REG";
        ((api.c8.F) o0).$init(o1);
        api.f8.c.b = o0;
        o0 = api.c8.F.$allocate();
        o1 = "STATE_COMPLETED";
        ((api.c8.F) o0).$init(o1);
        api.f8.c.c = o0;
        o0 = api.c8.F.$allocate();
        o1 = "STATE_CANCELLED";
        ((api.c8.F) o0).$init(o1);
        api.f8.c.d = o0;
        o0 = api.c8.F.$allocate();
        o1 = "NO_RESULT";
        ((api.c8.F) o0).$init(o1);
        api.f8.c.e = o0;
        o0 = api.c8.F.$allocate();
        o1 = "PARAM_CLAUSE_0";
        ((api.c8.F) o0).$init(o1);
        api.f8.c.f = o0;
        return;
    }

    /** a(I)Lf8/d; */
    public static Object a(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 8; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 3;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    oA0 = api.f8.d.ALREADY_SELECTED;
                    block = 9; continue;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected internal result: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    oA0 = ((api.java.lang.Object) oA0).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 6:
                    oA0 = api.f8.d.CANCELLED;
                    block = 9; continue;
                case 7:
                    oA0 = api.f8.d.REREGISTER;
                    block = 9; continue;
                case 8:
                    oA0 = api.f8.d.SUCCESSFUL;
                case 9:
                    return oA0;
            }
        }
    }

    /** b(I)Lf8/d; */
    public static Object b(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.f8.c.a(arg1);
        return oA0;
    }

    /** c()Lc8/F; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.f8.c.e;
        return o0;
    }

    /** d()Lc8/F; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.f8.c.d;
        return o0;
    }

    /** e()Lc8/F; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.f8.c.c;
        return o0;
    }

    /** f()Lc8/F; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.f8.c.b;
        return o0;
    }

    /** g(LX7/l;Lkotlin/jvm/functions/Function1;)Z */
    public static int g(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.f8.c.h(arg1, arg2);
        return iA0;
    }

    /** h(LX7/l;Lkotlin/jvm/functions/Function1;)Z */
    public static int h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m6.E.a;
                    i1 = 0;
                    o1 = null;
                    arg2 = ((api.X7.l) arg1).c(o0, o1, arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    ((api.X7.l) arg1).p(arg2);
                    iA0 = 1;
                    return iA0;
            }
        }
    }
}
