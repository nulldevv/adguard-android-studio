package lowered.I2;

/** AllowListViewModel.kt (I2.g$h) */
public final class AllowListViewModel$h {
    /** LI2/g; */
    public Object e;
    public String i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;

    /** <init>(LI2/g;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.AllowListViewModel$h) self).e = arg1;
        ((api.I2.AllowListViewModel$h) self).i = arg2;
        ((api.I2.AllowListViewModel$h) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AllowListViewModel$h) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AllowListViewModel$h) self).e;
                    o1 = ((api.I2.AllowListViewModel$h) self).i;
                    o0 = api.I2.AllowListViewModel.c(o0, o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.I2.AllowListViewModel$h) self).e;
                    o2 = ((api.I2.AllowListViewModel$h) self).j;
                    o3 = ((api.e7.Tuples$n) o0).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.t1.Company.class);
                    o4 = api.I2.AllowListViewModel.f(o1);
                    o0 = ((api.t1.Company) o0).e();
                    o1 = api.I2.AllowListViewModel.d(o1);
                    o1 = ((api.W2.AppsAndCompaniesStatisticsAssistant) o1).g(o3);
                    ((api.K.IconsProvider) o4).f(o0, o1, o2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.I2.AllowListViewModel$h) self).e;
                    o0 = api.I2.AllowListViewModel.f(o0);
                    o1 = ((api.I2.AllowListViewModel$h) self).i;
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.I2.AllowListViewModel$h) self).j;
                    ((api.K.IconsProvider) o0).f(o1, o2, o3);
                case 3:
                    return;
            }
        }
    }
}
