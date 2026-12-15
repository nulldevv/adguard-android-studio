package lowered.X8;

/** Select.kt (X8.c) */
public final class Select$c {
    /** Lt7/o; */
    public static Object DUMMY_PROCESS_RESULT_FUNCTION;
    /** LU8/F; */
    public static Object STATE_REG;
    /** LU8/F; */
    public static Object STATE_COMPLETED;
    /** LU8/F; */
    public static Object STATE_CANCELLED;
    /** LU8/F; */
    public static Object NO_RESULT;
    /** LU8/F; */
    public static Object PARAM_CLAUSE_0;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.X8.Select$a$c$a.e;
        api.X8.Select$c.DUMMY_PROCESS_RESULT_FUNCTION = o0;
        o0 = api.U8.Symbol.$allocate();
        o1 = "STATE_REG";
        ((api.U8.Symbol) o0).$init(o1);
        api.X8.Select$c.STATE_REG = o0;
        o0 = api.U8.Symbol.$allocate();
        o1 = "STATE_COMPLETED";
        ((api.U8.Symbol) o0).$init(o1);
        api.X8.Select$c.STATE_COMPLETED = o0;
        o0 = api.U8.Symbol.$allocate();
        o1 = "STATE_CANCELLED";
        ((api.U8.Symbol) o0).$init(o1);
        api.X8.Select$c.STATE_CANCELLED = o0;
        o0 = api.U8.Symbol.$allocate();
        o1 = "NO_RESULT";
        ((api.U8.Symbol) o0).$init(o1);
        api.X8.Select$c.NO_RESULT = o0;
        o0 = api.U8.Symbol.$allocate();
        o1 = "PARAM_CLAUSE_0";
        ((api.U8.Symbol) o0).$init(o1);
        api.X8.Select$c.PARAM_CLAUSE_0 = o0;
        return;
    }

    /** a(I)LX8/d; */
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
                    oA0 = api.X8.Select$d.ALREADY_SELECTED;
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
                    oA0 = api.X8.Select$d.CANCELLED;
                    block = 9; continue;
                case 7:
                    oA0 = api.X8.Select$d.REREGISTER;
                    block = 9; continue;
                case 8:
                    oA0 = api.X8.Select$d.SUCCESSFUL;
                case 9:
                    return oA0;
            }
        }
    }

    /** b(I)LX8/d; */
    public static Object b(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.X8.Select$c.a(arg1);
        return oA0;
    }

    /** c()LU8/F; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.X8.Select$c.NO_RESULT;
        return o0;
    }

    /** d()LU8/F; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.X8.Select$c.STATE_CANCELLED;
        return o0;
    }

    /** e()LU8/F; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.X8.Select$c.STATE_COMPLETED;
        return o0;
    }

    /** f()LU8/F; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.X8.Select$c.STATE_REG;
        return o0;
    }

    /** g(LP8/l;Lkotlin/jvm/functions/Function1;)Z */
    public static int g(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.X8.Select$c.h(arg1, arg2);
        return iA0;
    }

    /** h(LP8/l;Lkotlin/jvm/functions/Function1;)Z */
    public static int h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e7.Unit.a;
                    i1 = 0;
                    o1 = null;
                    arg2 = ((api.P8.CancellableContinuation$l) arg1).e(o0, o1, arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    ((api.P8.CancellableContinuation$l) arg1).o(arg2);
                    iA0 = 1;
                    return iA0;
            }
        }
    }
}
