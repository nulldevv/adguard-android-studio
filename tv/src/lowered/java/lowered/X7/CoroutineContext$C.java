package lowered.X7;

/** CoroutineContext.kt (X7.C) */
public final class CoroutineContext$C {

    /** a(Lr6/g;Lr6/g;Z)Lr6/g; */
    public static Object a(Object originalContext, Object appendContext, int isNewCoroutine) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.X7.CoroutineContext$C.c(originalContext);
                    i1 = api.X7.CoroutineContext$C.c(appendContext);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    originalContext = ((api.r6.CoroutineContext) originalContext).plus(appendContext);
                    return originalContext;
                case 3:
                    o0 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o0).$init();
                    ((api.kotlin.jvm.internal.Ref$F) o0).e = appendContext;
                    appendContext = api.r6.CoroutineContextImpl$h.e;
                    o2 = api.X7.CoroutineContext$b.$allocate();
                    ((api.X7.CoroutineContext$b) o2).$init(o0, isNewCoroutine);
                    originalContext = ((api.r6.CoroutineContext) originalContext).fold(appendContext, o2);
                    originalContext = bridge.Runtime.cast(originalContext, api.r6.CoroutineContext.class);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                    oA2 = bridge.Runtime.cast(oA2, api.r6.CoroutineContext.class);
                    o1 = api.X7.CoroutineContext$a.e;
                    appendContext = ((api.r6.CoroutineContext) oA2).fold(appendContext, o1);
                    ((api.kotlin.jvm.internal.Ref$F) o0).e = appendContext;
                case 5:
                    appendContext = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                    appendContext = bridge.Runtime.cast(appendContext, api.r6.CoroutineContext.class);
                    originalContext = ((api.r6.CoroutineContext) originalContext).plus(appendContext);
                    return originalContext;
            }
        }
    }

    /** b(Lr6/g;)Ljava/lang/String; */
    public static Object getCoroutineName(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = 0;
        arg1 = null;
        return arg1;
    }

    /** c(Lr6/g;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.X7.CoroutineContext$c.e;
        arg1 = ((api.r6.CoroutineContext) arg1).fold(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA0;
    }

    /** d(LX7/G;Lr6/g;)Lr6/g; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.X7.CoroutineScope$G) arg1).getCoroutineContext();
                    i0 = 1;
                    arg1 = api.X7.CoroutineContext$C.a(arg1, arg2, i0);
                    arg2 = api.X7.Dispatchers.a();
                    if (arg1 == arg2) { block = 3; continue; }
                case 1:
                    arg2 = api.r6.ContinuationInterceptor.h;
                    arg2 = ((api.r6.CoroutineContext) arg1).get(arg2);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = api.X7.Dispatchers.a();
                    arg1 = ((api.r6.CoroutineContext) arg1).plus(arg2);
                case 3:
                    return arg1;
            }
        }
    }

    /** e(Lr6/g;Lr6/g;)Lr6/g; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.X7.CoroutineContext$C.c(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.r6.CoroutineContext) arg1).plus(arg2);
                    return arg1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.X7.CoroutineContext$C.a(arg1, arg2, i0);
                    return arg1;
            }
        }
    }

    /** f(Lt6/e;)LX7/K0; */
    public static Object f(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.Builders$O ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.t6.CoroutineStackFrame) arg1).getCallerFrame();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = (arg1 instanceof api.X7.CoroutineContext$K0 ? 1 : 0);
                    if (i0 == 0) { block = 0; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineContext$K0.class);
                    return arg1;
            }
        }
    }

    /** g(Lr6/d;Lr6/g;Ljava/lang/Object;)LX7/K0; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.t6.CoroutineStackFrame ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.X7.CoroutineContext$L0.e;
                    o0 = ((api.r6.CoroutineContext) arg2).get(o0);
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.t6.CoroutineStackFrame.class);
                    arg1 = api.X7.CoroutineContext$C.f(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.X7.CoroutineContext$K0) arg1).K0(arg2, arg3);
                case 5:
                    return arg1;
                case 6:
                    return o1;
            }
        }
    }
}
