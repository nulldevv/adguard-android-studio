package lowered.I2;

/** HomeViewModel.kt (I2.G$R) */
public final class HomeViewModel$R {
    /** LI2/G; */
    public Object e;
    /** Lcom/adguard/android/model/Card; */
    public Object i;

    /** <init>(LI2/G;Lcom/adguard/android/model/Card;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.HomeViewModel$R) self).e = arg1;
        ((api.I2.HomeViewModel$R) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.HomeViewModel$R) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel$R) self).e;
        o0 = api.I2.HomeViewModel.i(o0);
        o1 = ((api.I2.HomeViewModel$R) self).i;
        ((api.I.HomeStoryCardsManager) o0).a(o1);
        return;
    }
}
