package lowered.I2;

/** HomeViewModel.kt (I2.G$j$c) */
public final class HomeViewModel$j$c {
    /** LI2/G$j; */
    public Object e;
    /** LI2/G$i; */
    public Object i;

    /** <init>(LI2/G$j;LI2/G$i;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.HomeViewModel$j$c) self).e = arg1;
        ((api.I2.HomeViewModel$j$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.HomeViewModel$j$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.HomeViewModel$j$c) self).e;
                    o0 = api.I2.HomeViewModel$j.a(o0);
                    o1 = ((api.I2.HomeViewModel$j$c) self).i;
                    i2 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I2.HomeViewModel$i.class);
                    o2 = ((api.java.lang.Object) o2).$getClass();
                    o3 = ((api.java.lang.Object) o1).$getClass();
                    if (o2 != o3) { block = 4; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = ((api.I2.HomeViewModel$j$c) self).e;
                    o0 = api.I2.HomeViewModel$j.a(o0);
                    o1 = ((api.I2.HomeViewModel$j$c) self).i;
                    ((api.java.util.LinkedList) o0).add(o1);
                case 8:
                    o0 = ((api.I2.HomeViewModel$j$c) self).e;
                    api.I2.HomeViewModel$j.f(o0);
                    return;
            }
        }
    }
}
