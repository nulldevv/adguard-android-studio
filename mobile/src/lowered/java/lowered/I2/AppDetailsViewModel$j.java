package lowered.I2;

/** AppDetailsViewModel.kt (I2.i$j) */
public final class AppDetailsViewModel$j {
    /** LI2/i; */
    public Object e;
    public int i;

    /** <init>(LI2/i;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.AppDetailsViewModel$j) self).e = arg1;
        ((api.I2.AppDetailsViewModel$j) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AppDetailsViewModel$j) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I2.AppDetailsViewModel$j) self).e;
        o1 = api.I2.AppDetailsViewModel.f(o0);
        o1 = ((api.J.HttpsFilteringManager) o1).m4();
        api.I2.AppDetailsViewModel.k(o0, o1);
        o0 = ((api.I2.AppDetailsViewModel$j) self).e;
        i1 = ((api.I2.AppDetailsViewModel$j) self).i;
        api.I2.AppDetailsViewModel.j(o0, i1);
        o0 = ((api.I2.AppDetailsViewModel$j) self).e;
        i1 = ((api.I2.AppDetailsViewModel$j) self).i;
        o1 = api.java.lang.Integer.valueOf(i1);
        api.I2.AppDetailsViewModel.l(o0, o1);
        return;
    }
}
