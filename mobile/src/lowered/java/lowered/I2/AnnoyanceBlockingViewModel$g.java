package lowered.I2;

/** AnnoyanceBlockingViewModel.kt (I2.h$g) */
public final class AnnoyanceBlockingViewModel$g {
    /** Ljava/util/List; */
    public Object e;
    /** LI2/h; */
    public Object i;

    /** <init>(Ljava/util/List;LI2/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.AnnoyanceBlockingViewModel$g) self).e = arg1;
        ((api.I2.AnnoyanceBlockingViewModel$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AnnoyanceBlockingViewModel$g) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AnnoyanceBlockingViewModel$g) self).e;
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$g) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    i3 = 1;
                    api.I2.AnnoyanceBlockingViewModel.e(o1, o2, i3);
                    block = 1; continue;
                case 3:
                    o0 = ((api.I2.AnnoyanceBlockingViewModel$g) self).i;
                    api.I2.AnnoyanceBlockingViewModel.d(o0);
                    return;
            }
        }
    }
}
