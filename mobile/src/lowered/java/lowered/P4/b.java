package lowered.P4;

/** P4.b */
public final class b {

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "getEntityForView";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.P4.b$a.$allocate();
        o1 = o0;
        o2 = arg3;
        o3 = arg2;
        o4 = arg6;
        o5 = arg4;
        o6 = arg5;
        ((api.P4.b$a) o1).$init(o2, o3, o4, o5, o6);
        ((api.P4.a) self).$init(arg1, arg2, o0);
        return;
    }
}
