package lowered.f8;

/** Select.kt (f8.c) */
public final class Select$c {
    /** LB6/o; */
    public static Object DUMMY_PROCESS_RESULT_FUNCTION;
    /** Lc8/F; */
    public static Object STATE_REG;
    /** Lc8/F; */
    public static Object STATE_COMPLETED;
    /** Lc8/F; */
    public static Object STATE_CANCELLED;
    /** Lc8/F; */
    public static Object NO_RESULT;
    /** Lc8/F; */
    public static Object PARAM_CLAUSE_0;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.f8.Select$a$c$a.e;
        api.f8.Select$c.DUMMY_PROCESS_RESULT_FUNCTION = o0;
        o0 = api.c8.Symbol.$allocate();
        o1 = "STATE_REG";
        ((api.c8.Symbol) o0).$init(o1);
        api.f8.Select$c.STATE_REG = o0;
        o0 = api.c8.Symbol.$allocate();
        o1 = "STATE_COMPLETED";
        ((api.c8.Symbol) o0).$init(o1);
        api.f8.Select$c.STATE_COMPLETED = o0;
        o0 = api.c8.Symbol.$allocate();
        o1 = "STATE_CANCELLED";
        ((api.c8.Symbol) o0).$init(o1);
        api.f8.Select$c.STATE_CANCELLED = o0;
        o0 = api.c8.Symbol.$allocate();
        o1 = "NO_RESULT";
        ((api.c8.Symbol) o0).$init(o1);
        api.f8.Select$c.NO_RESULT = o0;
        o0 = api.c8.Symbol.$allocate();
        o1 = "PARAM_CLAUSE_0";
        ((api.c8.Symbol) o0).$init(o1);
        api.f8.Select$c.PARAM_CLAUSE_0 = o0;
        return;
    }

    /** a(I)Lf8/d; */
    public static Object a(int trySelectInternalResult) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (trySelectInternalResult == 0) { block = 8; continue; }
                case 1:
                    i0 = 1;
                    if (trySelectInternalResult == i0) { block = 7; continue; }
                case 2:
                    i0 = 2;
                    if (trySelectInternalResult == i0) { block = 6; continue; }
                case 3:
                    i0 = 3;
                    if (trySelectInternalResult != i0) { block = 5; continue; }
                case 4:
                    oA0 = api.f8.Select$d.ALREADY_SELECTED;
                    block = 9; continue;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected internal result: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(trySelectInternalResult);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    oA0 = ((api.java.lang.Object) oA0).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 6:
                    oA0 = api.f8.Select$d.CANCELLED;
                    block = 9; continue;
                case 7:
                    oA0 = api.f8.Select$d.REREGISTER;
                    block = 9; continue;
                case 8:
                    oA0 = api.f8.Select$d.SUCCESSFUL;
                case 9:
                    return oA0;
            }
        }
    }

    /** b(I)Lf8/d; */
    public static Object b(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.f8.Select$c.a(arg1);
        return oA0;
    }

    /** c()Lc8/F; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.f8.Select$c.NO_RESULT;
        return o0;
    }

    /** d()Lc8/F; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.f8.Select$c.STATE_CANCELLED;
        return o0;
    }

    /** e()Lc8/F; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.f8.Select$c.STATE_COMPLETED;
        return o0;
    }

    /** f()Lc8/F; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.f8.Select$c.STATE_REG;
        return o0;
    }

    /** g(LX7/l;Lkotlin/jvm/functions/Function1;)Z */
    public static int g(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.f8.Select$c.h(arg1, arg2);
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
                    o0 = api.m6.Unit.a;
                    i1 = 0;
                    o1 = null;
                    arg2 = ((api.X7.CancellableContinuation$l) arg1).c(o0, o1, arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    ((api.X7.CancellableContinuation$l) arg1).p(arg2);
                    iA0 = 1;
                    return iA0;
            }
        }
    }
}
