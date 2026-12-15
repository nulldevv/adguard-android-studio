package lowered.o2;

/** AdvancedSettingsCatalog.kt (o2.c$e$a) */
public final class AdvancedSettingsCatalog$e$a {
    public boolean e;
    /** Lo2/c; */
    public Object i;

    /** <init>(ZLo2/c;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        ((api.o2.AdvancedSettingsCatalog$e$a) self).e = arg1;
        ((api.o2.AdvancedSettingsCatalog$e$a) self).i = arg2;
        arg1 = 0;
        oA1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a()Lo2/N0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o2.AdvancedSettingsCatalog$e$a) self).e;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.o2.AdvancedSettingsCatalog$e$a) self).i;
                    o0 = api.o2.AdvancedSettingsCatalog.c(o0);
                    i0 = ((api.o.AndroidPermissionManager) o0).a();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.o2.ToggleOutcome$c.$allocate();
                    o1 = api.o2.SettingConfirmationRequest$c.a;
                    ((api.o2.ToggleOutcome$c) o0).$init(o1);
                    return o0;
                case 3:
                    o0 = ((api.o2.AdvancedSettingsCatalog$e$a) self).i;
                    o0 = api.o2.AdvancedSettingsCatalog.f(o0);
                    i1 = ((api.o2.AdvancedSettingsCatalog$e$a) self).e;
                    ((api.a1.SettingsManager) o0).setWatchdogEnabled(i1);
                    o0 = api.o2.ToggleOutcome$a.a;
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.AdvancedSettingsCatalog$e$a) self).a();
        return o0;
    }
}
