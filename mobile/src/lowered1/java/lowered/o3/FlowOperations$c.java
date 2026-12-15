package lowered.o3;

/** FlowOperations.kt (o3.c) */
public final class FlowOperations$c {
    /** Lt7/a; */
    public Object onCancel;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** a(Lo3/i;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        ((api.o3.FlowOperations$c) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** b()Lt7/a; */
    public static Object getOnCancel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o3.FlowOperations$c) self).onCancel;
        return o0;
    }

    /** c(Lo3/i;)V */
    public static void c(Object self, Object status) throws Throwable {
        Object o0 = null;
        o0 = "status";
        api.kotlin.jvm.internal.Intrinsics.g(status, o0);
        o0 = ((api.o3.FlowOperations$c) self).b;
        ((api.kotlin.jvm.functions.Function1) o0).invoke(status);
        return;
    }
}
