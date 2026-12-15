package lowered.I2;

/** FiltersGroupViewModel.kt (I2.z$d) */
public final class FiltersGroupViewModel$d {
    /** LI2/z; */
    public Object e;
    /** LD/a; */
    public Object i;
    public boolean j;

    /** <init>(LI2/z;LD/a;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.FiltersGroupViewModel$d) self).e = arg1;
        ((api.I2.FiltersGroupViewModel$d) self).i = arg2;
        ((api.I2.FiltersGroupViewModel$d) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.FiltersGroupViewModel$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.FiltersGroupViewModel$d) self).e;
                    o0 = api.I2.FiltersGroupViewModel.d(o0);
                    o1 = ((api.I2.FiltersGroupViewModel$d) self).i;
                    i2 = ((api.I2.FiltersGroupViewModel$d) self).j;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).r5(o1, i2);
                    o1 = ((api.I2.FiltersGroupViewModel$d) self).e;
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.I2.FiltersGroupViewModel.e(o1, o2, i0);
                    return;
            }
        }
    }
}
