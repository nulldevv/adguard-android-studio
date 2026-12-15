package lowered.o2;

/** PreferencesCatalog.kt (o2.d0$a) */
public final class PreferencesCatalog$a {
    /** Lo2/d0; */
    public Object e;
    public String i;

    /** <init>(Lo2/d0;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.PreferencesCatalog$a) self).e = arg1;
        ((api.o2.PreferencesCatalog$a) self).i = arg2;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lo2/z0;Landroid/view/View;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "sourceView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.o2.PreferencesCatalog$a) self).e;
                    o0 = api.o2.PreferencesCatalog.d(o0);
                    o1 = api.J3.EventEntity.$allocate();
                    o2 = api.z.EventName.AdguardProductsClick;
                    o2 = ((api.z.EventName) o2).getTitle();
                    o3 = api.z.EventRefererPage.SettingsScreen;
                    o3 = ((api.z.EventRefererPage) o3).getTitle();
                    ((api.J3.EventEntity) o1).$init(o2, o3);
                    ((api.J3.EventsManager) o0).c(o1);
                    o5 = ((api.o2.SettingHost) arg1).k();
                    if (o5 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.g5.Navigation.a;
                    o6 = ((api.o2.PreferencesCatalog$a) self).i;
                    i9 = 8;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o7 = arg2;
                    api.g5.Navigation.F(o4, o5, o6, o7, i8, i9, o10);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o2.SettingHost.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        ((api.o2.PreferencesCatalog$a) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
