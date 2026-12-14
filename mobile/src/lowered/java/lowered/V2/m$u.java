package lowered.V2;

/** V2.m$u */
public final class m$u {
    /** LV2/m; */
    public Object e;

    /** <init>(LV2/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.V2.m$u) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.m$u) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i4 = 0;
        long l1 = 0L, l3 = 0L, l11 = 0L;
        o0 = ((api.V2.m$u) self).e;
        o0 = api.V2.m.h(o0);
        o5 = ((api.j1.c) o0).F2();
        o0 = ((api.V2.m$u) self).e;
        o0 = api.V2.m.d(o0);
        o1 = api.L5.d.$allocate();
        ((api.L5.d) o1).$init();
        o0 = ((api.p.a) o0).t(o1);
        l1 = Double.doubleToRawLongBits(((api.p.b) o0).i());
        l3 = Double.doubleToRawLongBits(((api.p.b) o0).c());
        l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l3));
        o0 = ((api.V2.m$u) self).e;
        o0 = api.V2.m.g(o0);
        o1 = api.g.e.b(o5);
        o3 = ((api.c1.n) o0).D(o1);
        o0 = ((api.V2.m$u) self).e;
        o0 = api.V2.m.g(o0);
        o1 = api.g.e.b(o5);
        i2 = 0;
        o2 = null;
        i4 = 2;
        o4 = api.c1.n.F(o0, o1, o2, i4, o2);
        o0 = ((api.V2.m$u) self).e;
        o0 = api.V2.m.g(o0);
        o1 = api.g.e.b(o5);
        o2 = ((api.c1.n) o0).I(o1);
        o0 = ((api.V2.m$u) self).e;
        o0 = api.V2.m.e(o0);
        o1 = ((api.V2.m$u) self).e;
        o6 = api.V2.m.h(o1);
        o6 = ((api.j1.c) o6).n3();
        o7 = ((api.V2.m$u) self).e;
        o7 = api.V2.m.h(o7);
        o7 = ((api.j1.c) o7).V1();
        o8 = ((api.V2.m$u) self).e;
        o8 = api.V2.m.h(o8);
        o8 = ((api.j1.c) o8).s();
        o9 = ((api.V2.m$u) self).e;
        o9 = api.V2.m.h(o9);
        o9 = ((api.j1.c) o9).d1();
        o10 = ((api.V2.m$u) self).e;
        o10 = api.V2.m.h(o10);
        o10 = ((api.j1.c) o10).q0();
        o1 = api.V2.m.c(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, Double.longBitsToDouble(l11));
        ((api.C5.b) o0).e(o1);
        o0 = ((api.V2.m$u) self).e;
        o0 = ((api.V2.m) o0).l();
        o1 = ((api.V2.m$u) self).e;
        o1 = api.V2.m.e(o1);
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }
}
