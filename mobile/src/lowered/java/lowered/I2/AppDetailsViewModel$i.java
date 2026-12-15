package lowered.I2;

/** AppDetailsViewModel.kt (I2.i$i) */
public final class AppDetailsViewModel$i {
    /** LI2/i; */
    public Object e;
    public boolean i;

    /** <init>(LI2/i;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.AppDetailsViewModel$i) self).e = arg1;
        ((api.I2.AppDetailsViewModel$i) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AppDetailsViewModel$i) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppDetailsViewModel$i) self).e;
                    o0 = api.I2.AppDetailsViewModel.h(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.I2.AppDetailsViewModel$i) self).e;
                    i2 = ((api.I2.AppDetailsViewModel$i) self).i;
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o3 = api.I2.AppDetailsViewModel.f(o1);
                    o4 = api.I2.AppDetailsViewModel$i$a.$allocate();
                    ((api.I2.AppDetailsViewModel$i$a) o4).$init(i2);
                    o0 = ((api.J.HttpsFilteringManager) o3).T6(i0, o4);
                    ((api.m3.Future) o0).c();
                    o0 = api.I2.AppDetailsViewModel.c(o1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = api.I2.AppDetailsViewModel.f(o1);
                    o1 = ((api.J.HttpsFilteringManager) o1).C1();
                    ((api.J.HttpsFilteringChecker) o0).e(o1);
                case 3:
                    return;
            }
        }
    }
}
