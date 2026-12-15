package lowered.androidx.work.impl.constraints;

/** Zip.kt (androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) */
public final class WorkConstraintsTracker$track$$inlined$combine$1$3 {
    /** Ljava/lang/Object; */
    public Object L$0;
    /** Ljava/lang/Object; */
    public Object L$1;
    public int label;

    /** <init>(Lj7/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 3;
        ((api.l7.ContinuationImpl$l) self).$init(i0, arg1);
        return;
    }

    /** invoke(LS8/f;[Ljava/lang/Object;Lj7/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3.$allocate();
        ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) o0).$init(arg3);
        ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) o0).L$0 = arg1;
        ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) o0).L$1 = arg2;
        arg1 = api.e7.Unit.a;
        arg1 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) o0).invokeSuspend(arg1);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.S8.FlowCollector.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Object[].class);
        arg3 = bridge.Runtime.cast(arg3, api.j7.Continuation$d.class);
        arg1 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) self).invoke(arg1, arg2, arg3);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k7.b.d();
                    i1 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    api.e7.Result$p.b(arg1);
                    block = 14; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    api.e7.Result$p.b(arg1);
                    arg1 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) self).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.S8.FlowCollector.class);
                    o1 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) self).L$1;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Object[].class);
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.constraints.ConstraintsState[].class);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = 0;
                    o4 = null;
                case 5:
                    if (i4 >= i3) { block = 9; continue; }
                case 6:
                    o5 = ((Object[]) o1)[i4];
                    o6 = api.androidx.work.impl.constraints.ConstraintsState$ConstraintsMet.INSTANCE;
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    i6 = i6 ^ i2;
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i4 = i4 + 1;
                    block = 5; continue;
                case 9:
                    i5 = 0;
                    o5 = null;
                case 10:
                    if (o5 != null) { block = 12; continue; }
                case 11:
                    o5 = api.androidx.work.impl.constraints.ConstraintsState$ConstraintsMet.INSTANCE;
                case 12:
                    ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3) self).label = i2;
                    arg1 = ((api.S8.FlowCollector) arg1).emit(o5, self);
                    if (arg1 != o0) { block = 14; continue; }
                case 13:
                    return o0;
                case 14:
                    arg1 = api.e7.Unit.a;
                    return arg1;
            }
        }
    }
}
