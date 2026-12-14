package lowered.androidx.lifecycle;

/** androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 {
    /** Lt7/a; */
    public Object $block;
    /** LP8/l; */
    public Object $co;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object $state;
    /** Landroidx/lifecycle/Lifecycle; */
    public Object $this_suspendWithStateAtLeastUnchecked;

    /** <init>(Landroidx/lifecycle/Lifecycle$State;Landroidx/lifecycle/Lifecycle;LP8/l;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$state = arg1;
        ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$this_suspendWithStateAtLeastUnchecked = arg2;
        ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$co = arg3;
        ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$block = arg4;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "event";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    arg1 = api.androidx.lifecycle.Lifecycle$Event.Companion;
                    o0 = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$state;
                    arg1 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) arg1).upTo(o0);
                    if (arg2 != arg1) { block = 6; continue; }
                case 1:
                    arg1 = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$this_suspendWithStateAtLeastUnchecked;
                    ((api.androidx.lifecycle.Lifecycle) arg1).removeObserver(self);
                    arg1 = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$co;
                    arg2 = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$block;
                case 2:
                    try {
                        o0 = api.e7.o.e;
                        arg2 = ((api.t7.a) arg2).invoke();
                        arg2 = api.e7.o.a(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = caughtError;
                    o0 = api.e7.o.e;
                    arg2 = api.e7.p.a(arg2);
                    arg2 = api.e7.o.a(arg2);
                case 5:
                    ((api.j7.d) arg1).resumeWith(arg2);
                    block = 8; continue;
                case 6:
                    arg1 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                    if (arg2 != arg1) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$this_suspendWithStateAtLeastUnchecked;
                    ((api.androidx.lifecycle.Lifecycle) arg1).removeObserver(self);
                    arg1 = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$co;
                    arg2 = api.e7.o.e;
                    arg2 = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) arg2).$init();
                    arg2 = api.e7.p.a(arg2);
                    arg2 = api.e7.o.a(arg2);
                    ((api.j7.d) arg1).resumeWith(arg2);
                case 8:
                    return;
            }
        }
    }
}
