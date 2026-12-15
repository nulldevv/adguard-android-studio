package lowered.o2;

/** GeneralSettingActions.kt (o2.v$b) */
public final class GeneralSettingActions$b {
    /** Lo2/z0; */
    public Object e;

    /** <init>(Lo2/z0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.GeneralSettingActions$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.GeneralSettingActions$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.o2.GeneralSettingActions$b) self).e;
        o1 = api.o2.RowSnack$b.$allocate();
        i2 = api.e.l.rb;
        ((api.o2.RowSnack$b) o1).$init(i2);
        ((api.o2.SettingHost) o0).e(o1);
        return;
    }
}
