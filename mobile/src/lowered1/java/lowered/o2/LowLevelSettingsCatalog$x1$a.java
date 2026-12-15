package lowered.o2;

/** LowLevelSettingsCatalog.kt (o2.a0$x1$a) */
public final class LowLevelSettingsCatalog$x1$a {
    /** Landroid/view/View; */
    public Object e;
    /** Ly/c; */
    public Object i;
    /** Lo2/a0; */
    public Object j;
    /** Lt7/a; */
    public Object k;

    /** <init>(Landroid/view/View;Ly/c;Lo2/a0;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingsCatalog$x1$a) self).e = arg1;
        ((api.o2.LowLevelSettingsCatalog$x1$a) self).i = arg2;
        ((api.o2.LowLevelSettingsCatalog$x1$a) self).j = arg3;
        ((api.o2.LowLevelSettingsCatalog$x1$a) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.LowLevelSettingsCatalog$x1$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.o2.LowLevelSettingsCatalog$x1$a) self).e;
        i1 = 1;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.W4.VisibilityExtensions.b(o0, i3, i1, o2);
        o0 = api.o2.OutcomeDelivery$o.a;
        o0 = ((api.o2.OutcomeDelivery$o) o0).b();
        o1 = api.o2.LowLevelSettingsCatalog$x1$a$a.$allocate();
        o2 = ((api.o2.LowLevelSettingsCatalog$x1$a) self).i;
        o3 = ((api.o2.LowLevelSettingsCatalog$x1$a) self).j;
        o4 = ((api.o2.LowLevelSettingsCatalog$x1$a) self).k;
        ((api.o2.LowLevelSettingsCatalog$x1$a$a) o1).$init(o2, o3, o4);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
