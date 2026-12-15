package lowered.l7;

/** ContinuationImpl.kt (l7.a) */
public abstract class ContinuationImpl$a {
    /** Lj7/d; */
    public Object completion;

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object invokeSuspend(Object arg1);

    /** <init>(Lj7/d;)V */
    public static void initialize(Object self, Object completion) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.l7.ContinuationImpl$a) self).completion = completion;
        return;
    }

    /** create(Lj7/d;)Lj7/d; */
    public static Object create(Object self, Object completion) throws Throwable {
        Object o0 = null;
        o0 = "completion";
        api.kotlin.jvm.internal.Intrinsics.g(completion, o0);
        completion = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "create(Continuation) has not been overridden";
        ((api.java.lang.UnsupportedOperationException) completion).$init(o0);
        throw (Throwable) completion;
    }

    /** create(Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object create2(Object self, Object value, Object completion) throws Throwable {
        value = "completion";
        api.kotlin.jvm.internal.Intrinsics.g(completion, value);
        value = api.java.lang.UnsupportedOperationException.$allocate();
        completion = "create(Any?;Continuation) has not been overridden";
        ((api.java.lang.UnsupportedOperationException) value).$init(completion);
        throw (Throwable) value;
    }

    /** getCallerFrame()Ll7/e; */
    public static Object getCallerFrame(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.ContinuationImpl$a) self).completion;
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

    /** getCompletion()Lj7/d; */
    public static Object getCompletion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ContinuationImpl$a) self).completion;
        return o0;
    }

    /** getStackTraceElement()Ljava/lang/StackTraceElement; */
    public static Object getStackTraceElement(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.DebugMetadata$g.d(self);
        return o0;
    }

    /** releaseIntercepted()V */
    public static void releaseIntercepted(Object self) throws Throwable {
        return;
    }

    /** resumeWith(Ljava/lang/Object;)V */
    public static void resumeWith(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                case 1:
                    api.l7.DebugProbes.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.l7.ContinuationImpl$a.class);
                    o1 = ((api.l7.ContinuationImpl$a) o0).completion;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                case 2:
                    try {
                        arg1 = ((api.l7.ContinuationImpl$a) o0).invokeSuspend(arg1);
                        o2 = api.k7.b.d();
                        if (arg1 != o2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = api.e7.Result$o.a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    o2 = api.e7.Result$o.e;
                    arg1 = api.e7.Result$p.a(arg1);
                    arg1 = api.e7.Result$o.a(arg1);
                case 7:
                    ((api.l7.ContinuationImpl$a) o0).releaseIntercepted();
                    i0 = (o1 instanceof api.l7.ContinuationImpl$a ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = o1;
                    block = 1; continue;
                case 9:
                    ((api.j7.Continuation$d) o1).resumeWith(arg1);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Continuation at ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.l7.ContinuationImpl$a) self).getStackTraceElement();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                case 3:
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
