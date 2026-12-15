package lowered.I2;

/** HttpsInstallCaViewModel.kt (I2.I$g) */
public final class HttpsInstallCaViewModel$g {
    /** LI2/I; */
    public Object e;
    public boolean i;

    /** <init>(LI2/I;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.HttpsInstallCaViewModel$g) self).e = arg1;
        ((api.I2.HttpsInstallCaViewModel$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.HttpsInstallCaViewModel$g) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.HttpsInstallCaViewModel$g) self).e;
        o0 = api.I2.HttpsInstallCaViewModel.e(o0);
        i1 = ((api.I2.HttpsInstallCaViewModel$g) self).i;
        ((api.J.HttpsFilteringManager) o0).R7(i1);
        return;
    }
}
