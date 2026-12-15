package lowered.androidx.lifecycle;

/** WithLifecycleState.kt (androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 {
    /** LB6/a; */
    public Object $block;
    /** LX7/l; */
    public Object $co;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object $state;
    /** Landroidx/lifecycle/Lifecycle; */
    public Object $this_suspendWithStateAtLeastUnchecked;

    /** <init>(Landroidx/lifecycle/Lifecycle$State;Landroidx/lifecycle/Lifecycle;LX7/l;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$state = arg1;
        ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$this_suspendWithStateAtLeastUnchecked = arg2;
        ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$co = arg3;
        ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$block = arg4;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object source, Object event) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.f(source, o0);
                    source = "event";
                    api.kotlin.jvm.internal.Intrinsics.f(event, source);
                    source = api.androidx.lifecycle.Lifecycle$Event.Companion;
                    o0 = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$state;
                    source = ((api.androidx.lifecycle.Lifecycle$Event$Companion) source).upTo(o0);
                    if (event != source) { block = 6; continue; }
                case 1:
                    source = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$this_suspendWithStateAtLeastUnchecked;
                    ((api.androidx.lifecycle.Lifecycle) source).removeObserver(self);
                    source = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$co;
                    event = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$block;
                case 2:
                    try {
                        o0 = api.m6.Result$o.e;
                        event = ((api.B6.Functions$a) event).invoke();
                        event = api.m6.Result$o.a(event);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    event = caughtError;
                    o0 = api.m6.Result$o.e;
                    event = api.m6.Result$p.a(event);
                    event = api.m6.Result$o.a(event);
                case 5:
                    ((api.r6.Continuation$d) source).resumeWith(event);
                    block = 8; continue;
                case 6:
                    source = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                    if (event != source) { block = 8; continue; }
                case 7:
                    source = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$this_suspendWithStateAtLeastUnchecked;
                    ((api.androidx.lifecycle.Lifecycle) source).removeObserver(self);
                    source = ((api.androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) self).$co;
                    event = api.m6.Result$o.e;
                    event = api.androidx.lifecycle.LifecycleDestroyedException.$allocate();
                    ((api.androidx.lifecycle.LifecycleDestroyedException) event).$init();
                    event = api.m6.Result$p.a(event);
                    event = api.m6.Result$o.a(event);
                    ((api.r6.Continuation$d) source).resumeWith(event);
                case 8:
                    return;
            }
        }
    }
}
