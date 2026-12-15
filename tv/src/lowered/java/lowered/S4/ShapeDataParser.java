package lowered.S4;

/** ShapeDataParser.java (S4.H) */
public final class ShapeDataParser {
    /** LS4/H; */
    public static Object a;
    /** LT4/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.S4.ShapeDataParser.$allocate();
        ((api.S4.ShapeDataParser) o0).$init();
        api.S4.ShapeDataParser.a = o0;
        o0 = "i";
        o1 = "o";
        o2 = "c";
        o3 = "v";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.ShapeDataParser.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LT4/c;F)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.S4.ShapeDataParser) self).b(arg1, Float.intBitsToFloat(bits2));
        return arg1;
    }

    /** b(LT4/c;F)LP4/n; */
    public static Object b(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA2 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T4.JsonReader) arg1).J();
                    o1 = api.T4.JsonReader$b.BEGIN_ARRAY;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.T4.JsonReader) arg1).i();
                case 2:
                    ((api.T4.JsonReader) arg1).l();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                    o3 = o2;
                    i4 = i1;
                case 3:
                    i5 = ((api.T4.JsonReader) arg1).o();
                    i6 = 1;
                    if (i5 == 0) { block = 13; continue; }
                case 4:
                    o5 = api.S4.ShapeDataParser.b;
                    i5 = ((api.T4.JsonReader) arg1).S(o5);
                    if (i5 == 0) { block = 12; continue; }
                case 5:
                    if (i5 == i6) { block = 11; continue; }
                case 6:
                    i6 = 2;
                    if (i5 == i6) { block = 10; continue; }
                case 7:
                    i6 = 3;
                    if (i5 == i6) { block = 9; continue; }
                case 8:
                    ((api.T4.JsonReader) arg1).T();
                    ((api.T4.JsonReader) arg1).w();
                    block = 3; continue;
                case 9:
                    o3 = api.S4.JsonUtils.f(arg1, Float.intBitsToFloat(bits2));
                    block = 3; continue;
                case 10:
                    o2 = api.S4.JsonUtils.f(arg1, Float.intBitsToFloat(bits2));
                    block = 3; continue;
                case 11:
                    o0 = api.S4.JsonUtils.f(arg1, Float.intBitsToFloat(bits2));
                    block = 3; continue;
                case 12:
                    i4 = ((api.T4.JsonReader) arg1).u();
                    block = 3; continue;
                case 13:
                    ((api.T4.JsonReader) arg1).j();
                    oA2 = ((api.T4.JsonReader) arg1).J();
                    o5 = api.T4.JsonReader$b.END_ARRAY;
                    if (oA2 != o5) { block = 15; continue; }
                case 14:
                    ((api.T4.JsonReader) arg1).m();
                case 15:
                    if (o0 == null) { block = 26; continue; }
                case 16:
                    if (o2 == null) { block = 26; continue; }
                case 17:
                    if (o3 == null) { block = 26; continue; }
                case 18:
                    iA1 = ((api.java.util.List) o0).isEmpty();
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.P4.ShapeData.$allocate();
                    oA2 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) oA2).$init();
                    o0 = api.java.util.Collections.emptyList();
                    ((api.P4.ShapeData) arg1).$init(oA2, i1, o0);
                    return arg1;
                case 20:
                    iA1 = ((api.java.util.List) o0).size();
                    oA2 = ((api.java.util.List) o0).get(i1);
                    oA2 = bridge.Runtime.cast(oA2, api.android.graphics.PointF.class);
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init(iA1);
                    i7 = i6;
                case 21:
                    if (i7 >= iA1) { block = 23; continue; }
                case 22:
                    o8 = ((api.java.util.List) o0).get(i7);
                    o8 = bridge.Runtime.cast(o8, api.android.graphics.PointF.class);
                    i9 = i7 + -1;
                    o10 = ((api.java.util.List) o0).get(i9);
                    o10 = bridge.Runtime.cast(o10, api.android.graphics.PointF.class);
                    o9 = ((api.java.util.List) o3).get(i9);
                    o9 = bridge.Runtime.cast(o9, api.android.graphics.PointF.class);
                    o11 = ((api.java.util.List) o2).get(i7);
                    o11 = bridge.Runtime.cast(o11, api.android.graphics.PointF.class);
                    o9 = api.U4.MiscUtils.a(o10, o9);
                    o10 = api.U4.MiscUtils.a(o8, o11);
                    o11 = api.N4.CubicCurveData.$allocate();
                    ((api.N4.CubicCurveData) o11).$init(o9, o10, o8);
                    ((api.java.util.List) o5).add(o11);
                    i7 = i7 + 1;
                    block = 21; continue;
                case 23:
                    if (i4 == 0) { block = 25; continue; }
                case 24:
                    o7 = ((api.java.util.List) o0).get(i1);
                    o7 = bridge.Runtime.cast(o7, api.android.graphics.PointF.class);
                    iA1 = iA1 - i6;
                    o0 = ((api.java.util.List) o0).get(iA1);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.PointF.class);
                    arg1 = ((api.java.util.List) o3).get(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.PointF.class);
                    o1 = ((api.java.util.List) o2).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    arg1 = api.U4.MiscUtils.a(o0, arg1);
                    o0 = api.U4.MiscUtils.a(o7, o1);
                    o1 = api.N4.CubicCurveData.$allocate();
                    ((api.N4.CubicCurveData) o1).$init(arg1, o0, o7);
                    ((api.java.util.List) o5).add(o1);
                case 25:
                    arg1 = api.P4.ShapeData.$allocate();
                    ((api.P4.ShapeData) arg1).$init(oA2, i4, o5);
                    return arg1;
                case 26:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Shape data was missing information.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }
}
