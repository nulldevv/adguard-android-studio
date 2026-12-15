package lowered.o2;

/** LowLevelSettingsCatalog.kt (o2.a0$D1$a) */
public final class LowLevelSettingsCatalog$D1$a {
    /** LQ0/a; */
    public Object e;
    /** Lo/a; */
    public Object i;
    public boolean j;
    public String k;
    /** LZ0/a; */
    public Object l;

    /** <init>(LQ0/a;Lo/a;ZLjava/lang/String;LZ0/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingsCatalog$D1$a) self).e = arg1;
        ((api.o2.LowLevelSettingsCatalog$D1$a) self).i = arg2;
        ((api.o2.LowLevelSettingsCatalog$D1$a) self).j = arg3;
        ((api.o2.LowLevelSettingsCatalog$D1$a) self).k = arg4;
        ((api.o2.LowLevelSettingsCatalog$D1$a) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lo2/N0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.LowLevelSettingsCatalog$D1$a) self).e;
                    i0 = ((api.Q0.ProcessManager) o0).b();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.o2.LowLevelSettingsCatalog$D1$a) self).i;
                    i0 = ((api.o.AndroidPermissionManager) o0).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.o2.LowLevelSettingsCatalog$D1$a) self).j;
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = api.o2.ToggleOutcome$c.$allocate();
                    o1 = api.o2.SettingConfirmationRequest$g.$allocate();
                    o2 = ((api.o2.LowLevelSettingsCatalog$D1$a) self).k;
                    ((api.o2.SettingConfirmationRequest$g) o1).$init(o2);
                    ((api.o2.ToggleOutcome$c) o0).$init(o1);
                    return o0;
                case 7:
                    o0 = ((api.o2.LowLevelSettingsCatalog$D1$a) self).l;
                    ((api.Z0.SamsungPayManager) o0).setEnableSamsungPayDetection(i1);
                    o0 = api.o2.ToggleOutcome$a.a;
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.LowLevelSettingsCatalog$D1$a) self).a();
        return o0;
    }
}
