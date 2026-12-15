package lowered.D2;

/** MobileThemeResolver.kt (D2.d) */
public final class d {
    /** La1/a; */
    public Object settingsManager;
    /** Lt7/a; */
    public Object isSystemDarkTheme;

    /** <init>(La1/a;Lt7/a;)V */
    public static void initialize(Object self, Object settingsManager, Object isSystemDarkTheme) throws Throwable {
        Object o0 = null;
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "isSystemDarkTheme";
        api.kotlin.jvm.internal.Intrinsics.g(isSystemDarkTheme, o0);
        ((api.java.lang.Object) self).$init();
        ((api.D2.d) self).settingsManager = settingsManager;
        ((api.D2.d) self).isSystemDarkTheme = isSystemDarkTheme;
        return;
    }

    /** <init>(La1/a;Lt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.D2.MobileThemeResolver$a$d$a.e;
                case 2:
                    ((api.D2.d) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()LD2/f; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = ((api.D2.d) self).settingsManager;
        o0 = ((api.a1.SettingsManager) o0).getTheme();
        o1 = api.D2.ResolvedAppTheme.$allocate();
        o2 = ((api.D2.d) self).settingsManager;
        i2 = ((api.a1.SettingsManager) o2).getHighContrastTheme();
        o3 = ((api.D2.d) self).isSystemDarkTheme;
        i2 = api.D2.MobileThemeResolver$e.c(o0, i2, o3);
        o3 = ((api.D2.d) self).isSystemDarkTheme;
        o0 = api.D2.MobileThemeResolver$e.a(o0, o3);
        ((api.D2.ResolvedAppTheme) o1).$init(i2, o0);
        return o1;
    }
}
