package lowered.o2;

/** LowLevelSettingActions.kt (o2.O$t$c$a) */
public final class LowLevelSettingActions$t$c$a {
    /** LC5/c; */
    public Object e;
    /** Lo2/O$b; */
    public Object i;
    /** Ly4/b; */
    public Object j;
    /** Lt7/a; */
    public Object k;
    /** Landroid/app/Activity; */
    public Object l;

    /** <init>(LC5/c;Lo2/O$b;Ly4/b;Lt7/a;Landroid/app/Activity;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingActions$t$c$a) self).e = arg1;
        ((api.o2.LowLevelSettingActions$t$c$a) self).i = arg2;
        ((api.o2.LowLevelSettingActions$t$c$a) self).j = arg3;
        ((api.o2.LowLevelSettingActions$t$c$a) self).k = arg4;
        ((api.o2.LowLevelSettingActions$t$c$a) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.LowLevelSettingActions$t$c$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.LowLevelSettingActions$t$c$a) self).e;
                    o0 = ((api.C5.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = o0;
                    block = 5; continue;
                case 4:
                    o0 = "";
                    block = 3; continue;
                case 5:
                    o1 = api.o2.LowLevelSettingActions.a;
                    o0 = ((api.o2.LowLevelSettingActions$t$c$a) self).i;
                    o3 = ((api.o2.LowLevelSettingActions$b) o0).getStringToValue();
                    o0 = ((api.o2.LowLevelSettingActions$t$c$a) self).i;
                    o4 = ((api.o2.LowLevelSettingActions$b) o0).getWriteValidated();
                    o5 = ((api.o2.LowLevelSettingActions$t$c$a) self).e;
                    o6 = ((api.o2.LowLevelSettingActions$t$c$a) self).j;
                    o7 = ((api.o2.LowLevelSettingActions$t$c$a) self).k;
                    o8 = ((api.o2.LowLevelSettingActions$t$c$a) self).l;
                    api.o2.LowLevelSettingActions.c(o1, o2, o3, o4, o5, o6, o7, o8);
                    return;
            }
        }
    }
}
