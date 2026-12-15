package lowered.androidx.lifecycle;

/** PausingDispatcher.kt (androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) */
public final class PausingDispatcherKt$whenStateAtLeast$2 {
    /** Lkotlin/jvm/functions/Function2; */
    public Object $block;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object $minState;
    /** Landroidx/lifecycle/Lifecycle; */
    public Object $this_whenStateAtLeast;
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;

    /** <init>(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function2;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).$this_whenStateAtLeast = arg1;
        ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).$minState = arg2;
        ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).$block = arg3;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg4);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2.$allocate();
        o1 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).$this_whenStateAtLeast;
        o2 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).$minState;
        o3 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).$block;
        ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) o0).$init(o1, o2, o3, arg2);
        ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) o0).L$0 = arg1;
        return o0;
    }

    /** invoke(LX7/G;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    if (i1 != i2) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).L$0;
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.LifecycleController.class);
                case 3:
                    try {
                        api.m6.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 13; continue;
                case 5:
                    arg1 = caughtError;
                    block = 15; continue;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
                    arg1 = ((api.X7.CoroutineScope$G) arg1).getCoroutineContext();
                    o1 = api.X7.Job$n0.d;
                    arg1 = ((api.r6.CoroutineContext) arg1).get(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.X7.Job$n0.class);
                    if (arg1 == null) { block = 16; continue; }
                case 8:
                    o1 = api.androidx.lifecycle.PausingDispatcher.$allocate();
                    ((api.androidx.lifecycle.PausingDispatcher) o1).$init();
                    o3 = api.androidx.lifecycle.LifecycleController.$allocate();
                    o4 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).$this_whenStateAtLeast;
                    o5 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).$minState;
                    o6 = ((api.androidx.lifecycle.PausingDispatcher) o1).dispatchQueue;
                    ((api.androidx.lifecycle.LifecycleController) o3).$init(o4, o5, o6, arg1);
                case 9:
                    try {
                        arg1 = ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).$block;
                        ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).L$0 = o3;
                        ((api.androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2) self).label = i2;
                        arg1 = api.X7.g.e(o1, arg1, self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    if (arg1 != o0) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    o0 = o3;
                case 13:
                    ((api.androidx.lifecycle.LifecycleController) o0).finish();
                    return arg1;
                case 14:
                    arg1 = caughtError;
                    o0 = o3;
                case 15:
                    ((api.androidx.lifecycle.LifecycleController) o0).finish();
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "when[State] methods should have a parent job";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
