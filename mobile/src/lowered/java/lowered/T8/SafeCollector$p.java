package lowered.T8;

/** SafeCollector.kt (T8.p) */
public final class SafeCollector$p {
    /** LS8/f; */
    public Object collector;
    /** Lj7/g; */
    public Object collectContext;
    public int collectContextSize;
    /** Lj7/g; */
    public Object lastEmissionContext;
    /** Lj7/d; */
    public Object completion;

    /** <init>(LS8/f;Lj7/g;)V */
    public static void initialize(Object self, Object collector, Object collectContext) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = api.T8.SafeCollector$n.e;
        o1 = api.j7.CoroutineContextImpl$h.e;
        ((api.l7.ContinuationImpl$d) self).$init(o0, o1);
        ((api.T8.SafeCollector$p) self).collector = collector;
        ((api.T8.SafeCollector$p) self).collectContext = collectContext;
        iA1 = 0;
        collector = null;
        collector = api.java.lang.Integer.valueOf(iA1);
        o0 = api.T8.SafeCollector$a$p$a.e;
        collector = ((api.j7.CoroutineContext) collectContext).fold(collector, o0);
        collector = bridge.Runtime.cast(collector, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) collector).intValue();
        ((api.T8.SafeCollector$p) self).collectContextSize = iA1;
        return;
    }

    /** b(Lj7/g;Lj7/g;Ljava/lang/Object;)V */
    public static void b(Object self, Object currentContext, Object previousContext, Object value) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (previousContext instanceof api.T8.SafeCollector$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    previousContext = bridge.Runtime.cast(previousContext, api.T8.SafeCollector$j.class);
                    ((api.T8.SafeCollector$p) self).f(previousContext, value);
                case 2:
                    api.T8.SafeCollector$r.a(self, currentContext);
                    return;
            }
        }
    }

    /** c(Lj7/d;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object c(Object self, Object uCont, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j7.Continuation$d) uCont).getContext();
                    api.P8.r0.f(o0);
                    o1 = ((api.T8.SafeCollector$p) self).lastEmissionContext;
                    if (o1 == o0) { block = 2; continue; }
                case 1:
                    ((api.T8.SafeCollector$p) self).b(o0, o1, value);
                    ((api.T8.SafeCollector$p) self).lastEmissionContext = o0;
                case 2:
                    ((api.T8.SafeCollector$p) self).completion = uCont;
                    uCont = api.T8.SafeCollector$q.a();
                    o0 = ((api.T8.SafeCollector$p) self).collector;
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>";
                    api.kotlin.jvm.internal.Intrinsics.e(self, o1);
                    uCont = ((api.t7.Functions$o) uCont).invoke(o0, value, self);
                    value = api.k7.b.d();
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(uCont, value);
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    value = null;
                    ((api.T8.SafeCollector$p) self).completion = value;
                case 4:
                    return uCont;
            }
        }
    }

    /** emit(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object; */
    public static Object emit(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.T8.SafeCollector$p) self).c(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    o0 = api.k7.b.d();
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    api.l7.DebugProbes.c(arg2);
                case 3:
                    arg2 = api.k7.b.d();
                    if (arg1 != arg2) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.e7.Unit.a;
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    o0 = api.T8.SafeCollector$j.$allocate();
                    arg2 = ((api.j7.Continuation$d) arg2).getContext();
                    ((api.T8.SafeCollector$j) o0).$init(arg1, arg2);
                    ((api.T8.SafeCollector$p) self).lastEmissionContext = o0;
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(LT8/j;Ljava/lang/Object;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "\n            Flow exception transparency is violated:\n                Previous \'emit\' call has thrown exception ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        arg1 = ((api.T8.SafeCollector$j) arg1).e;
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        arg1 = ", but then emission attempt of value \'";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        ((api.java.lang.StringBuilder) o1).append$2(arg2);
        arg1 = "\' has been detected.\n                Emissions from \'catch\' blocks are prohibited in order to avoid unspecified behaviour, \'Flow.catch\' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        arg1 = api.N8.o.g(arg1);
        arg1 = ((api.java.lang.Object) arg1).$toString();
        ((api.java.lang.IllegalStateException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** getCallerFrame()Ll7/e; */
    public static Object getCallerFrame(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T8.SafeCollector$p) self).completion;
                    i1 = (o0 instanceof api.l7.CoroutineStackFrame ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.l7.CoroutineStackFrame.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getContext()Lj7/g; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T8.SafeCollector$p) self).lastEmissionContext;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j7.CoroutineContextImpl$h.e;
                case 2:
                    return o0;
            }
        }
    }

    /** getStackTraceElement()Ljava/lang/StackTraceElement; */
    public static Object getStackTraceElement(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e7.Result$o.b(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.T8.SafeCollector$j.$allocate();
                    o2 = ((api.T8.SafeCollector$p) self).getContext();
                    ((api.T8.SafeCollector$j) o1).$init(o0, o2);
                    ((api.T8.SafeCollector$p) self).lastEmissionContext = o1;
                case 2:
                    o0 = ((api.T8.SafeCollector$p) self).completion;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.j7.Continuation$d) o0).resumeWith(arg1);
                case 4:
                    arg1 = api.k7.b.d();
                    return arg1;
            }
        }
    }

    /** releaseIntercepted()V */
    public static void releaseIntercepted(Object self) throws Throwable {
        ((api.l7.ContinuationImpl$d) self).releaseIntercepted();
        return;
    }
}
