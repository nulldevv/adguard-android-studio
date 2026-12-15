package lowered.o2;

/** SettingConfirmations.kt (o2.x0$e$a$a$a) */
public final class SettingConfirmations$e$a$a$a {
    /** Lo2/x0; */
    public Object e;
    /** Lkotlin/jvm/functions/Function2; */
    public Object i;

    /** <init>(Lo2/x0;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.SettingConfirmations$e$a$a$a) self).e = arg1;
        ((api.o2.SettingConfirmations$e$a$a$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.SettingConfirmations$e$a$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.o2.SettingConfirmations$e$a$a$a) self).e;
        o0 = api.o2.SettingConfirmations.g(o0);
        i0 = ((api.Q0.ProcessManager) o0).b();
        o1 = ((api.o2.SettingConfirmations$e$a$a$a) self).e;
        o1 = api.o2.SettingConfirmations.a(o1);
        i1 = ((api.o.AndroidPermissionManager) o1).a();
        o2 = ((api.o2.SettingConfirmations$e$a$a$a) self).e;
        o2 = api.o2.SettingConfirmations.i(o2);
        o2 = ((api.m3.Threading) o2).getMain();
        o3 = api.o2.SettingConfirmations$e$a$a$a$a.$allocate();
        o4 = ((api.o2.SettingConfirmations$e$a$a$a) self).i;
        ((api.o2.SettingConfirmations$e$a$a$a$a) o3).$init(o4, i0, i1);
        api.m3.SerialWorkExecutor$M.a(o2, o3);
        return;
    }
}
