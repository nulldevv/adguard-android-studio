package lowered.o2;

/** LowLevelSettingsCatalog.kt (o2.a0$G1$a) */
public final class LowLevelSettingsCatalog$G1$a {
    /** Ly4/b; */
    public Object e;
    /** Lo2/z0; */
    public Object i;

    /** <init>(Ly4/b;Lo2/z0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingsCatalog$G1$a) self).e = arg1;
        ((api.o2.LowLevelSettingsCatalog$G1$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.LowLevelSettingsCatalog$G1$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.o2.LowLevelSettingsCatalog$G1$a) self).e;
        ((api.y4.DialogInterface) o0).dismiss();
        o0 = ((api.o2.LowLevelSettingsCatalog$G1$a) self).i;
        o1 = api.o2.SettingRoute.$allocate();
        i2 = api.e.f.o5;
        i3 = 0;
        o3 = null;
        i4 = 2;
        ((api.o2.SettingRoute) o1).$init(i2, o3, i4, o3);
        ((api.o2.SettingHost) o0).f(o1);
        return;
    }
}
