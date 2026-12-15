package lowered.androidx.work.impl.constraints;

/** WorkConstraintsTracker.kt (androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) */
public final class WorkConstraintsTrackerKt$listen$1 {
    /** Landroidx/work/impl/constraints/OnConstraintsStateChangedListener; */
    public Object $listener;
    /** Landroidx/work/impl/model/WorkSpec; */
    public Object $spec;
    /** Landroidx/work/impl/constraints/WorkConstraintsTracker; */
    public Object $this_listen;
    public int label;

    /** <init>(Landroidx/work/impl/constraints/WorkConstraintsTracker;Landroidx/work/impl/model/WorkSpec;Landroidx/work/impl/constraints/OnConstraintsStateChangedListener;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$this_listen = arg1;
        ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$spec = arg2;
        ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$listener = arg3;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg4);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        arg1 = api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1.$allocate();
        o0 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$this_listen;
        o1 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$spec;
        o2 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$listener;
        ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) arg1).$init(o0, o1, o2, arg2);
        return arg1;
    }

    /** invoke(LX7/G;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    api.m6.Result$p.b(arg1);
                    block = 6; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$this_listen;
                    o1 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$spec;
                    arg1 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker) arg1).track(o1);
                    o1 = api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1$1.$allocate();
                    o3 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$listener;
                    o4 = ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).$spec;
                    ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1$1) o1).$init(o3, o4);
                    ((api.androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1) self).label = i2;
                    arg1 = ((api.a8.Flow$e) arg1).collect(o1, self);
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }
}
