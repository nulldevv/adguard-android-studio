package lowered.o2;

/** SettingConfirmations.kt (o2.x0$c) */
public final class SettingConfirmations$c {
    /** Lo2/x0; */
    public Object e;

    /** <init>(Lo2/x0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.SettingConfirmations$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.SettingConfirmations$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.o2.SettingConfirmations$c) self).e;
        o0 = api.o2.SettingConfirmations.b(o0);
        i1 = 1;
        ((api.y.DnsFilteringManager) o0).L6(i1);
        return;
    }
}
