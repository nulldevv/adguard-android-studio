package lowered.androidx.lifecycle;

/** RepeatOnLifecycle.kt (androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) */
public final class RepeatOnLifecycleKt$repeatOnLifecycle$3 {
    /** Lkotlin/jvm/functions/Function2; */
    public Object $block;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object $state;
    /** Landroidx/lifecycle/Lifecycle; */
    public Object $this_repeatOnLifecycle;
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;

    /** <init>(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function2;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).$this_repeatOnLifecycle = arg1;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).$state = arg2;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).$block = arg3;
        iA1 = 2;
        ((api.l7.ContinuationImpl$l) self).$init(iA1, arg4);
        return;
    }

    /** create(Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3.$allocate();
        o1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).$this_repeatOnLifecycle;
        o2 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).$state;
        o3 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).$block;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) o0).$init(o1, o2, o3, arg2);
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) o0).L$0 = arg1;
        return o0;
    }

    /** invoke(LP8/G;Lj7/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3.class);
        arg2 = api.e7.Unit.a;
        arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.P8.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.j7.Continuation$d.class);
        arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k7.b.d();
                    i1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    api.e7.Result$p.b(arg1);
                    block = 6; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    api.e7.Result$p.b(arg1);
                    arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).L$0;
                    o6 = arg1;
                    o6 = bridge.Runtime.cast(o6, api.P8.CoroutineScope$G.class);
                    arg1 = api.P8.Dispatchers.c();
                    arg1 = ((api.P8.MainCoroutineDispatcher) arg1).getImmediate();
                    o1 = api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1.$allocate();
                    o4 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).$this_repeatOnLifecycle;
                    o5 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).$state;
                    o7 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).$block;
                    i8 = 0;
                    o8 = null;
                    o3 = o1;
                    ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o3).$init(o4, o5, o6, o7, o8);
                    ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3) self).label = i2;
                    arg1 = api.P8.g.e(arg1, o1, self);
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = api.e7.Unit.a;
                    return arg1;
            }
        }
    }
}
