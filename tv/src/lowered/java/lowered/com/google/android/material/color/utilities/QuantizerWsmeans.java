package lowered.com.google.android.material.color.utilities;

/** QuantizerWsmeans.java (com.google.android.material.color.utilities.QuantizerWsmeans) */
public final class QuantizerWsmeans {
    public static final int MAX_ITERATIONS = 10;
    public static final double MIN_MOVEMENT_DISTANCE = 0x1.8000000000000p+1d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** quantize([I[II)Ljava/util/Map; */
    public static Object quantize(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o18 = null, o21 = null, o22 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i21 = 0, i23 = 0, iA1 = 0;
        long l0 = 0L, l4 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l19 = 0L, l23 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    i2 = 1;
                    o3 = api.java.util.Random.$allocate();
                    l4 = 272008L;
                    ((api.java.util.Random) o3).$init(l4);
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init();
                    i5 = java.lang.reflect.Array.getLength(o0);
                    o5 = new double[i5][];
                    i6 = java.lang.reflect.Array.getLength(o0);
                    o6 = new int[i6];
                    o7 = api.com.google.android.material.color.utilities.PointProviderLab.$allocate();
                    ((api.com.google.android.material.color.utilities.PointProviderLab) o7).$init();
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                case 1:
                    i11 = java.lang.reflect.Array.getLength(o0);
                    if (i9 >= i11) { block = 6; continue; }
                case 2:
                    i11 = ((int[]) o0)[i9];
                    o12 = api.java.lang.Integer.valueOf(i11);
                    o12 = ((api.java.util.Map) o4).get(o12);
                    o12 = bridge.Runtime.cast(o12, api.java.lang.Integer.class);
                    if (o12 != null) { block = 4; continue; }
                case 3:
                    o12 = ((api.com.google.android.material.color.utilities.PointProvider) o7).fromInt(i11);
                    ((Object[]) o5)[i10] = o12;
                    ((int[]) o6)[i10] = i11;
                    i10 = i10 + i2;
                    o11 = api.java.lang.Integer.valueOf(i11);
                    o12 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Map) o4).put(o11, o12);
                    block = 5; continue;
                case 4:
                    o11 = api.java.lang.Integer.valueOf(i11);
                    i12 = ((api.java.lang.Integer) o12).intValue();
                    i12 = i12 + i2;
                    o12 = api.java.lang.Integer.valueOf(i12);
                    ((api.java.util.Map) o4).put(o11, o12);
                case 5:
                    i9 = i9 + i2;
                    block = 1; continue;
                case 6:
                    o0 = new int[i10];
                    i9 = 0;
                    o9 = null;
                case 7:
                    if (i9 >= i10) { block = 9; continue; }
                case 8:
                    i11 = ((int[]) o6)[i9];
                    o11 = api.java.lang.Integer.valueOf(i11);
                    o11 = ((api.java.util.Map) o4).get(o11);
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Integer.class);
                    i11 = ((api.java.lang.Integer) o11).intValue();
                    ((int[]) o0)[i9] = i11;
                    i9 = i9 + i2;
                    block = 7; continue;
                case 9:
                    i9 = arg3;
                    i4 = api.java.lang.Math.min(i9, i10);
                    i6 = java.lang.reflect.Array.getLength(o1);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    i6 = java.lang.reflect.Array.getLength(o1);
                    i4 = api.java.lang.Math.min(i4, i6);
                case 11:
                    o6 = new double[i4][];
                    i9 = 0;
                    o9 = null;
                    i11 = 0;
                    o11 = null;
                case 12:
                    i12 = java.lang.reflect.Array.getLength(o1);
                    if (i9 >= i12) { block = 14; continue; }
                case 13:
                    i12 = ((int[]) o1)[i9];
                    o12 = ((api.com.google.android.material.color.utilities.PointProvider) o7).fromInt(i12);
                    ((Object[]) o6)[i9] = o12;
                    i11 = i11 + i2;
                    i9 = i9 + i2;
                    block = 12; continue;
                case 14:
                    i1 = i4 - i11;
                    if (i1 <= 0) { block = 18; continue; }
                case 15:
                    i9 = 0;
                    o9 = null;
                case 16:
                    if (i9 >= i1) { block = 18; continue; }
                case 17:
                    i9 = i9 + i2;
                    block = 16; continue;
                case 18:
                    o1 = new int[i10];
                    i9 = 0;
                    o9 = null;
                case 19:
                    if (i9 >= i10) { block = 21; continue; }
                case 20:
                    i11 = ((api.java.util.Random) o3).nextInt(i4);
                    ((int[]) o1)[i9] = i11;
                    i9 = i9 + i2;
                    block = 19; continue;
                case 21:
                    o3 = new int[i4][];
                    i9 = 0;
                    o9 = null;
                case 22:
                    if (i9 >= i4) { block = 24; continue; }
                case 23:
                    o11 = new int[i4];
                    ((Object[]) o3)[i9] = o11;
                    i9 = i9 + i2;
                    block = 22; continue;
                case 24:
                    o9 = new api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance[i4][];
                    i11 = 0;
                    o11 = null;
                case 25:
                    if (i11 >= i4) { block = 30; continue; }
                case 26:
                    o12 = new api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance[i4];
                    ((Object[]) o9)[i11] = o12;
                    i12 = 0;
                    o12 = null;
                case 27:
                    if (i12 >= i4) { block = 29; continue; }
                case 28:
                    o13 = ((Object[]) o9)[i11];
                    o14 = api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance.$allocate();
                    ((api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance) o14).$init();
                    ((Object[]) o13)[i12] = o14;
                    i12 = i12 + i2;
                    block = 27; continue;
                case 29:
                    i11 = i11 + i2;
                    block = 25; continue;
                case 30:
                    o11 = new int[i4];
                    i12 = 0;
                    o12 = null;
                case 31:
                    i13 = 10;
                    if (i12 >= i13) { block = 67; continue; }
                case 32:
                    i13 = 0;
                    o13 = null;
                case 33:
                    if (i13 >= i4) { block = 41; continue; }
                case 34:
                    i14 = i13 + 1;
                    i15 = i14;
                case 35:
                    if (i15 >= i4) { block = 37; continue; }
                case 36:
                    o8 = ((Object[]) o6)[i13];
                    o2 = ((Object[]) o6)[i15];
                    arg1 = o11;
                    iA1 = i12;
                    l11 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.PointProvider) o7).distance(o8, o2));
                    o2 = ((Object[]) o9)[i15];
                    o2 = ((Object[]) o2)[i13];
                    ((api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance) o2).distance = Double.longBitsToDouble(l11);
                    ((api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance) o2).index = i13;
                    o2 = ((Object[]) o9)[i13];
                    o2 = ((Object[]) o2)[i15];
                    ((api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance) o2).distance = Double.longBitsToDouble(l11);
                    ((api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance) o2).index = i15;
                    i2 = 1;
                    i15 = i15 + i2;
                    o11 = arg1;
                    i12 = iA1;
                    block = 35; continue;
                case 37:
                    arg1 = o11;
                    iA1 = i12;
                    o8 = ((Object[]) o9)[i13];
                    api.java.util.Arrays.sort$2(o8);
                    i8 = 0;
                    o8 = null;
                case 38:
                    if (i8 >= i4) { block = 40; continue; }
                case 39:
                    o11 = ((Object[]) o3)[i13];
                    o12 = ((Object[]) o9)[i13];
                    o12 = ((Object[]) o12)[i8];
                    i12 = ((api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance) o12).index;
                    ((int[]) o11)[i8] = i12;
                    i8 = i8 + i2;
                    block = 38; continue;
                case 40:
                    o11 = arg1;
                    i12 = iA1;
                    i13 = i14;
                    block = 33; continue;
                case 41:
                    arg1 = o11;
                    iA1 = i12;
                    i2 = 0;
                    o2 = null;
                    i8 = 0;
                    o8 = null;
                case 42:
                    if (i2 >= i10) { block = 54; continue; }
                case 43:
                    o11 = ((Object[]) o5)[i2];
                    i12 = ((int[]) o1)[i2];
                    o13 = ((Object[]) o6)[i12];
                    l13 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.PointProvider) o7).distance(o11, o13));
                    o18 = o3;
                    l19 = l13;
                    i3 = -1;
                    i15 = 0;
                    o15 = null;
                case 44:
                    if (i15 >= i4) { block = 50; continue; }
                case 45:
                    o21 = ((Object[]) o9)[i12];
                    o22 = o9;
                    o9 = ((Object[]) o21)[i15];
                    i21 = i10;
                    l9 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.QuantizerWsmeans$Distance) o9).distance);
                    l23 = 4616189618054758400L;
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) * Double.longBitsToDouble(l13));
                    i9 = bridge.Runtime.cmpl(Double.longBitsToDouble(l9), Double.longBitsToDouble(l23));
                    if (i9 < 0) { block = 47; continue; }
                case 46:
                    block = 49; continue;
                case 47:
                    o9 = ((Object[]) o6)[i15];
                    l9 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.PointProvider) o7).distance(o11, o9));
                    i23 = bridge.Runtime.cmpg(Double.longBitsToDouble(l9), Double.longBitsToDouble(l19));
                    if (i23 >= 0) { block = 49; continue; }
                case 48:
                    l19 = l9;
                    i3 = i15;
                case 49:
                    i9 = 1;
                    i15 = i15 + i9;
                    i10 = i21;
                    o9 = o22;
                    block = 44; continue;
                case 50:
                    o22 = o9;
                    i21 = i10;
                    i9 = 1;
                    i10 = -1;
                    if (i3 == i10) { block = 53; continue; }
                case 51:
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l19)));
                    l12 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l13)));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l12));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l10)));
                    l12 = 4613937818241073152L;
                    i10 = bridge.Runtime.cmpl(Double.longBitsToDouble(l10), Double.longBitsToDouble(l12));
                    if (i10 <= 0) { block = 53; continue; }
                case 52:
                    i8 = i8 + i9;
                    ((int[]) o1)[i2] = i3;
                case 53:
                    i2 = i2 + i9;
                    o3 = o18;
                    i10 = i21;
                    o9 = o22;
                    block = 42; continue;
                case 54:
                    o18 = o3;
                    o22 = o9;
                    i21 = i10;
                    if (i8 != 0) { block = 57; continue; }
                case 55:
                    if (iA1 == 0) { block = 57; continue; }
                case 56:
                    i14 = 0;
                    o14 = null;
                    o10 = arg1;
                    block = 68; continue;
                case 57:
                    o2 = new double[i4];
                    o3 = new double[i4];
                    o8 = new double[i4];
                    o10 = arg1;
                    i9 = 0;
                    o9 = null;
                    api.java.util.Arrays.fill$2(o10, i9);
                    i11 = i9;
                case 58:
                    i13 = i21;
                    if (i11 >= i13) { block = 60; continue; }
                case 59:
                    i14 = ((int[]) o1)[i11];
                    o15 = ((Object[]) o5)[i11];
                    i12 = ((int[]) o0)[i11];
                    i16 = ((int[]) o10)[i14];
                    i16 = i16 + i12;
                    ((int[]) o10)[i14] = i16;
                    l19 = Double.doubleToRawLongBits(((double[]) o2)[i14]);
                    l23 = Double.doubleToRawLongBits(((double[]) o15)[i9]);
                    o9 = o0;
                    o21 = o1;
                    l0 = Double.doubleToRawLongBits((double) i12);
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) * Double.longBitsToDouble(l0));
                    l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) + Double.longBitsToDouble(l23));
                    ((double[]) o2)[i14] = Double.longBitsToDouble(l19);
                    l19 = Double.doubleToRawLongBits(((double[]) o3)[i14]);
                    i12 = 1;
                    l23 = Double.doubleToRawLongBits(((double[]) o15)[i12]);
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) * Double.longBitsToDouble(l0));
                    l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) + Double.longBitsToDouble(l23));
                    ((double[]) o3)[i14] = Double.longBitsToDouble(l19);
                    l19 = Double.doubleToRawLongBits(((double[]) o8)[i14]);
                    i17 = 2;
                    l23 = Double.doubleToRawLongBits(((double[]) o15)[i17]);
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) * Double.longBitsToDouble(l0));
                    l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) + Double.longBitsToDouble(l23));
                    ((double[]) o8)[i14] = Double.longBitsToDouble(l19);
                    i11 = i11 + i12;
                    o0 = o9;
                    o1 = o21;
                    i9 = 0;
                    o9 = null;
                    i21 = i13;
                    block = 58; continue;
                case 60:
                    o9 = o0;
                    o21 = o1;
                    i0 = 0;
                    o0 = null;
                case 61:
                    if (i0 >= i4) { block = 66; continue; }
                case 62:
                    i1 = ((int[]) o10)[i0];
                    if (i1 != 0) { block = 64; continue; }
                case 63:
                    i1 = 3;
                    o1 = new double[i1];
                    ((double[]) o1)[0] = Double.longBitsToDouble(0L);
                    ((double[]) o1)[1] = Double.longBitsToDouble(0L);
                    ((double[]) o1)[2] = Double.longBitsToDouble(0L);
                    ((Object[]) o6)[i0] = o1;
                    i11 = 1;
                    i12 = 2;
                    i14 = 0;
                    o14 = null;
                    block = 65; continue;
                case 64:
                    l11 = Double.doubleToRawLongBits(((double[]) o2)[i0]);
                    l14 = Double.doubleToRawLongBits((double) i1);
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l14));
                    l19 = Double.doubleToRawLongBits(((double[]) o3)[i0]);
                    l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) / Double.longBitsToDouble(l14));
                    l23 = Double.doubleToRawLongBits(((double[]) o8)[i0]);
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) / Double.longBitsToDouble(l14));
                    o1 = ((Object[]) o6)[i0];
                    i14 = 0;
                    o14 = null;
                    ((double[]) o1)[i14] = Double.longBitsToDouble(l11);
                    i11 = 1;
                    ((double[]) o1)[i11] = Double.longBitsToDouble(l19);
                    i12 = 2;
                    ((double[]) o1)[i12] = Double.longBitsToDouble(l23);
                case 65:
                    i0 = i0 + i11;
                    block = 61; continue;
                case 66:
                    i11 = 1;
                    i14 = 0;
                    o14 = null;
                    i12 = iA1 + 1;
                    o0 = o9;
                    i2 = i11;
                    o3 = o18;
                    o1 = o21;
                    o9 = o22;
                    o11 = o10;
                    i10 = i13;
                    block = 31; continue;
                case 67:
                    o10 = o11;
                    i14 = 0;
                    o14 = null;
                case 68:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    i8 = i14;
                case 69:
                    if (i8 >= i4) { block = 76; continue; }
                case 70:
                    i1 = ((int[]) o10)[i8];
                    if (i1 != 0) { block = 72; continue; }
                case 71:
                    i1 = 1;
                    block = 75; continue;
                case 72:
                    o2 = ((Object[]) o6)[i8];
                    i2 = ((api.com.google.android.material.color.utilities.PointProvider) o7).toInt(o2);
                    o3 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.java.util.Map) o0).containsKey(o3);
                    if (i3 == 0) { block = 74; continue; }
                case 73:
                    block = 71; continue;
                case 74:
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) o0).put(o2, o1);
                    block = 71; continue;
                case 75:
                    i8 = i8 + i1;
                    block = 69; continue;
                case 76:
                    return o0;
            }
        }
    }
}
