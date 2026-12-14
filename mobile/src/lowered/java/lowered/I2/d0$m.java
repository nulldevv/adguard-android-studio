package lowered.I2;

/** I2.d0$m */
public final class d0$m {
    /** LI2/d0; */
    public Object e;

    /** <init>(LI2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.d0$m) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.d0$m) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.d0$m) self).e;
                    o0 = ((api.I2.d0) o0).z();
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    o0 = api.K0.a$b.a(o0, o2, o2, i1, o2);
                    i0 = api.M0.a.a(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.I2.d0$m) self).e;
                    o0 = ((api.I2.d0) o0).v();
                    i0 = ((api.C.d) o0).V0();
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.I2.d0$m) self).e;
                    o0 = ((api.I2.d0) o0).v();
                    o0 = ((api.C.d) o0).U8();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.C.a.class);
                    i3 = ((api.C.a) o3).b();
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    o2 = o1;
                case 6:
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = ((api.I2.d0$m) self).e;
                    o1 = api.I2.d0$i.Extensions;
                    api.I2.d0.k(o0, o1);
                    l0 = api.java.lang.System.currentTimeMillis();
                    o2 = ((api.I2.d0$m) self).e;
                    o2 = ((api.I2.d0) o2).u();
                    o3 = api.I2.d0$e$c.a;
                    ((api.androidx.lifecycle.MutableLiveData) o2).postValue(o3);
                    o2 = ((api.I2.d0$m) self).e;
                    o2 = ((api.I2.d0) o2).D();
                    o3 = api.I2.d0$m$a.$allocate();
                    o4 = ((api.I2.d0$m) self).e;
                    ((api.I2.d0$m$a) o3).$init(o4, l0);
                    o0 = "userscripts";
                    ((api.M3.c) o2).c(o0, o3);
                    return;
                case 9:
                    o0 = ((api.I2.d0$m) self).e;
                    o0 = ((api.I2.d0) o0).u();
                    o1 = api.I2.d0$e$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
