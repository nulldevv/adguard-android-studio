package lowered.H2;

/** H2.h */
public final class h {
    /** LH2/h; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.H2.h.$allocate();
        ((api.H2.h) o0).$init();
        api.H2.h.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;III)Ljava/util/List; */
    public static Object a(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "values";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg2 = api.z7.l.c(arg2, i0);
                    if (arg2 != 0) { block = 7; continue; }
                case 3:
                    iA1 = ((api.java.util.List) arg1).size();
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init(iA1);
                    arg3 = i0;
                case 4:
                    if (arg3 >= iA1) { block = 6; continue; }
                case 5:
                    arg4 = api.H2.c.b(i0);
                    oA4 = api.H2.c.a(arg4);
                    ((api.java.util.ArrayList) oA2).add(oA4);
                    arg3 = arg3 + 1;
                    block = 4; continue;
                case 6:
                    return oA2;
                case 7:
                    arg1 = ((api.H2.h) self).b(arg1, arg2, arg3, arg4);
                    oA3 = ((api.H2.h$a) arg1).a();
                    arg1 = ((api.H2.h$a) arg1).b();
                    arg4 = api.f7.q.T0(oA3);
                    arg2 = arg2 - arg4;
                    arg1 = ((api.H2.h) self).c(arg1, arg2);
                    oA2 = ((api.java.lang.Iterable) oA3).iterator();
                    oA4 = ((api.java.lang.Iterable) arg1).iterator();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    arg3 = api.f7.q.x(oA3, i1);
                    iA1 = api.f7.q.x(arg1, i1);
                    iA1 = api.java.lang.Math.min(arg3, iA1);
                    ((api.java.util.ArrayList) o0).$init(iA1);
                case 8:
                    iA1 = ((api.java.util.Iterator) oA2).hasNext();
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    iA1 = ((api.java.util.Iterator) oA4).hasNext();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.java.util.Iterator) oA2).next();
                    oA3 = ((api.java.util.Iterator) oA4).next();
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Number.class);
                    arg3 = ((api.java.lang.Number) oA3).intValue();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    iA1 = iA1 + arg3;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    ((api.java.util.ArrayList) o0).add(arg1);
                    block = 8; continue;
                case 11:
                    arg1 = api.java.util.ArrayList.$allocate();
                    arg2 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) arg1).$init(arg2);
                    oA2 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    arg3 = ((api.java.util.Iterator) oA2).hasNext();
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    oA3 = ((api.java.util.Iterator) oA2).next();
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Number.class);
                    arg3 = ((api.java.lang.Number) oA3).intValue();
                    arg3 = api.H2.c.b(arg3);
                    oA3 = api.H2.c.a(arg3);
                    ((api.java.util.Collection) arg1).add(oA3);
                    block = 12; continue;
                case 14:
                    return arg1;
            }
        }
    }

    /** b(Ljava/util/List;III)LH2/h$a; */
    public static Object b(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i4 = i3;
                    block = 8; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                    i4 = i3;
                case 4:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    l5 = ((api.java.lang.Number) o5).longValue();
                    i5 = Long.compare(l5, l1);
                    if (i5 <= 0) { block = 4; continue; }
                case 6:
                    i4 = i4 + 1;
                    if (i4 >= 0) { block = 4; continue; }
                case 7:
                    api.f7.q.v();
                    block = 4; continue;
                case 8:
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 - i4;
                    if (i4 == 0) { block = 24; continue; }
                case 9:
                    i5 = i0 * arg4;
                    if (i5 < arg2) { block = 11; continue; }
                case 10:
                    block = 24; continue;
                case 11:
                    i0 = i0 * arg4;
                    arg2 = arg2 - i0;
                    i4 = i4 * arg3;
                    if (arg2 < i4) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    arg3 = i3;
                case 14:
                    oA2 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i3 = api.f7.q.x(arg1, i0);
                    ((api.java.util.ArrayList) oA2).$init(i3);
                    o3 = ((api.java.lang.Iterable) arg1).iterator();
                case 15:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 20; continue; }
                case 16:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    l4 = ((api.java.lang.Number) o4).longValue();
                    i4 = Long.compare(l4, l1);
                    if (i4 <= 0) { block = 18; continue; }
                case 17:
                    i4 = arg3;
                    block = 19; continue;
                case 18:
                    i4 = arg4;
                case 19:
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Collection) oA2).add(o4);
                    block = 15; continue;
                case 20:
                    oA3 = api.java.util.ArrayList.$allocate();
                    arg4 = api.f7.q.x(arg1, i0);
                    ((api.java.util.ArrayList) oA3).$init(arg4);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 21:
                    arg4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg4 == 0) { block = 23; continue; }
                case 22:
                    oA4 = ((api.java.util.Iterator) arg1).next();
                    oA4 = bridge.Runtime.cast(oA4, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) oA4).longValue();
                    l3 = api.z7.l.d(l3, l1);
                    oA4 = api.java.lang.Long.valueOf(l3);
                    ((api.java.util.Collection) oA3).add(oA4);
                    block = 21; continue;
                case 23:
                    arg1 = api.H2.h$a.$allocate();
                    ((api.H2.h$a) arg1).$init(oA2, oA3);
                    return arg1;
                case 24:
                    arg2 = ((api.java.util.List) arg1).size();
                    oA3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA3).$init(arg2);
                    arg4 = i3;
                case 25:
                    if (arg4 >= arg2) { block = 27; continue; }
                case 26:
                    o0 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.ArrayList) oA3).add(o0);
                    arg4 = arg4 + 1;
                    block = 25; continue;
                case 27:
                    iA1 = ((api.java.util.List) arg1).size();
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init(iA1);
                case 28:
                    if (i3 >= iA1) { block = 30; continue; }
                case 29:
                    l0 = 1L;
                    oA4 = api.java.lang.Long.valueOf(l0);
                    ((api.java.util.ArrayList) oA2).add(oA4);
                    i3 = i3 + 1;
                    block = 28; continue;
                case 30:
                    arg1 = api.H2.h$a.$allocate();
                    ((api.H2.h$a) arg1).$init(oA3, oA2);
                    return arg1;
            }
        }
    }

    /** c(Ljava/util/List;I)Ljava/util/List; */
    public static Object c(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, iA1 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = api.java.lang.Integer.valueOf(i0);
                    if (arg2 > 0) { block = 5; continue; }
                case 1:
                    iA1 = ((api.java.util.List) arg1).size();
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init(iA1);
                case 2:
                    if (i0 >= iA1) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) oA2).add(o1);
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    return oA2;
                case 5:
                    o2 = ((api.java.lang.Iterable) arg1).iterator();
                    l3 = 0L;
                    l5 = l3;
                case 6:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
                    l7 = ((api.java.lang.Number) o7).longValue();
                    l7 = Double.doubleToRawLongBits((double) l7);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(l7));
                    block = 6; continue;
                case 8:
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l3));
                    if (i2 > 0) { block = 13; continue; }
                case 9:
                    iA1 = ((api.java.util.List) arg1).size();
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init(iA1);
                case 10:
                    if (i0 >= iA1) { block = 12; continue; }
                case 11:
                    ((api.java.util.ArrayList) oA2).add(o1);
                    i0 = i0 + 1;
                    block = 10; continue;
                case 12:
                    return oA2;
                case 13:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 14:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) o3).longValue();
                    l7 = Double.doubleToRawLongBits((double) arg2);
                    l3 = Double.doubleToRawLongBits((double) l3);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l5));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l3));
                    o3 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l7));
                    ((api.java.util.Collection) o1).add(o3);
                    block = 14; continue;
                case 16:
                    arg1 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) arg1).$init(i3);
                    o3 = ((api.java.lang.Iterable) o1).iterator();
                case 17:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    l4 = Double.doubleToRawLongBits(((api.java.lang.Number) o4).doubleValue());
                    i4 = (int) Double.longBitsToDouble(l4);
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Collection) arg1).add(o4);
                    block = 17; continue;
                case 19:
                    i3 = api.f7.q.T0(arg1);
                    arg2 = arg2 - i3;
                    o3 = api.f7.q.n(o1);
                    o4 = api.H2.h$b.$allocate();
                    ((api.H2.h$b) o4).$init(o1, arg1);
                    o1 = api.f7.q.S0(o3, o4);
                    oA2 = api.f7.q.U0(o1, arg2);
                    oA2 = api.f7.q.d1(oA2);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 20:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 26; continue; }
                case 21:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    i3 = i0 + 1;
                    if (i0 >= 0) { block = 23; continue; }
                case 22:
                    api.f7.q.w();
                case 23:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i0 = ((api.java.util.Set) oA2).contains(o0);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    i2 = i2 + 1;
                case 25:
                    o0 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o0);
                    i0 = i3;
                    block = 20; continue;
                case 26:
                    return o1;
            }
        }
    }
}
