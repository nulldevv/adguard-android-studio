package lowered.b8;

/** b8.p */
public final class p {
    /** La8/f; */
    public Object e;
    /** Lr6/g; */
    public Object i;
    public int j;
    /** Lr6/g; */
    public Object k;
    /** Lr6/d; */
    public Object l;

    /** <init>(La8/f;Lr6/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = api.b8.n.e;
        o1 = api.r6.h.e;
        ((api.t6.d) self).$init(o0, o1);
        ((api.b8.p) self).e = arg1;
        ((api.b8.p) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        arg1 = api.java.lang.Integer.valueOf(iA1);
        o0 = api.b8.p$a.e;
        arg1 = ((api.r6.g) arg2).fold(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        ((api.b8.p) self).j = iA1;
        return;
    }

    /** d(Lr6/g;Lr6/g;Ljava/lang/Object;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.b8.j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.b8.j.class);
                    ((api.b8.p) self).f(arg2, arg3);
                case 2:
                    api.b8.r.a(self, arg1);
                    return;
            }
        }
    }

    /** e(Lr6/d;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r6.d) arg1).getContext();
                    api.X7.r0.f(o0);
                    o1 = ((api.b8.p) self).k;
                    if (o1 == o0) { block = 2; continue; }
                case 1:
                    ((api.b8.p) self).d(o0, o1, arg2);
                    ((api.b8.p) self).k = o0;
                case 2:
                    ((api.b8.p) self).l = arg1;
                    arg1 = api.b8.q.a();
                    o0 = ((api.b8.p) self).e;
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o1 = "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>";
                    api.kotlin.jvm.internal.p.d(self, o1);
                    arg1 = ((api.B6.o) arg1).invoke(o0, arg2, self);
                    arg2 = api.s6.b.d();
                    iA2 = api.kotlin.jvm.internal.p.a(arg1, arg2);
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    ((api.b8.p) self).l = arg2;
                case 4:
                    return arg1;
            }
        }
    }

    /** emit(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object emit(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.b8.p) self).e(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    api.t6.h.c(arg2);
                case 3:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.m6.E.a;
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    o0 = api.b8.j.$allocate();
                    arg2 = ((api.r6.d) arg2).getContext();
                    ((api.b8.j) o0).$init(arg1, arg2);
                    ((api.b8.p) self).k = o0;
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Lb8/j;Ljava/lang/Object;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "\n            Flow exception transparency is violated:\n                Previous \'emit\' call has thrown exception ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        arg1 = ((api.b8.j) arg1).e;
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        arg1 = ", but then emission attempt of value \'";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        ((api.java.lang.StringBuilder) o1).append$2(arg2);
        arg1 = "\' has been detected.\n                Emissions from \'catch\' blocks are prohibited in order to avoid unspecified behaviour, \'Flow.catch\' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        arg1 = api.V7.o.g(arg1);
        arg1 = ((api.java.lang.Object) arg1).$toString();
        ((api.java.lang.IllegalStateException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** getCallerFrame()Lt6/e; */
    public static Object getCallerFrame(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b8.p) self).l;
                    i1 = (o0 instanceof api.t6.e ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.t6.e.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getContext()Lr6/g; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b8.p) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.r6.h.e;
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
                    o0 = api.m6.o.b(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.b8.j.$allocate();
                    o2 = ((api.b8.p) self).getContext();
                    ((api.b8.j) o1).$init(o0, o2);
                    ((api.b8.p) self).k = o1;
                case 2:
                    o0 = ((api.b8.p) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.r6.d) o0).resumeWith(arg1);
                case 4:
                    arg1 = api.s6.b.d();
                    return arg1;
            }
        }
    }

    /** releaseIntercepted()V */
    public static void releaseIntercepted(Object self) throws Throwable {
        ((api.t6.d) self).$parent$releaseIntercepted();
        return;
    }
}
