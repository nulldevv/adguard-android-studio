package lowered.T8;

/** T8.p */
public final class p {
    /** LS8/f; */
    public Object e;
    /** Lj7/g; */
    public Object i;
    public int j;
    /** Lj7/g; */
    public Object k;
    /** Lj7/d; */
    public Object l;

    /** <init>(LS8/f;Lj7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = api.T8.n.e;
        o1 = api.j7.h.e;
        ((api.l7.d) self).$init(o0, o1);
        ((api.T8.p) self).e = arg1;
        ((api.T8.p) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        arg1 = api.java.lang.Integer.valueOf(iA1);
        o0 = api.T8.p$a.e;
        arg1 = ((api.j7.g) arg2).fold(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        ((api.T8.p) self).j = iA1;
        return;
    }

    /** b(Lj7/g;Lj7/g;Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.T8.j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.T8.j.class);
                    ((api.T8.p) self).f(arg2, arg3);
                case 2:
                    api.T8.r.a(self, arg1);
                    return;
            }
        }
    }

    /** c(Lj7/d;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j7.d) arg1).getContext();
                    api.P8.r0.f(o0);
                    o1 = ((api.T8.p) self).k;
                    if (o1 == o0) { block = 2; continue; }
                case 1:
                    ((api.T8.p) self).b(o0, o1, arg2);
                    ((api.T8.p) self).k = o0;
                case 2:
                    ((api.T8.p) self).l = arg1;
                    arg1 = api.T8.q.a();
                    o0 = ((api.T8.p) self).e;
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o1 = "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>";
                    api.kotlin.jvm.internal.p.e(self, o1);
                    arg1 = ((api.t7.o) arg1).invoke(o0, arg2, self);
                    arg2 = api.k7.b.d();
                    iA2 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    ((api.T8.p) self).l = arg2;
                case 4:
                    return arg1;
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
                        arg1 = ((api.T8.p) self).c(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    o0 = api.k7.b.d();
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    api.l7.h.c(arg2);
                case 3:
                    arg2 = api.k7.b.d();
                    if (arg1 != arg2) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.e7.E.a;
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    o0 = api.T8.j.$allocate();
                    arg2 = ((api.j7.d) arg2).getContext();
                    ((api.T8.j) o0).$init(arg1, arg2);
                    ((api.T8.p) self).k = o0;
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
        arg1 = ((api.T8.j) arg1).e;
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
                    o0 = ((api.T8.p) self).l;
                    i1 = (o0 instanceof api.l7.e ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.l7.e.class);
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
                    o0 = ((api.T8.p) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j7.h.e;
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
                    o0 = api.e7.o.b(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.T8.j.$allocate();
                    o2 = ((api.T8.p) self).getContext();
                    ((api.T8.j) o1).$init(o0, o2);
                    ((api.T8.p) self).k = o1;
                case 2:
                    o0 = ((api.T8.p) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.j7.d) o0).resumeWith(arg1);
                case 4:
                    arg1 = api.k7.b.d();
                    return arg1;
            }
        }
    }

    /** releaseIntercepted()V */
    public static void releaseIntercepted(Object self) throws Throwable {
        ((api.l7.d) self).$parent$releaseIntercepted();
        return;
    }
}
