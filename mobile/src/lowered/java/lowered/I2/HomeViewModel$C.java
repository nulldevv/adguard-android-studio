package lowered.I2;

/** HomeViewModel.kt (I2.G$C) */
public final class HomeViewModel$C {
    /** LI2/G; */
    public Object e;
    public boolean i;

    /** <init>(LI2/G;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.HomeViewModel$C) self).e = arg1;
        ((api.I2.HomeViewModel$C) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.HomeViewModel$C) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = ((api.I2.HomeViewModel$C) self).e;
        o0 = ((api.I2.HomeViewModel) o0).getHttpsFilteringStateLiveData();
        o1 = api.I2.HomeViewModel$k.$allocate();
        o2 = ((api.I2.HomeViewModel$C) self).e;
        o2 = api.I2.HomeViewModel.j(o2);
        o2 = ((api.J.HttpsFilteringManager) o2).B4();
        i3 = ((api.I2.HomeViewModel$C) self).i;
        ((api.I2.HomeViewModel$k) o1).$init(o2, i3);
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }
}
