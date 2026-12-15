package lowered.o2;

/** SettingConfirmations.kt (o2.x0$e) */
public final class SettingConfirmations$e {
    /** Lo2/x0; */
    public Object e;
    /** Lo2/z0; */
    public Object i;
    /** Lo2/w0$g; */
    public Object j;

    /** <init>(Lo2/x0;Lo2/z0;Lo2/w0$g;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.o2.SettingConfirmations$e) self).e = arg1;
        ((api.o2.SettingConfirmations$e) self).i = arg2;
        ((api.o2.SettingConfirmations$e) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.SettingConfirmations$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0;
        o0 = ((api.o2.SettingConfirmations$e) self).e;
        o0 = api.o2.SettingConfirmations.g(o0);
        i4 = ((api.Q0.ProcessManager) o0).b();
        o0 = ((api.o2.SettingConfirmations$e) self).e;
        o0 = api.o2.SettingConfirmations.a(o0);
        i5 = ((api.o.AndroidPermissionManager) o0).a();
        o0 = ((api.o2.SettingConfirmations$e) self).e;
        o0 = api.o2.SettingConfirmations.i(o0);
        o0 = ((api.m3.Threading) o0).getMain();
        o7 = api.o2.SettingConfirmations$e$a.$allocate();
        o2 = ((api.o2.SettingConfirmations$e) self).i;
        o3 = ((api.o2.SettingConfirmations$e) self).j;
        o6 = ((api.o2.SettingConfirmations$e) self).e;
        o1 = o7;
        ((api.o2.SettingConfirmations$e$a) o1).$init(o2, o3, i4, i5, o6);
        api.m3.SerialWorkExecutor$M.a(o0, o7);
        return;
    }
}
