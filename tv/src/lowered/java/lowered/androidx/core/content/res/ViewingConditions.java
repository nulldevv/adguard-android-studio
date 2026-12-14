package lowered.androidx.core.content.res;

/** androidx.core.content.res.ViewingConditions */
public final class ViewingConditions {
    /** Landroidx/core/content/res/ViewingConditions; */
    public static Object DEFAULT;
    public float mAw;
    public float mC;
    public float mFl;
    public float mFlRoot;
    public float mN;
    public float mNbb;
    public float mNc;
    public float mNcb;
    /** [F */
    public float[] mRgbD;
    public float mZ;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L, l4 = 0L;
        o0 = api.androidx.core.content.res.CamUtils.WHITE_POINT_D65;
        i1 = 0x42480000;
        i2 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.yFromLStar(Float.intBitsToFloat(i1)));
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        l4 = 4634156444089534796L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
        l4 = 4636737291354636288L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l4));
        i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
        i3 = 0x40000000;
        i4 = 0;
        o4 = null;
        o0 = api.androidx.core.content.res.ViewingConditions.make(o0, Float.intBitsToFloat(i2), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3), i4);
        api.androidx.core.content.res.ViewingConditions.DEFAULT = o0;
        return;
    }

    /** <init>(FFFFFF[FFFF)V */
    public static void initialize(Object self, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, Object arg7, float arg8, float arg9, float arg10) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits8 = Float.floatToRawIntBits(arg8);
        int bits9 = Float.floatToRawIntBits(arg9);
        int bits10 = Float.floatToRawIntBits(arg10);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.content.res.ViewingConditions) self).mN = Float.intBitsToFloat(bits1);
        ((api.androidx.core.content.res.ViewingConditions) self).mAw = Float.intBitsToFloat(bits2);
        ((api.androidx.core.content.res.ViewingConditions) self).mNbb = Float.intBitsToFloat(bits3);
        ((api.androidx.core.content.res.ViewingConditions) self).mNcb = Float.intBitsToFloat(bits4);
        ((api.androidx.core.content.res.ViewingConditions) self).mC = Float.intBitsToFloat(bits5);
        ((api.androidx.core.content.res.ViewingConditions) self).mNc = Float.intBitsToFloat(bits6);
        ((api.androidx.core.content.res.ViewingConditions) self).mRgbD = arg7;
        ((api.androidx.core.content.res.ViewingConditions) self).mFl = Float.intBitsToFloat(bits8);
        ((api.androidx.core.content.res.ViewingConditions) self).mFlRoot = Float.intBitsToFloat(bits9);
        ((api.androidx.core.content.res.ViewingConditions) self).mZ = Float.intBitsToFloat(bits10);
        return;
    }

    /** make([FFFFZ)Landroidx/core/content/res/ViewingConditions; */
    public static Object make(Object arg1, float arg2, float arg3, float arg4, int arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o12 = null, o19 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i20 = 0, i21 = 0, i22 = 0, iA0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l6 = 0L, l9 = 0L, l12 = 0L, l13 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bits1;
                    i1 = 3;
                    o2 = api.androidx.core.content.res.CamUtils.XYZ_TO_CAM16RGB;
                    i3 = 0;
                    o3 = null;
                    i4 = Float.floatToRawIntBits(((float[]) arg1)[i3]);
                    o5 = ((Object[]) o2)[i3];
                    i6 = Float.floatToRawIntBits(((float[]) o5)[i3]);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i4));
                    i7 = 1;
                    i8 = Float.floatToRawIntBits(((float[]) arg1)[i7]);
                    i9 = Float.floatToRawIntBits(((float[]) o5)[i7]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i8));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i9));
                    i9 = 2;
                    i10 = Float.floatToRawIntBits(((float[]) arg1)[i9]);
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i9]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i10));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5));
                    o5 = ((Object[]) o2)[i7];
                    i11 = Float.floatToRawIntBits(((float[]) o5)[i3]);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i4));
                    i12 = Float.floatToRawIntBits(((float[]) o5)[i7]);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i8));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i12));
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i9]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i10));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i5));
                    o2 = ((Object[]) o2)[i9];
                    i5 = Float.floatToRawIntBits(((float[]) o2)[i3]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(((float[]) o2)[i7]);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i8));
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i9]);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i10));
                    i2 = 0x41200000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i2));
                    i8 = 0x3f4ccccd;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i8));
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l14 = 4606281698874543309L;
                    i10 = bridge.Runtime.cmpl(Double.longBitsToDouble(l12), Double.longBitsToDouble(l14));
                    i12 = 0x3f170a3d;
                    if (i10 < 0) { block = 3; continue; }
                case 1:
                    i8 = 0x3f666666;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i8));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i2));
                    i2 = 0x3f30a3d7;
                    i2 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.lerp(Float.intBitsToFloat(i12), Float.intBitsToFloat(i2), Float.intBitsToFloat(i8)));
                case 2:
                    i17 = i2;
                    block = 4; continue;
                case 3:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i8));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i2));
                    i2 = 0x3f066666;
                    i2 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.lerp(Float.intBitsToFloat(i2), Float.intBitsToFloat(i12), Float.intBitsToFloat(i8)));
                    block = 2; continue;
                case 4:
                    i2 = 0x3f800000;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    i8 = i2;
                    block = 7; continue;
                case 6:
                    i8 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i10 = 0x42280000;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i10));
                    i10 = 0x42b80000;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i10));
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l12 = Double.doubleToRawLongBits(api.java.lang.Math.exp(Double.longBitsToDouble(l12)));
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l12));
                    i10 = 0x3e8e38e4;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i10));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i8));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i5));
                case 7:
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l14 = 4607182418800017408L;
                    i10 = bridge.Runtime.cmpl(Double.longBitsToDouble(l12), Double.longBitsToDouble(l14));
                    if (i10 <= 0) { block = 9; continue; }
                case 8:
                    i8 = i2;
                    block = 11; continue;
                case 9:
                    l14 = 0L;
                    i10 = bridge.Runtime.cmpg(Double.longBitsToDouble(l12), Double.longBitsToDouble(l14));
                    if (i10 >= 0) { block = 11; continue; }
                case 10:
                    i8 = 0;
                    o8 = null;
                case 11:
                    i10 = 0x42c80000;
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i6));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i8));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i2));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i8));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i11));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) * Float.intBitsToFloat(i8));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i2));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i8));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i4));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i8));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i2));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i8));
                    o8 = new float[i1];
                    ((float[]) o8)[i3] = Float.intBitsToFloat(i12);
                    ((float[]) o8)[i7] = Float.intBitsToFloat(i13);
                    ((float[]) o8)[i9] = Float.intBitsToFloat(i10);
                    i10 = 0x40a00000;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i0));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i2));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i10));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i10));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i10));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i10));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i12));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i0));
                    i10 = 0x3dcccccd;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i2));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i2));
                    l13 = 4617315517961601024L;
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l13));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.cbrt(Double.longBitsToDouble(l1)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i10));
                    i1 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.yFromLStar(Float.intBitsToFloat(bits2)));
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i7]);
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l1)));
                    i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i10 = 0x3fbd70a4;
                    i22 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i10));
                    l9 = 4596373779694328218L;
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l1), Double.longBitsToDouble(l9)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i2 = 0x3f39999a;
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((float[]) o8)[i3]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i6));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l9 = 4636737291354636288L;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l9));
                    iA0 = i13;
                    l12 = 4601237667291888353L;
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l1), Double.longBitsToDouble(l12)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i2 = Float.floatToRawIntBits(((float[]) o8)[i7]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i11));
                    i11 = i4;
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l9));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l3), Double.longBitsToDouble(l12)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    i3 = 2;
                    i4 = Float.floatToRawIntBits(((float[]) o8)[i3]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i11));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l9));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l3), Double.longBitsToDouble(l12)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i4 = 3;
                    o9 = new float[i4];
                    i4 = 0;
                    o4 = null;
                    ((float[]) o9)[i4] = Float.intBitsToFloat(i1);
                    ((float[]) o9)[i7] = Float.intBitsToFloat(i2);
                    i1 = 2;
                    ((float[]) o9)[i1] = Float.intBitsToFloat(i3);
                    i2 = Float.floatToRawIntBits(((float[]) o9)[i4]);
                    i3 = 0x43c80000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i10 = 0x41d90a3d;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i10));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((float[]) o9)[i7]);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i10));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((float[]) o9)[i1]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i10));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    i2 = 3;
                    o2 = new float[i2];
                    i6 = 0;
                    o6 = null;
                    ((float[]) o2)[i6] = Float.intBitsToFloat(i4);
                    ((float[]) o2)[i7] = Float.intBitsToFloat(i11);
                    ((float[]) o2)[i1] = Float.intBitsToFloat(i3);
                    i3 = 0x40000000;
                    i4 = Float.floatToRawIntBits(((float[]) o2)[i6]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((float[]) o2)[i7]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3));
                    i3 = 0x3d4ccccd;
                    i1 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i1));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i16));
                    o1 = api.androidx.core.content.res.ViewingConditions.$allocate();
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l6 = 4598175219545276416L;
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l2), Double.longBitsToDouble(l6)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    o12 = o1;
                    i13 = iA0;
                    i15 = i16;
                    i18 = i5;
                    o19 = o8;
                    i20 = i0;
                    i21 = i2;
                    ((api.androidx.core.content.res.ViewingConditions) o12).$init(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), Float.intBitsToFloat(i17), Float.intBitsToFloat(i18), o19, Float.intBitsToFloat(i20), Float.intBitsToFloat(i21), Float.intBitsToFloat(i22));
                    return o1;
            }
        }
    }

    /** getAw()F */
    public static float getAw(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) self).mAw);
        return Float.intBitsToFloat(i0);
    }

    /** getC()F */
    public static float getC(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) self).mC);
        return Float.intBitsToFloat(i0);
    }

    /** getFl()F */
    public static float getFl(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) self).mFl);
        return Float.intBitsToFloat(i0);
    }

    /** getFlRoot()F */
    public static float getFlRoot(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) self).mFlRoot);
        return Float.intBitsToFloat(i0);
    }

    /** getN()F */
    public static float getN(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) self).mN);
        return Float.intBitsToFloat(i0);
    }

    /** getNbb()F */
    public static float getNbb(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) self).mNbb);
        return Float.intBitsToFloat(i0);
    }

    /** getNc()F */
    public static float getNc(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) self).mNc);
        return Float.intBitsToFloat(i0);
    }

    /** getNcb()F */
    public static float getNcb(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) self).mNcb);
        return Float.intBitsToFloat(i0);
    }

    /** getRgbD()[F */
    public static Object getRgbD(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.res.ViewingConditions) self).mRgbD;
        return o0;
    }

    /** getZ()F */
    public static float getZ(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) self).mZ);
        return Float.intBitsToFloat(i0);
    }
}
