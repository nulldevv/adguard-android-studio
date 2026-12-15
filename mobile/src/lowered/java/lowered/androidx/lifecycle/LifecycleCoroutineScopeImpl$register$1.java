package lowered.androidx.lifecycle;

/** Lifecycle.kt (androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) */
public final class LifecycleCoroutineScopeImpl$register$1 {
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;
    /** Landroidx/lifecycle/LifecycleCoroutineScopeImpl; */
    public Object this$0;

    /** <init>(Landroidx/lifecycle/LifecycleCoroutineScopeImpl;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) self).this$0 = arg1;
        iA1 = 2;
        ((api.l7.ContinuationImpl$l) self).$init(iA1, arg2);
        return;
    }

    /** create(Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1.$allocate();
        o1 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) self).this$0;
        ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) o0).$init(o1, arg2);
        ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) o0).L$0 = arg1;
        return o0;
    }

    /** invoke(LP8/G;Lj7/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1.class);
        arg2 = api.e7.Unit.a;
        arg1 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.P8.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.j7.Continuation$d.class);
        arg1 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.k7.b.d();
                    i0 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) self).label;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    api.e7.Result$p.b(arg1);
                    arg1 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) self).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.P8.CoroutineScope$G.class);
                    o0 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) self).this$0;
                    o0 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl) o0).getLifecycle$lifecycle_common();
                    o0 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
                    i0 = ((api.java.lang.Enum) o0).compareTo(o1);
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) self).this$0;
                    arg1 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl) arg1).getLifecycle$lifecycle_common();
                    o0 = ((api.androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1) self).this$0;
                    ((api.androidx.lifecycle.Lifecycle) arg1).addObserver(o0);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.P8.CoroutineScope$G) arg1).getCoroutineContext();
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    api.P8.r0.d(arg1, o1, i0, o1);
                case 4:
                    arg1 = api.e7.Unit.a;
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
