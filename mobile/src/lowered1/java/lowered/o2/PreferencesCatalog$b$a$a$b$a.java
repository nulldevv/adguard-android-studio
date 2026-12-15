package lowered.o2;

/** PreferencesCatalog.kt (o2.d0$b$a$a$b$a) */
public final class PreferencesCatalog$b$a$a$b$a {
    /** Lo2/d0; */
    public Object e;

    /** <init>(Lo2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.PreferencesCatalog$b$a$a$b$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.PreferencesCatalog$b$a$a$b$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.o2.PreferencesCatalog$b$a$a$b$a) self).e;
        o0 = api.o2.PreferencesCatalog.d(o0);
        o1 = api.J3.EventPageView.$allocate();
        o2 = api.z.EventRefererPage.QuitDialog;
        o2 = ((api.z.EventRefererPage) o2).getTitle();
        o3 = api.z.EventRefererPage.SettingsScreen;
        o3 = ((api.z.EventRefererPage) o3).getTitle();
        ((api.J3.EventPageView) o1).$init(o2, o3);
        ((api.J3.EventsManager) o0).b(o1);
        return;
    }
}
