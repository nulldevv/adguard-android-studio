package lowered.I2;

/** I2.f$i */
public final class f$i {
    /** LI2/f; */
    public Object e;

    /** <init>(LI2/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.f$i) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.f$i) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.f$i) self).e;
                    o0 = api.I2.f.s(o0);
                    o0 = ((api.Y4.a) o0).b();
                    o0 = ((api.m3.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.f$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.I2.f$a) o0).d();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == null) { block = 18; continue; }
                case 6:
                    o0 = ((api.I2.f$a) o0).f();
                    if (o0 == null) { block = 18; continue; }
                case 7:
                    o0 = ((api.C5.a) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 18; continue; }
                case 8:
                    o0 = api.N8.o.c1(o0);
                    o0 = ((api.java.lang.Object) o0).$toString();
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    o1 = ((api.I2.f$i) self).e;
                    o1 = api.I2.f.q(o1);
                    if (o1 == null) { block = 18; continue; }
                case 11:
                    o1 = ((api.T2.c) o1).J0();
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    o2 = api.I2.f$i$a.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 1;
                    if (i1 == i2) { block = 17; continue; }
                case 14:
                    i2 = 2;
                    if (i1 == i2) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    o1 = ((api.I2.f$i) self).e;
                    o1 = api.I2.f.p(o1);
                    ((api.y.c) o1).h0(o0);
                    block = 18; continue;
                case 17:
                    o1 = ((api.I2.f$i) self).e;
                    o1 = api.I2.f.r(o1);
                    ((api.com.adguard.android.management.filtering.a) o1).h0(o0);
                case 18:
                    return;
            }
        }
    }
}
