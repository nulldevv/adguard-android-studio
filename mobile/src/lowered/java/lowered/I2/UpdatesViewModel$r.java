package lowered.I2;

/** UpdatesViewModel.kt (I2.d0$r) */
public final class UpdatesViewModel$r {
    /** LI2/d0; */
    public Object e;
    public String i;
    public String j;

    /** <init>(LI2/d0;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.UpdatesViewModel$r) self).e = arg1;
        ((api.I2.UpdatesViewModel$r) self).i = arg2;
        ((api.I2.UpdatesViewModel$r) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.UpdatesViewModel$r) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        o0 = ((api.I2.UpdatesViewModel$r) self).e;
        o0 = ((api.I2.UpdatesViewModel) o0).getApplicationUpdateManager();
        o1 = ((api.I2.UpdatesViewModel$r) self).i;
        o2 = ((api.I2.UpdatesViewModel$r) self).j;
        o3 = api.I2.UpdatesViewModel$r$a.$allocate();
        o4 = ((api.I2.UpdatesViewModel$r) self).e;
        ((api.I2.UpdatesViewModel$r$a) o3).$init(o4);
        i4 = 1;
        ((api.i.ApplicationUpdateManager) o0).Cb(o1, o2, i4, o3);
        return;
    }
}
