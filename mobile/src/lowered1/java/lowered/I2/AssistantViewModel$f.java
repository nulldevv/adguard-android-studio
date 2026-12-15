package lowered.I2;

/** AssistantViewModel.kt (I2.m$f) */
public final class AssistantViewModel$f {
    /** Lt1/c; */
    public Object e;
    /** LI2/m; */
    public Object i;
    public String j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;

    /** <init>(Lt1/c;LI2/m;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.I2.AssistantViewModel$f) self).e = arg1;
        ((api.I2.AssistantViewModel$f) self).i = arg2;
        ((api.I2.AssistantViewModel$f) self).j = arg3;
        ((api.I2.AssistantViewModel$f) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AssistantViewModel$f) self).invoke();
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
                    o0 = ((api.I2.AssistantViewModel$f) self).e;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.t1.Company) o0).e();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.I2.AssistantViewModel$f) self).i;
                    o2 = ((api.I2.AssistantViewModel$f) self).j;
                    o3 = ((api.I2.AssistantViewModel$f) self).k;
                    o4 = api.I2.AssistantViewModel.g(o1);
                    o1 = api.I2.AssistantViewModel.d(o1);
                    o1 = ((api.W2.AppsAndCompaniesStatisticsAssistant) o1).g(o2);
                    ((api.K.IconsProvider) o4).f(o0, o1, o3);
                    block = 4; continue;
                case 3:
                    o0 = ((api.I2.AssistantViewModel$f) self).i;
                    o0 = api.I2.AssistantViewModel.g(o0);
                    o1 = ((api.I2.AssistantViewModel$f) self).j;
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.I2.AssistantViewModel$f) self).k;
                    ((api.K.IconsProvider) o0).f(o1, o2, o3);
                case 4:
                    return;
            }
        }
    }
}
