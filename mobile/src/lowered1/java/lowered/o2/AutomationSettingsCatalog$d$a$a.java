package lowered.o2;

/** AutomationSettingsCatalog.kt (o2.g$d$a$a) */
public final class AutomationSettingsCatalog$d$a$a {
    /** Lo2/z0; */
    public Object e;
    /** Lo2/g; */
    public Object i;
    public String j;
    /** Landroid/view/View; */
    public Object k;

    /** <init>(Lo2/z0;Lo2/g;Ljava/lang/String;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.o2.AutomationSettingsCatalog$d$a$a) self).e = arg1;
        ((api.o2.AutomationSettingsCatalog$d$a$a) self).i = arg2;
        ((api.o2.AutomationSettingsCatalog$d$a$a) self).j = arg3;
        ((api.o2.AutomationSettingsCatalog$d$a$a) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.AutomationSettingsCatalog$d$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.o2.AutomationSettingActions.a;
        o1 = ((api.o2.AutomationSettingsCatalog$d$a$a) self).e;
        o2 = ((api.o2.AutomationSettingsCatalog$d$a$a) self).i;
        o2 = api.o2.AutomationSettingsCatalog.c(o2);
        o3 = ((api.o2.AutomationSettingsCatalog$d$a$a) self).j;
        o4 = ((api.o2.AutomationSettingsCatalog$d$a$a) self).k;
        ((api.o2.AutomationSettingActions) o0).c(o1, o2, o3, o4);
        return;
    }
}
