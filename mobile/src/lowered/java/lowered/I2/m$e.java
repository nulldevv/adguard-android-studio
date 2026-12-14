package lowered.I2;

/** I2.m$e */
public final class m$e {
    /** LI2/m; */
    public Object e;

    /** <init>(LI2/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.m$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.m$e) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.m$e) self).e;
                    o0 = api.I2.m.e(o0);
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.m$b.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.I2.m$e) self).e;
                    o1 = ((api.I2.m) o1).t();
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    return;
                case 2:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init();
                    o2 = ((api.I2.m$e) self).e;
                    o2 = api.I2.m.f(o2);
                    o2 = ((api.G.n) o2).ic();
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.e7.n.class);
                    o4 = ((api.e7.n) o4).d();
                    o4 = bridge.Runtime.cast(o4, api.G.h.class);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 3; continue;
                case 5:
                    i2 = 500;
                    o2 = api.f7.q.U0(o3, i2);
                    o10 = ((api.I2.m$e) self).e;
                    o11 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o11).hasNext();
                    if (i2 == 0) { block = 22; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o11).next();
                    o2 = bridge.Runtime.cast(o2, api.G.h.class);
                    i3 = (o2 instanceof api.G.h$c ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o2 = bridge.Runtime.cast(o2, api.G.h$c.class);
                    api.I2.m.h(o10, o2, o8, o0);
                    block = 6; continue;
                case 9:
                    i3 = (o2 instanceof api.G.h$d ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o2 = bridge.Runtime.cast(o2, api.G.h$d.class);
                    api.I2.m.i(o10, o2, o8, o0);
                    block = 6; continue;
                case 11:
                    i3 = (o2 instanceof api.G.h$f ? 1 : 0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o2 = bridge.Runtime.cast(o2, api.G.h$f.class);
                    api.I2.m.j(o10, o2, o8, o0);
                    block = 6; continue;
                case 13:
                    i3 = (o2 instanceof api.G.h$h ? 1 : 0);
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.G.h$h.class);
                    api.I2.m.k(o10, o2, o8, o0);
                    block = 6; continue;
                case 15:
                    i3 = (o2 instanceof api.G.h$s ? 1 : 0);
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o2 = bridge.Runtime.cast(o2, api.G.h$s.class);
                    api.I2.m.m(o10, o2, o8, o0);
                    block = 6; continue;
                case 17:
                    i3 = (o2 instanceof api.G.h$o ? 1 : 0);
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.G.h$o.class);
                    o2 = o10;
                    o4 = o8;
                    o5 = o0;
                    o6 = o9;
                    o7 = o1;
                    api.I2.m.l(o2, o3, o4, o5, o6, o7);
                    block = 6; continue;
                case 19:
                    i3 = (o2 instanceof api.G.h$k ? 1 : 0);
                    if (i3 != 0) { block = 6; continue; }
                case 20:
                    i3 = (o2 instanceof api.G.h$n ? 1 : 0);
                    if (i3 != 0) { block = 6; continue; }
                case 21:
                    i2 = (o2 instanceof api.G.h$r ? 1 : 0);
                    block = 6; continue;
                case 22:
                    o0 = ((api.I2.m$e) self).e;
                    o0 = ((api.I2.m) o0).t();
                    o1 = api.I2.m$b.$allocate();
                    ((api.I2.m$b) o1).$init(o8, o9);
                    o2 = ((api.I2.m$e) self).e;
                    o2 = api.I2.m.e(o2);
                    ((api.C5.b) o2).e(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
