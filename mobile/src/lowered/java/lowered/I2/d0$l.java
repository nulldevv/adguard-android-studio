package lowered.I2;

/** I2.d0$l */
public final class d0$l {
    /** LI2/d0; */
    public Object e;

    /** <init>(LI2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.d0$l) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.d0$l) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.d0$l) self).e;
                    o0 = ((api.I2.d0) o0).s();
                    i0 = ((api.y.c) o0).d2();
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.I2.d0$l) self).e;
                    o0 = ((api.I2.d0) o0).s();
                    i0 = ((api.y.c) o0).i3();
                    if (i0 == 0) { block = 10; continue; }
                case 2:
                    o0 = ((api.I2.d0$l) self).e;
                    o0 = ((api.I2.d0) o0).s();
                    o0 = ((api.y.c) o0).V5();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.o1.b.class);
                    o2 = ((api.o1.b) o2).c();
                    i2 = ((api.o1.a) o2).a();
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = ((api.I2.d0$l) self).e;
                    o1 = api.I2.d0$i.DnsFilters;
                    api.I2.d0.k(o0, o1);
                    o0 = ((api.I2.d0$l) self).e;
                    o0 = ((api.I2.d0) o0).t();
                    o1 = api.I2.d0$d$c.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = ((api.I2.d0$l) self).e;
                    o0 = ((api.I2.d0) o0).D();
                    o1 = api.I2.d0$l$a.$allocate();
                    o2 = ((api.I2.d0$l) self).e;
                    ((api.I2.d0$l$a) o1).$init(o2);
                    o2 = "dns-filters-forced-with-locales";
                    ((api.M3.c) o0).c(o2, o1);
                    return;
                case 10:
                    o0 = ((api.I2.d0$l) self).e;
                    o0 = ((api.I2.d0) o0).t();
                    o1 = api.I2.d0$d$a.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
