package lowered.androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt (androidx.work.impl.constraints.controllers.ConstraintController$track$1) */
public final class ConstraintController$track$1 {
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;
    /** Landroidx/work/impl/constraints/controllers/ConstraintController; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/constraints/controllers/ConstraintController;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).this$0 = arg1;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg2);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.work.impl.constraints.controllers.ConstraintController$track$1.$allocate();
        o1 = ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).this$0;
        ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) o0).$init(o1, arg2);
        ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) o0).L$0 = arg1;
        return o0;
    }

    /** invoke(LZ7/r;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.work.impl.constraints.controllers.ConstraintController$track$1.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Z7.Produce$r.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).invoke(arg1, arg2);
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
                    i1 = ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).label;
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
                    arg1 = ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.Produce$r.class);
                    o1 = api.androidx.work.impl.constraints.controllers.ConstraintController$track$1$listener$1.$allocate();
                    o3 = ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).this$0;
                    ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1$listener$1) o1).$init(o3, arg1);
                    o3 = ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).this$0;
                    o3 = api.androidx.work.impl.constraints.controllers.ConstraintController.access$getTracker$p(o3);
                    ((api.androidx.work.impl.constraints.trackers.ConstraintTracker) o3).addListener(o1);
                    o3 = api.androidx.work.impl.constraints.controllers.ConstraintController$track$1$1.$allocate();
                    o4 = ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).this$0;
                    ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1$1) o3).$init(o4, o1);
                    ((api.androidx.work.impl.constraints.controllers.ConstraintController$track$1) self).label = i2;
                    arg1 = api.Z7.Produce$p.a(arg1, o3, self);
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
