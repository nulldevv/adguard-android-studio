package lowered.r2;

/** FlowOperations.kt (r2.c) */
public final class FlowOperations$c {
    /** LB6/a; */
    public Object onCancel;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** a(Lr2/i;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        ((api.r2.FlowOperations$c) self).c(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** b()LB6/a; */
    public static Object getOnCancel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r2.FlowOperations$c) self).onCancel;
        return o0;
    }

    /** c(Lr2/i;)V */
    public static void c(Object self, Object status) throws Throwable {
        Object o0 = null;
        o0 = "status";
        api.kotlin.jvm.internal.Intrinsics.f(status, o0);
        o0 = ((api.r2.FlowOperations$c) self).b;
        ((api.kotlin.jvm.functions.Function1) o0).invoke(status);
        return;
    }
}
