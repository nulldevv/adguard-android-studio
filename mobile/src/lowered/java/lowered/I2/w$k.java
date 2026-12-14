package lowered.I2;

/** I2.w$k */
public final class w$k {
    /** LI2/w; */
    public Object e;
    public boolean i;

    /** <init>(LI2/w;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.w$k) self).e = arg1;
        ((api.I2.w$k) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.w$k) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.w$k) self).e;
        o0 = api.I2.w.h(o0);
        i1 = ((api.I2.w$k) self).i;
        ((api.C.d) o0).M8(i1);
        o0 = ((api.I2.w$k) self).e;
        o0 = ((api.I2.p) o0).d();
        ((api.o2.m) o0).x();
        return;
    }
}
