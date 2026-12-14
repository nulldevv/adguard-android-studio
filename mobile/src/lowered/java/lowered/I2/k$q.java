package lowered.I2;

/** I2.k$q */
public final class k$q {
    public boolean e;
    /** LI2/k; */
    public Object i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    /** <init>(ZLI2/k;ZZZZ)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object oA1 = null;
        ((api.I2.k$q) self).e = arg1;
        ((api.I2.k$q) self).i = arg2;
        ((api.I2.k$q) self).j = arg3;
        ((api.I2.k$q) self).k = arg4;
        ((api.I2.k$q) self).l = arg5;
        ((api.I2.k$q) self).m = arg6;
        arg1 = 0;
        oA1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(arg1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.k$q) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.k$q) self).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.k$q) self).i;
                    o0 = api.I2.k.f(o0);
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).X4();
                    ((api.m3.s) o0).c();
                case 2:
                    i0 = ((api.I2.k$q) self).j;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.I2.k$q) self).i;
                    o0 = api.I2.k.f(o0);
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).s9();
                    ((api.m3.s) o0).c();
                case 4:
                    i0 = ((api.I2.k$q) self).k;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.I2.k$q) self).i;
                    o0 = api.I2.k.h(o0);
                    o0 = ((api.J.i) o0).i7();
                    ((api.m3.s) o0).c();
                case 6:
                    i0 = ((api.I2.k$q) self).l;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.I2.k$q) self).i;
                    o0 = api.I2.k.i(o0);
                    o0 = ((api.I0.d) o0).f6();
                    ((api.m3.s) o0).c();
                case 8:
                    i0 = ((api.I2.k$q) self).m;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.I2.k$q) self).i;
                    o0 = api.I2.k.g(o0);
                    ((api.H.x) o0).V9();
                case 10:
                    o0 = ((api.I2.k$q) self).i;
                    api.I2.k.o(o0);
                    return;
            }
        }
    }
}
