package lowered.I2;

/** I2.d$d */
public final class d$d {
    /** LI2/d; */
    public Object e;
    public boolean i;

    /** <init>(LI2/d;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.d$d) self).e = arg1;
        ((api.I2.d$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.d$d) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.a.b;
                    o0 = ((api.com.adguard.android.management.filtering.a$b) o0).b();
                    o1 = ((api.I2.d$d) self).e;
                    i2 = ((api.I2.d$d) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = api.I2.d.c(o1);
                    o3 = ((api.com.adguard.android.management.filtering.a) o4).L3(i3);
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    o4 = api.I2.d.c(o1);
                    ((api.com.adguard.android.management.filtering.a) o4).Y9(o3, i2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.I2.d$d) self).e;
                    api.I2.d.d(o0);
                    return;
            }
        }
    }
}
