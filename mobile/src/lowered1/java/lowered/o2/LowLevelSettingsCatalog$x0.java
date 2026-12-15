package lowered.o2;

/** LowLevelSettingsCatalog.kt (o2.a0$x0) */
public final class LowLevelSettingsCatalog$x0 {
    /** Lo2/a0; */
    public Object e;

    /** <init>(Lo2/a0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingsCatalog$x0) self).e = arg1;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        o0 = ((api.o2.LowLevelSettingsCatalog$x0) self).e;
        o2 = api.o2.a0.i(o0);
        arg1 = ((api.o2.LowLevelSettingsCatalog$x0) self).e;
        o3 = api.o2.a0.n(arg1);
        arg1 = ((api.o2.LowLevelSettingsCatalog$x0) self).e;
        o4 = api.o2.a0.m(arg1);
        o1 = arg2;
        o5 = arg3;
        arg1 = api.o2.a0.e(o0, o1, o2, o3, o4, o5);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o2.SettingHost.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        arg3 = bridge.Runtime.cast(arg3, api.t7.Functions$a.class);
        arg1 = ((api.o2.LowLevelSettingsCatalog$x0) self).a(arg1, arg2, arg3);
        return arg1;
    }
}
