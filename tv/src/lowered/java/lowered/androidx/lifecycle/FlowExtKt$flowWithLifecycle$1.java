package lowered.androidx.lifecycle;

/** FlowExt.kt (androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) */
public final class FlowExtKt$flowWithLifecycle$1 {
    /** Landroidx/lifecycle/Lifecycle; */
    public Object $lifecycle;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object $minActiveState;
    /** La8/e; */
    public Object $this_flowWithLifecycle;
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;

    /** <init>(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;La8/e;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).$lifecycle = arg1;
        ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).$minActiveState = arg2;
        ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).$this_flowWithLifecycle = arg3;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg4);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1.$allocate();
        o1 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).$lifecycle;
        o2 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).$minActiveState;
        o3 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).$this_flowWithLifecycle;
        ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) o0).$init(o1, o2, o3, arg2);
        ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) o0).L$0 = arg1;
        return o0;
    }

    /** invoke(LZ7/r;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Z7.Produce$r.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).label;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != i3) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).L$0;
                    o0 = bridge.Runtime.cast(o0, api.Z7.Produce$r.class);
                    api.m6.Result$p.b(arg1);
                    block = 7; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.Produce$r.class);
                    o1 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).$lifecycle;
                    o4 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).$minActiveState;
                    o5 = api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1.$allocate();
                    o6 = ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).$this_flowWithLifecycle;
                    ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1) o5).$init(o6, arg1, o2);
                    ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).L$0 = arg1;
                    ((api.androidx.lifecycle.FlowExtKt$flowWithLifecycle$1) self).label = i3;
                    o1 = api.androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle(o1, o4, o5, self);
                    if (o1 != o0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o0 = arg1;
                case 7:
                    api.Z7.Channel$a$u$a.a(o0, o2, i3, o2);
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }
}
