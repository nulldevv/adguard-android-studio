package lowered.I2;

/** I2.d0$o$a */
public final class d0$o$a {
    /** LI2/d0; */
    public Object e;

    /** <init>(LI2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.d0$o$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LM3/d;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$f ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.filtering.a$f.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.I2.d0$g$a.a;
                    block = 14; continue;
                case 5:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$f$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.I2.d0$g$c.a;
                    block = 14; continue;
                case 7:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$f$a ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.filtering.a$f$a.class);
                    arg1 = ((api.com.adguard.android.management.filtering.a$f$a) arg1).a();
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$e$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.I2.d0$g$e.a;
                    block = 14; continue;
                case 10:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$e$c ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.I2.d0$g$f.a;
                    block = 14; continue;
                case 12:
                    o0 = api.com.adguard.android.management.filtering.a$e$a.a;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 17; continue; }
                case 13:
                    arg1 = api.I2.d0$g$a.a;
                case 14:
                    o0 = ((api.I2.d0$o$a) self).e;
                    o0 = ((api.I2.d0) o0).B();
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(arg1);
                    iA1 = (arg1 instanceof api.I2.d0$g$c ? 1 : 0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.I2.d0$o$a) self).e;
                    o0 = api.I2.d0$i.Safebrowsing;
                    api.I2.d0.j(arg1, o0);
                case 16:
                    return;
                case 17:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 18:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.M3.d.class);
        ((api.I2.d0$o$a) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
