package lowered.S4;

/** GradientColorParser.java (S4.o) */
public final class GradientColorParser {
    public int a;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.S4.GradientColorParser) self).a = arg1;
        return;
    }

    /** e([F[F)[F */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = i0 + i1;
                    o1 = new float[i0];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                    i5 = i4;
                case 5:
                    if (i2 >= i0) { block = 21; continue; }
                case 6:
                    i6 = java.lang.reflect.Array.getLength(arg1);
                    i7 = 0x7fc00000;
                    if (i4 >= i6) { block = 8; continue; }
                case 7:
                    i6 = Float.floatToRawIntBits(((float[]) arg1)[i4]);
                    block = 9; continue;
                case 8:
                    i6 = i7;
                case 9:
                    i8 = java.lang.reflect.Array.getLength(arg2);
                    if (i5 >= i8) { block = 11; continue; }
                case 10:
                    i7 = Float.floatToRawIntBits(((float[]) arg2)[i5]);
                case 11:
                    i8 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i7));
                    if (i8 != 0) { block = 19; continue; }
                case 12:
                    i8 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i8 >= 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    i8 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    if (i8 != 0) { block = 18; continue; }
                case 15:
                    i8 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(i6));
                    if (i8 >= 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i6);
                    i4 = i4 + 1;
                    i5 = i5 + 1;
                    i3 = i3 + 1;
                    block = 20; continue;
                case 18:
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i7);
                    i5 = i5 + 1;
                    block = 20; continue;
                case 19:
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i6);
                    i4 = i4 + 1;
                case 20:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 21:
                    if (i3 != 0) { block = 23; continue; }
                case 22:
                    return o1;
                case 23:
                    i0 = i0 - i3;
                    arg1 = api.java.util.Arrays.copyOf$3(o1, i0);
                    return arg1;
            }
        }
    }

    /** a(LT4/c;F)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.S4.GradientColorParser) self).f(arg1, Float.intBitsToFloat(bits2));
        return arg1;
    }

    /** b(LP4/d;Ljava/util/List;)LP4/d; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S4.GradientColorParser) self).a;
                    i0 = i0 * 4;
                    i1 = ((api.java.util.List) arg2).size();
                    if (i1 > i0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = ((api.P4.GradientColor) arg1).b();
                    o2 = ((api.P4.GradientColor) arg1).a();
                    i3 = ((api.java.util.List) arg2).size();
                    i3 = i3 - i0;
                    i3 = i3 / 2;
                    o4 = new float[i3];
                    o3 = new float[i3];
                    i5 = 0;
                    o5 = null;
                    i6 = i5;
                case 3:
                    i7 = ((api.java.util.List) arg2).size();
                    if (i0 >= i7) { block = 8; continue; }
                case 4:
                    i7 = i0 % 2;
                    if (i7 != 0) { block = 6; continue; }
                case 5:
                    o7 = ((api.java.util.List) arg2).get(i0);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Float.class);
                    i7 = Float.floatToRawIntBits(((api.java.lang.Float) o7).floatValue());
                    ((float[]) o4)[i6] = Float.intBitsToFloat(i7);
                    block = 7; continue;
                case 6:
                    o7 = ((api.java.util.List) arg2).get(i0);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Float.class);
                    i7 = Float.floatToRawIntBits(((api.java.lang.Float) o7).floatValue());
                    ((float[]) o3)[i6] = Float.intBitsToFloat(i7);
                    i6 = i6 + 1;
                case 7:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 8:
                    arg1 = ((api.P4.GradientColor) arg1).b();
                    arg1 = api.S4.GradientColorParser.e(arg1, o4);
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new int[iA2];
                case 9:
                    if (i5 >= iA2) { block = 18; continue; }
                case 10:
                    i6 = Float.floatToRawIntBits(((float[]) arg1)[i5]);
                    i7 = api.java.util.Arrays.binarySearch(o1, Float.intBitsToFloat(i6));
                    i8 = api.java.util.Arrays.binarySearch(o4, Float.intBitsToFloat(i6));
                    if (i7 < 0) { block = 14; continue; }
                case 11:
                    if (i8 <= 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i7 = ((int[]) o2)[i7];
                    i6 = ((api.S4.GradientColorParser) self).d(Float.intBitsToFloat(i6), i7, o4, o3);
                    ((int[]) o0)[i5] = i6;
                    block = 17; continue;
                case 14:
                    if (i8 >= 0) { block = 16; continue; }
                case 15:
                    i8 = i8 + 1;
                    i8 = -i8;
                case 16:
                    i7 = Float.floatToRawIntBits(((float[]) o3)[i8]);
                    i6 = ((api.S4.GradientColorParser) self).c(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o1, o2);
                    ((int[]) o0)[i5] = i6;
                case 17:
                    i5 = i5 + 1;
                    block = 9; continue;
                case 18:
                    arg2 = api.P4.GradientColor.$allocate();
                    ((api.P4.GradientColor) arg2).$init(arg1, o0);
                    return arg2;
            }
        }
    }

    /** c(FF[F[I)I */
    public static int c(Object self, float arg1, float arg2, Object arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 < i1) { block = 10; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((float[]) arg3)[i2]);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    i0 = 1;
                    i1 = i0;
                case 4:
                    i2 = java.lang.reflect.Array.getLength(arg3);
                    if (i1 >= i2) { block = 9; continue; }
                case 5:
                    i2 = Float.floatToRawIntBits(((float[]) arg3)[i1]);
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1));
                    if (i3 >= 0) { block = 8; continue; }
                case 6:
                    i3 = java.lang.reflect.Array.getLength(arg3);
                    i3 = i3 - i0;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
                    i0 = i1 + -1;
                    iA3 = Float.floatToRawIntBits(((float[]) arg3)[i0]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(iA3));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(iA3));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i2));
                    iA3 = ((int[]) arg4)[i1];
                    iA4 = ((int[]) arg4)[i0];
                    i0 = 0x437f0000;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
                    bits2 = (int) Float.intBitsToFloat(bits2);
                    i0 = api.android.graphics.Color.red(iA4);
                    i1 = api.android.graphics.Color.red(iA3);
                    i0 = api.U4.MiscUtils.j(i0, i1, Float.intBitsToFloat(bits1));
                    i1 = api.android.graphics.Color.green(iA4);
                    i2 = api.android.graphics.Color.green(iA3);
                    i1 = api.U4.MiscUtils.j(i1, i2, Float.intBitsToFloat(bits1));
                    iA4 = api.android.graphics.Color.blue(iA4);
                    iA3 = api.android.graphics.Color.blue(iA3);
                    bits1 = api.U4.MiscUtils.j(iA4, iA3, Float.intBitsToFloat(bits1));
                    bits1 = api.android.graphics.Color.argb(bits2, i0, i1, bits1);
                    return bits1;
                case 9:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Unreachable code.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 10:
                    bits1 = ((int[]) arg4)[i2];
                    return bits1;
            }
        }
    }

    /** d(FI[F[F)I */
    public static int d(Object self, float arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0x437f0000;
                    if (i0 < i1) { block = 14; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((float[]) arg3)[i2]);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    i0 = 1;
                    i1 = i0;
                case 4:
                    i2 = java.lang.reflect.Array.getLength(arg3);
                    if (i1 >= i2) { block = 13; continue; }
                case 5:
                    i2 = Float.floatToRawIntBits(((float[]) arg3)[i1]);
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1));
                    if (i4 >= 0) { block = 8; continue; }
                case 6:
                    i5 = java.lang.reflect.Array.getLength(arg3);
                    i5 = i5 - i0;
                    if (i1 == i5) { block = 8; continue; }
                case 7:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
                    if (i4 > 0) { block = 11; continue; }
                case 9:
                    bits1 = Float.floatToRawIntBits(((float[]) arg4)[i1]);
                case 10:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i3));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    block = 12; continue;
                case 11:
                    i0 = i1 + -1;
                    iA3 = Float.floatToRawIntBits(((float[]) arg3)[i0]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(iA3));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(iA3));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i2));
                    iA3 = Float.floatToRawIntBits(((float[]) arg4)[i0]);
                    iA4 = Float.floatToRawIntBits(((float[]) arg4)[i1]);
                    bits1 = Float.floatToRawIntBits(api.U4.MiscUtils.i(Float.intBitsToFloat(iA3), Float.intBitsToFloat(iA4), Float.intBitsToFloat(bits1)));
                    block = 10; continue;
                case 12:
                    iA3 = api.android.graphics.Color.red(arg2);
                    iA4 = api.android.graphics.Color.green(arg2);
                    arg2 = api.android.graphics.Color.blue(arg2);
                    bits1 = api.android.graphics.Color.argb(bits1, iA3, iA4, arg2);
                    return bits1;
                case 13:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Unreachable code.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 14:
                    bits1 = Float.floatToRawIntBits(((float[]) arg4)[i2]);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i3));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    iA3 = api.android.graphics.Color.red(arg2);
                    iA4 = api.android.graphics.Color.green(arg2);
                    arg2 = api.android.graphics.Color.blue(arg2);
                    bits1 = api.android.graphics.Color.argb(bits1, iA3, iA4, arg2);
                    return bits1;
            }
        }
    }

    /** f(LT4/c;F)LP4/d; */
    public static Object f(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l6 = 0L, l12 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.T4.JsonReader) arg1).J();
                    o3 = api.T4.JsonReader$b.BEGIN_ARRAY;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (o2 != o3) { block = 2; continue; }
                case 1:
                    i2 = i4;
                    block = 3; continue;
                case 2:
                    i2 = i5;
                case 3:
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    ((api.T4.JsonReader) arg1).i();
                case 5:
                    i3 = ((api.T4.JsonReader) arg1).o();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    l6 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg1).O());
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    ((api.java.util.List) o1).add(o3);
                    block = 5; continue;
                case 7:
                    i3 = ((api.java.util.List) o1).size();
                    i6 = 3;
                    i7 = 2;
                    i8 = 4;
                    if (i3 != i8) { block = 10; continue; }
                case 8:
                    o3 = ((api.java.util.List) o1).get(i5);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                    i9 = 0x3f800000;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i9));
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    i3 = 0;
                    o3 = null;
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    ((api.java.util.List) o1).set(i5, o3);
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i9));
                    ((api.java.util.List) o1).add(o3);
                    o3 = ((api.java.util.List) o1).get(i4);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    ((api.java.util.List) o1).add(o3);
                    o3 = ((api.java.util.List) o1).get(i7);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    ((api.java.util.List) o1).add(o3);
                    o3 = ((api.java.util.List) o1).get(i6);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    ((api.java.util.List) o1).add(o3);
                    ((api.S4.GradientColorParser) o0).a = i7;
                case 10:
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    ((api.T4.JsonReader) arg1).m();
                case 12:
                    i2 = ((api.S4.GradientColorParser) o0).a;
                    i3 = -1;
                    if (i2 != i3) { block = 14; continue; }
                case 13:
                    i2 = ((api.java.util.List) o1).size();
                    i2 = i2 / i8;
                    ((api.S4.GradientColorParser) o0).a = i2;
                case 14:
                    i2 = ((api.S4.GradientColorParser) o0).a;
                    o3 = new float[i2];
                    o2 = new int[i2];
                    i9 = i5;
                    i10 = i9;
                case 15:
                    i11 = ((api.S4.GradientColorParser) o0).a;
                    i11 = i11 * i8;
                    if (i5 >= i11) { block = 29; continue; }
                case 16:
                    i11 = i5 / 4;
                    o12 = ((api.java.util.List) o1).get(i5);
                    o12 = bridge.Runtime.cast(o12, api.java.lang.Float.class);
                    i12 = Float.floatToRawIntBits(((api.java.lang.Float) o12).floatValue());
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    i14 = i5 % 4;
                    if (i14 == 0) { block = 24; continue; }
                case 17:
                    l15 = 4643176031446892544L;
                    if (i14 == i4) { block = 23; continue; }
                case 18:
                    if (i14 == i7) { block = 22; continue; }
                case 19:
                    if (i14 == i6) { block = 21; continue; }
                case 20:
                    block = 28; continue;
                case 21:
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l15));
                    i12 = (int) Double.longBitsToDouble(l12);
                    i13 = 255;
                    i12 = api.android.graphics.Color.argb(i13, i9, i10, i12);
                    ((int[]) o2)[i11] = i12;
                    block = 28; continue;
                case 22:
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l15));
                    i10 = (int) Double.longBitsToDouble(l12);
                    block = 28; continue;
                case 23:
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l15));
                    i9 = (int) Double.longBitsToDouble(l12);
                    block = 28; continue;
                case 24:
                    if (i11 <= 0) { block = 27; continue; }
                case 25:
                    i14 = i11 + -1;
                    i14 = Float.floatToRawIntBits(((float[]) o3)[i14]);
                    i15 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l12));
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15));
                    if (i14 < 0) { block = 27; continue; }
                case 26:
                    i12 = 0x3c23d70a;
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i12));
                    ((float[]) o3)[i11] = Float.intBitsToFloat(i15);
                    block = 28; continue;
                case 27:
                    i12 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l12));
                    ((float[]) o3)[i11] = Float.intBitsToFloat(i12);
                case 28:
                    i5 = i5 + 1;
                    block = 15; continue;
                case 29:
                    o4 = api.P4.GradientColor.$allocate();
                    ((api.P4.GradientColor) o4).$init(o3, o2);
                    o1 = ((api.S4.GradientColorParser) o0).b(o4, o1);
                    return o1;
            }
        }
    }
}
