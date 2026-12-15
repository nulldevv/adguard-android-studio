package lowered.o2;

/** SettingConfirmations.kt (o2.x0$d) */
public final class SettingConfirmations$d {
    /** Lo2/x0; */
    public Object e;
    /** Lo2/z0; */
    public Object i;

    /** <init>(Lo2/x0;Lo2/z0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.SettingConfirmations$d) self).e = arg1;
        ((api.o2.SettingConfirmations$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.SettingConfirmations$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.o2.SettingConfirmations$d) self).e;
        o0 = api.o2.SettingConfirmations.d(o0);
        i1 = 1;
        ((api.J.HttpsFilteringManager) o0).R7(i1);
        o0 = ((api.o2.SettingConfirmations$d) self).i;
        o1 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.HttpsFilteringEnabled;
        ((api.o2.SettingKey$d) o1).$init(o2);
        o2 = api.o2.ToggleOutcome$a.a;
        api.o2.OutcomeDelivery$c0.b(o0, o1, o2);
        return;
    }
}
