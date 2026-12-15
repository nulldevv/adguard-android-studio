package lowered.H2;

/** StackedBarWidthCalculator.kt (H2.h) */
public final class StackedBarWidthCalculator {
    /** LH2/h; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.H2.StackedBarWidthCalculator.$allocate();
        ((api.H2.StackedBarWidthCalculator) o0).$init();
        api.H2.StackedBarWidthCalculator.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;III)Ljava/util/List; */
    public static Object a(Object self, Object values, int availableWidth, int minPositiveWidth, int zeroWidth) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "values";
                    api.kotlin.jvm.internal.Intrinsics.g(values, o0);
                    i0 = ((api.java.util.List) values).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    values = api.f7.q.m();
                    return values;
                case 2:
                    i0 = 0;
                    o0 = null;
                    availableWidth = api.z7.l.c(availableWidth, i0);
                    if (availableWidth != 0) { block = 7; continue; }
                case 3:
                    iA1 = ((api.java.util.List) values).size();
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init(iA1);
                    minPositiveWidth = i0;
                case 4:
                    if (minPositiveWidth >= iA1) { block = 6; continue; }
                case 5:
                    zeroWidth = api.H2.Pixels.b(i0);
                    oA4 = api.H2.Pixels.a(zeroWidth);
                    ((api.java.util.ArrayList) oA2).add(oA4);
                    minPositiveWidth = minPositiveWidth + 1;
                    block = 4; continue;
                case 6:
                    return oA2;
                case 7:
                    values = ((api.H2.StackedBarWidthCalculator) self).b(values, availableWidth, minPositiveWidth, zeroWidth);
                    oA3 = ((api.H2.StackedBarWidthCalculator$a) values).a();
                    values = ((api.H2.StackedBarWidthCalculator$a) values).b();
                    zeroWidth = api.f7.q.T0(oA3);
                    availableWidth = availableWidth - zeroWidth;
                    values = ((api.H2.StackedBarWidthCalculator) self).c(values, availableWidth);
                    oA2 = ((api.java.lang.Iterable) oA3).iterator();
                    oA4 = ((api.java.lang.Iterable) values).iterator();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    minPositiveWidth = api.f7.q.x(oA3, i1);
                    iA1 = api.f7.q.x(values, i1);
                    iA1 = api.java.lang.Math.min(minPositiveWidth, iA1);
                    ((api.java.util.ArrayList) o0).$init(iA1);
                case 8:
                    iA1 = ((api.java.util.Iterator) oA2).hasNext();
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    iA1 = ((api.java.util.Iterator) oA4).hasNext();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    values = ((api.java.util.Iterator) oA2).next();
                    oA3 = ((api.java.util.Iterator) oA4).next();
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Number.class);
                    minPositiveWidth = ((api.java.lang.Number) oA3).intValue();
                    values = bridge.Runtime.cast(values, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) values).intValue();
                    iA1 = iA1 + minPositiveWidth;
                    values = api.java.lang.Integer.valueOf(iA1);
                    ((api.java.util.ArrayList) o0).add(values);
                    block = 8; continue;
                case 11:
                    values = api.java.util.ArrayList.$allocate();
                    availableWidth = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) values).$init(availableWidth);
                    oA2 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    minPositiveWidth = ((api.java.util.Iterator) oA2).hasNext();
                    if (minPositiveWidth == 0) { block = 14; continue; }
                case 13:
                    oA3 = ((api.java.util.Iterator) oA2).next();
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Number.class);
                    minPositiveWidth = ((api.java.lang.Number) oA3).intValue();
                    minPositiveWidth = api.H2.Pixels.b(minPositiveWidth);
                    oA3 = api.H2.Pixels.a(minPositiveWidth);
                    ((api.java.util.Collection) values).add(oA3);
                    block = 12; continue;
                case 14:
                    return values;
            }
        }
    }

    /** b(Ljava/util/List;III)LH2/h$a; */
    public static Object b(Object self, Object values, int available, int minPositive, int zeroWidth) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (values instanceof api.java.util.Collection ? 1 : 0);
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) values).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i4 = i3;
                    block = 8; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) values).iterator();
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
                    i0 = ((api.java.util.List) values).size();
                    i0 = i0 - i4;
                    if (i4 == 0) { block = 24; continue; }
                case 9:
                    i5 = i0 * zeroWidth;
                    if (i5 < available) { block = 11; continue; }
                case 10:
                    block = 24; continue;
                case 11:
                    i0 = i0 * zeroWidth;
                    available = available - i0;
                    i4 = i4 * minPositive;
                    if (available < i4) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    minPositive = i3;
                case 14:
                    oA2 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i3 = api.f7.q.x(values, i0);
                    ((api.java.util.ArrayList) oA2).$init(i3);
                    o3 = ((api.java.lang.Iterable) values).iterator();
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
                    i4 = minPositive;
                    block = 19; continue;
                case 18:
                    i4 = zeroWidth;
                case 19:
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Collection) oA2).add(o4);
                    block = 15; continue;
                case 20:
                    oA3 = api.java.util.ArrayList.$allocate();
                    zeroWidth = api.f7.q.x(values, i0);
                    ((api.java.util.ArrayList) oA3).$init(zeroWidth);
                    values = ((api.java.lang.Iterable) values).iterator();
                case 21:
                    zeroWidth = ((api.java.util.Iterator) values).hasNext();
                    if (zeroWidth == 0) { block = 23; continue; }
                case 22:
                    oA4 = ((api.java.util.Iterator) values).next();
                    oA4 = bridge.Runtime.cast(oA4, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) oA4).longValue();
                    l3 = api.z7.l.d(l3, l1);
                    oA4 = api.java.lang.Long.valueOf(l3);
                    ((api.java.util.Collection) oA3).add(oA4);
                    block = 21; continue;
                case 23:
                    values = api.H2.StackedBarWidthCalculator$a.$allocate();
                    ((api.H2.StackedBarWidthCalculator$a) values).$init(oA2, oA3);
                    return values;
                case 24:
                    available = ((api.java.util.List) values).size();
                    oA3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA3).$init(available);
                    zeroWidth = i3;
                case 25:
                    if (zeroWidth >= available) { block = 27; continue; }
                case 26:
                    o0 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.ArrayList) oA3).add(o0);
                    zeroWidth = zeroWidth + 1;
                    block = 25; continue;
                case 27:
                    iA1 = ((api.java.util.List) values).size();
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
                    values = api.H2.StackedBarWidthCalculator$a.$allocate();
                    ((api.H2.StackedBarWidthCalculator$a) values).$init(oA3, oA2);
                    return values;
            }
        }
    }

    /** c(Ljava/util/List;I)Ljava/util/List; */
    public static Object c(Object self, Object weights, int total) throws Throwable {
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
                    if (total > 0) { block = 5; continue; }
                case 1:
                    iA1 = ((api.java.util.List) weights).size();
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
                    o2 = ((api.java.lang.Iterable) weights).iterator();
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
                    iA1 = ((api.java.util.List) weights).size();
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
                    i3 = api.f7.q.x(weights, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    weights = ((api.java.lang.Iterable) weights).iterator();
                case 14:
                    i3 = ((api.java.util.Iterator) weights).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    o3 = ((api.java.util.Iterator) weights).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) o3).longValue();
                    l7 = Double.doubleToRawLongBits((double) total);
                    l3 = Double.doubleToRawLongBits((double) l3);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l5));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l3));
                    o3 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l7));
                    ((api.java.util.Collection) o1).add(o3);
                    block = 14; continue;
                case 16:
                    weights = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) weights).$init(i3);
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
                    ((api.java.util.Collection) weights).add(o4);
                    block = 17; continue;
                case 19:
                    i3 = api.f7.q.T0(weights);
                    total = total - i3;
                    o3 = api.f7.q.n(o1);
                    o4 = api.H2.Comparisons$b.$allocate();
                    ((api.H2.Comparisons$b) o4).$init(o1, weights);
                    o1 = api.f7.q.S0(o3, o4);
                    oA2 = api.f7.q.U0(o1, total);
                    oA2 = api.f7.q.d1(oA2);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(weights, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    weights = ((api.java.lang.Iterable) weights).iterator();
                case 20:
                    i2 = ((api.java.util.Iterator) weights).hasNext();
                    if (i2 == 0) { block = 26; continue; }
                case 21:
                    o2 = ((api.java.util.Iterator) weights).next();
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
