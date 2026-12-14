package lowered.androidx.core.content.res;

/** androidx.core.content.res.CamColor */
public final class CamColor {
    public static final float CHROMA_SEARCH_ENDPOINT = 0x1.99999a0000000p-2f;
    public static final float DE_MAX = 0x1.0000000000000p+0f;
    public static final float DL_MAX = 0x1.99999a0000000p-3f;
    public static final float LIGHTNESS_SEARCH_ENDPOINT = 0x1.47ae140000000p-7f;
    public float mAstar;
    public float mBstar;
    public float mChroma;
    public float mHue;
    public float mJ;
    public float mJstar;
    public float mM;
    public float mQ;
    public float mS;

    /** <init>(FFFFFFFFF)V */
    public static void initialize(Object self, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        int bits8 = Float.floatToRawIntBits(arg8);
        int bits9 = Float.floatToRawIntBits(arg9);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.content.res.CamColor) self).mHue = Float.intBitsToFloat(bits1);
        ((api.androidx.core.content.res.CamColor) self).mChroma = Float.intBitsToFloat(bits2);
        ((api.androidx.core.content.res.CamColor) self).mJ = Float.intBitsToFloat(bits3);
        ((api.androidx.core.content.res.CamColor) self).mQ = Float.intBitsToFloat(bits4);
        ((api.androidx.core.content.res.CamColor) self).mM = Float.intBitsToFloat(bits5);
        ((api.androidx.core.content.res.CamColor) self).mS = Float.intBitsToFloat(bits6);
        ((api.androidx.core.content.res.CamColor) self).mJstar = Float.intBitsToFloat(bits7);
        ((api.androidx.core.content.res.CamColor) self).mAstar = Float.intBitsToFloat(bits8);
        ((api.androidx.core.content.res.CamColor) self).mBstar = Float.intBitsToFloat(bits9);
        return;
    }

    /** findCamByJ(FFF)Landroidx/core/content/res/CamColor; */
    public static Object findCamByJ(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o3 = null, o4 = null, o7 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0x42c80000;
                    i2 = 0x447a0000;
                    i3 = 0;
                    o3 = null;
                    i5 = i0;
                    o4 = o3;
                    i3 = i2;
                case 1:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i1));
                    i6 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i6)));
                    i7 = 0x3c23d70a;
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i6 <= 0) { block = 11; continue; }
                case 2:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i5));
                    i7 = 0x40000000;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5));
                    o7 = api.androidx.core.content.res.CamColor.fromJch(Float.intBitsToFloat(i6), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits0));
                    i7 = ((api.androidx.core.content.res.CamColor) o7).viewedInSrgb();
                    i8 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.lStarFromInt(i7));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i8));
                    i9 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i9)));
                    i10 = 0x3e4ccccd;
                    i10 = bridge.Runtime.cmpg(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
                    if (i10 >= 0) { block = 5; continue; }
                case 3:
                    o7 = api.androidx.core.content.res.CamColor.fromColor(i7);
                    i10 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) o7).getJ());
                    i11 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) o7).getChroma());
                    o10 = api.androidx.core.content.res.CamColor.fromJch(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(bits0));
                    i10 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) o7).distance(o10));
                    i11 = 0x3f800000;
                    i11 = bridge.Runtime.cmpg(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    if (i11 > 0) { block = 5; continue; }
                case 4:
                    o4 = o7;
                    i2 = i9;
                    i3 = i10;
                case 5:
                    i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    if (i7 != 0) { block = 8; continue; }
                case 6:
                    i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0));
                    if (i7 != 0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i8), Float.intBitsToFloat(bits2));
                    if (i7 >= 0) { block = 10; continue; }
                case 9:
                    i5 = i6;
                    block = 1; continue;
                case 10:
                    i1 = i6;
                    block = 1; continue;
                case 11:
                    return o4;
            }
        }
    }

    /** fromColor(I)Landroidx/core/content/res/CamColor; */
    public static Object fromColor(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        i0 = 7;
        o0 = new float[i0];
        i1 = 3;
        o2 = new float[i1];
        o3 = api.androidx.core.content.res.ViewingConditions.DEFAULT;
        api.androidx.core.content.res.CamColor.fromColorInViewingConditions(arg1, o3, o0, o2);
        oA0 = api.androidx.core.content.res.CamColor.$allocate();
        i3 = 0;
        o3 = null;
        i5 = Float.floatToRawIntBits(((float[]) o2)[i3]);
        i4 = 1;
        i6 = Float.floatToRawIntBits(((float[]) o2)[i4]);
        i7 = Float.floatToRawIntBits(((float[]) o0)[i3]);
        i8 = Float.floatToRawIntBits(((float[]) o0)[i4]);
        i2 = 2;
        i9 = Float.floatToRawIntBits(((float[]) o0)[i2]);
        i10 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        i1 = 4;
        i11 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        i1 = 5;
        i12 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        i1 = 6;
        i13 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        o4 = oA0;
        ((api.androidx.core.content.res.CamColor) o4).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13));
        return oA0;
    }

    /** fromColorInViewingConditions(ILandroidx/core/content/res/ViewingConditions;[F[F)V */
    public static void fromColorInViewingConditions(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    o1 = arg4;
                    api.androidx.core.content.res.CamUtils.xyzFromInt(i0, o1);
                    o0 = api.androidx.core.content.res.CamUtils.XYZ_TO_CAM16RGB;
                    i2 = 0;
                    o2 = null;
                    i3 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    o4 = ((Object[]) o0)[i2];
                    i5 = Float.floatToRawIntBits(((float[]) o4)[i2]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i3));
                    i6 = 1;
                    i7 = Float.floatToRawIntBits(((float[]) o1)[i6]);
                    i8 = Float.floatToRawIntBits(((float[]) o4)[i6]);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i7));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i8));
                    i8 = 2;
                    i9 = Float.floatToRawIntBits(((float[]) o1)[i8]);
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i8]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i9));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4));
                    o4 = ((Object[]) o0)[i6];
                    i10 = Float.floatToRawIntBits(((float[]) o4)[i2]);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i3));
                    i11 = Float.floatToRawIntBits(((float[]) o4)[i6]);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i7));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i11));
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i8]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i9));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i4));
                    o0 = ((Object[]) o0)[i8];
                    i4 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((float[]) o0)[i6]);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i7));
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i8]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i9));
                    o0 = ((api.androidx.core.content.res.ViewingConditions) arg2).getRgbD();
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i5));
                    o4 = ((api.androidx.core.content.res.ViewingConditions) arg2).getRgbD();
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i6]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i10));
                    o5 = ((api.androidx.core.content.res.ViewingConditions) arg2).getRgbD();
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i8]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getFl());
                    i7 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i7));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l11 = 4636737291354636288L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l11));
                    l13 = 4601237667291888353L;
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l13)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i7 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getFl());
                    i9 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i9));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l11));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l13)));
                    i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i9 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getFl());
                    i10 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i5)));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i10));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l11));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l13)));
                    i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i0)));
                    i10 = 0x43c80000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i10));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i3));
                    i13 = 0x41d90a3d;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i13));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i4)));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i10));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i7));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i13));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i7));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i5)));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i10));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i9));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i13));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i9));
                    l9 = 4622382067542392832L;
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l9));
                    l9 = -4600427019358961664L;
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l9));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l6));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l5));
                    i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    i9 = 0x41300000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i9));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i3));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l13 = 4611686018427387904L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l13));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) - Double.longBitsToDouble(l5));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i6 = 0x41100000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
                    i6 = 0x41a00000;
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i6));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i6));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i3));
                    i10 = 0x41a80000;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i4));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i10));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i6));
                    i10 = 0x42200000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i10));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i4));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i6));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l3), Double.longBitsToDouble(l11)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i4 = 0x43340000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i6 = 0x40490fdb;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i6));
                    i10 = 0;
                    o10 = null;
                    i10 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i10));
                    i11 = 0x43b40000;
                    if (i10 >= 0) { block = 2; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i11));
                    block = 4; continue;
                case 2:
                    i10 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i11));
                    if (i10 < 0) { block = 4; continue; }
                case 3:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i11));
                case 4:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i3));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getNbb());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getAw());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i4));
                    i10 = i9;
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getC());
                    i12 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getZ());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i12));
                    i12 = i5;
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l8), Double.longBitsToDouble(l4)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    i4 = 0x42c80000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getC());
                    i8 = 0x40800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i4));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l13 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l13)));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getAw());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i8));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getFlRoot());
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l17 = 4626362123713081508L;
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l13), Double.longBitsToDouble(l17));
                    if (i4 >= 0) { block = 6; continue; }
                case 5:
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i3));
                    block = 7; continue;
                case 6:
                    i11 = i3;
                case 7:
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    l17 = 4614256656552045848L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l17));
                    l17 = 4640537203540230144L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) / Double.longBitsToDouble(l17));
                    l15 = 4611686018427387904L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l15));
                    l13 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l13)));
                    l15 = 4615739258092021350L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l15));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    i9 = 0x3e800000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i9));
                    i9 = 0x45706276;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i9));
                    i9 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getNc());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i9));
                    i9 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getNcb());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i9));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i7));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i12));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i9));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l11)));
                    i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i7));
                    i7 = 0x3e9c28f6;
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i7));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i9));
                    i7 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getN());
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l11 = 4598895795485655695L;
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l11), Double.longBitsToDouble(l9)));
                    l11 = 4610064722561534525L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) - Double.longBitsToDouble(l9));
                    l9 = 4604750475001237340L;
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l11), Double.longBitsToDouble(l9)));
                    i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l11 = 4606281698874543309L;
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11)));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i4));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l11 = 4636737291354636288L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l11));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l9)));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i7));
                    i9 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getFlRoot());
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i4));
                    i10 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getC());
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i10));
                    i10 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg2).getAw());
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i8));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i10));
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l7 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l7)));
                    i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
                    i8 = 0x42480000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i8));
                    i8 = 0x3fd9999a;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i0));
                    i10 = 0x3be56042;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i0));
                    i11 = 0x3f800000;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i11));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i10));
                    i10 = 0x3cbac711;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i9));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i11));
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l10)));
                    i10 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l10));
                    i11 = 0x422f7048;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i11));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l13 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l11)));
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i10));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l11)));
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i11));
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i3);
                    i3 = 1;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i4);
                    if (arg3 == null) { block = 9; continue; }
                case 8:
                    ((float[]) arg3)[i2] = Float.intBitsToFloat(i0);
                    ((float[]) arg3)[i3] = Float.intBitsToFloat(i5);
                    i0 = 2;
                    ((float[]) arg3)[i0] = Float.intBitsToFloat(i9);
                    i0 = 3;
                    ((float[]) arg3)[i0] = Float.intBitsToFloat(i7);
                    i0 = 4;
                    ((float[]) arg3)[i0] = Float.intBitsToFloat(i8);
                    i0 = 5;
                    ((float[]) arg3)[i0] = Float.intBitsToFloat(i6);
                    i0 = 6;
                    ((float[]) arg3)[i0] = Float.intBitsToFloat(i10);
                case 9:
                    return;
            }
        }
    }

    /** fromJch(FFF)Landroidx/core/content/res/CamColor; */
    public static Object fromJch(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA0 = null;
        o0 = api.androidx.core.content.res.ViewingConditions.DEFAULT;
        oA0 = api.androidx.core.content.res.CamColor.fromJchInFrame(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), o0);
        return oA0;
    }

    /** fromJchInFrame(FFFLandroidx/core/content/res/ViewingConditions;)Landroidx/core/content/res/CamColor; */
    public static Object fromJchInFrame(float arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l0 = 0L, l1 = 0L, l4 = 0L, l6 = 0L, l10 = 0L;
        i3 = bits0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg4).getC());
        i1 = 0x40800000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
        l6 = 4636737291354636288L;
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
        l6 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l4)));
        i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg4).getAw());
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg4).getFlRoot());
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg4).getFlRoot());
        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        l4 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l4)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
        i2 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg4).getC());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg4).getAw());
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l0)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        i1 = 0x42480000;
        i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        i0 = 0x40490fdb;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits2));
        i1 = 0x43340000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
        i1 = 0x3fd9999a;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
        i2 = 0x3be56042;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
        i4 = 0x3f800000;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
        i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
        l1 = 4582228873984682964L;
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l1));
        l1 = 4607182418800017408L;
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l1));
        l1 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l4)));
        i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
        i2 = 0x422f7048;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l10 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l4)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l10));
        i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
        l4 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l4)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
        i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
        o12 = api.androidx.core.content.res.CamColor.$allocate();
        o0 = o12;
        i1 = bits2;
        i2 = bits1;
        i4 = i6;
        i5 = i7;
        i6 = i8;
        i7 = i9;
        i8 = i10;
        i9 = i11;
        ((api.androidx.core.content.res.CamColor) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9));
        return o12;
    }

    /** getM3HCTfromColor(I[F)V */
    public static void getM3HCTfromColor(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.androidx.core.content.res.ViewingConditions.DEFAULT;
        i1 = 0;
        o1 = null;
        api.androidx.core.content.res.CamColor.fromColorInViewingConditions(arg1, o0, o1, arg2);
        i0 = 2;
        arg1 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.lStarFromInt(arg1));
        ((float[]) arg2)[i0] = Float.intBitsToFloat(arg1);
        return;
    }

    /** toColor(FFF)I */
    public static int toColor(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        o0 = api.androidx.core.content.res.ViewingConditions.DEFAULT;
        bits0 = api.androidx.core.content.res.CamColor.toColor(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), o0);
        return bits0;
    }

    /** toColor(FFFLandroidx/core/content/res/ViewingConditions;)I */
    public static int toColor$2(float arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l2 = 4607182418800017408L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i0 < 0) { block = 20; continue; }
                case 1:
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(bits2));
                    l0 = Double.doubleToRawLongBits((double) i0);
                    l2 = 0L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i0 <= 0) { block = 20; continue; }
                case 2:
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(bits2));
                    l0 = Double.doubleToRawLongBits((double) i0);
                    l2 = 4636737291354636288L;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    block = 20; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i1 >= 0) { block = 6; continue; }
                case 5:
                    bits0 = i0;
                    block = 7; continue;
                case 6:
                    i1 = 0x43b40000;
                    bits0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits0)));
                case 7:
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o3 = o2;
                    i2 = i1;
                    i1 = i0;
                    i0 = bits1;
                case 8:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(bits1));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i5 = 0x3ecccccd;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i4 < 0) { block = 17; continue; }
                case 9:
                    o4 = api.androidx.core.content.res.CamColor.findCamByJ(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0), Float.intBitsToFloat(bits2));
                    i5 = 0x40000000;
                    if (i2 == 0) { block = 13; continue; }
                case 10:
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    bits0 = ((api.androidx.core.content.res.CamColor) o4).viewed(arg4);
                    return bits0;
                case 12:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i2 = 0;
                    o2 = null;
                    block = 8; continue;
                case 13:
                    if (o4 != null) { block = 15; continue; }
                case 14:
                    bits1 = i0;
                    block = 16; continue;
                case 15:
                    i1 = i0;
                    o3 = o4;
                case 16:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    block = 8; continue;
                case 17:
                    if (o3 != null) { block = 19; continue; }
                case 18:
                    bits0 = api.androidx.core.content.res.CamUtils.intFromLStar(Float.intBitsToFloat(bits2));
                    return bits0;
                case 19:
                    bits0 = ((api.androidx.core.content.res.CamColor) o3).viewed(arg4);
                    return bits0;
                case 20:
                    bits0 = api.androidx.core.content.res.CamUtils.intFromLStar(Float.intBitsToFloat(bits2));
                    return bits0;
            }
        }
    }

    /** distance(Landroidx/core/content/res/CamColor;)F */
    public static float distance(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).getJStar());
        i1 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) arg1).getJStar());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).getAStar());
        i2 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) arg1).getAStar());
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).getBStar());
        iA1 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) arg1).getBStar());
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(iA1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i0));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i2));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l0)));
        l2 = 4603849755075763241L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
        l2 = 4609028894647239311L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(iA1);
    }

    /** getAStar()F */
    public static float getAStar(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).mAstar);
        return Float.intBitsToFloat(i0);
    }

    /** getBStar()F */
    public static float getBStar(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).mBstar);
        return Float.intBitsToFloat(i0);
    }

    /** getChroma()F */
    public static float getChroma(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).mChroma);
        return Float.intBitsToFloat(i0);
    }

    /** getHue()F */
    public static float getHue(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).mHue);
        return Float.intBitsToFloat(i0);
    }

    /** getJ()F */
    public static float getJ(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).mJ);
        return Float.intBitsToFloat(i0);
    }

    /** getJStar()F */
    public static float getJStar(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).mJstar);
        return Float.intBitsToFloat(i0);
    }

    /** getM()F */
    public static float getM(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).mM);
        return Float.intBitsToFloat(i0);
    }

    /** getQ()F */
    public static float getQ(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).mQ);
        return Float.intBitsToFloat(i0);
    }

    /** getS()F */
    public static float getS(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).mS);
        return Float.intBitsToFloat(i0);
    }

    /** viewed(Landroidx/core/content/res/ViewingConditions;)I */
    public static int viewed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).getChroma());
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l2 = 0L;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    l4 = 4636737291354636288L;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).getJ());
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).getChroma());
                    i1 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).getJ());
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l4));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l6)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    i6 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getN());
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l8 = 4598895795485655695L;
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l8), Double.longBitsToDouble(l6)));
                    l8 = 4610064722561534525L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l6));
                    l6 = 4604750475001237340L;
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l8), Double.longBitsToDouble(l6)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l6));
                    l6 = 4607682818758614130L;
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l6)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    i1 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).getHue());
                    i6 = 0x40490fdb;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i6));
                    i6 = 0x43340000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i6));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l8 = 4611686018427387904L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l6));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l8)));
                    l10 = 4615739258092021350L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l10));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    i8 = 0x3e800000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i8));
                    i8 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getAw());
                    i9 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) self).getJ());
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l4));
                    i4 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getC());
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l11 = 4607182418800017408L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l4));
                    i4 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getZ());
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l4));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11)));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i4));
                    i4 = 0x45706276;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getNc());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getNcb());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getNbb());
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i4));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l6)));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l6)));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    i6 = 0x3e9c28f6;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i8));
                    i7 = 0x41b80000;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i7));
                    i7 = 0x41300000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i0));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i5));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i7));
                    i7 = 0x42d80000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i7));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i1));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i4));
                    i0 = 0x43e60000;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i0));
                    i0 = 0x43e18000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i8));
                    i1 = 0x43900000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i6));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = 0x44af6000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i4 = 0x445ec000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i4));
                    i7 = 0x43828000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i6));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i7));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i1));
                    i7 = 0x435c0000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i7));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i5));
                    i5 = 0x45c4e000;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i5));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i6));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l9 = 4628329633800288993L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l9));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l13 = 4645744490609377280L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l11));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) / Double.longBitsToDouble(l11));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l2), Double.longBitsToDouble(l5)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i0)));
                    i5 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getFl());
                    i6 = 0x42c80000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i5));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l6 = 4612543846927839427L;
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l11), Double.longBitsToDouble(l6)));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l9));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l9));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l2), Double.longBitsToDouble(l11)));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i4)));
                    i9 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getFl());
                    i1 = 0x42c80000;
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i9));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i9));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l6)));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i8)));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l11 = 4628329633800288993L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l11));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i8)));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l11));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l13));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l2), Double.longBitsToDouble(l9)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i8)));
                    i5 = Float.floatToRawIntBits(((api.androidx.core.content.res.ViewingConditions) arg1).getFl());
                    i1 = 0x42c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l1), Double.longBitsToDouble(l6)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.core.content.res.ViewingConditions) arg1).getRgbD();
                    i2 = 0;
                    o2 = null;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.core.content.res.ViewingConditions) arg1).getRgbD();
                    i5 = 1;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i5]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.core.content.res.ViewingConditions) arg1).getRgbD();
                    i6 = 2;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i6]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i1));
                    o1 = api.androidx.core.content.res.CamUtils.CAM16RGB_TO_XYZ;
                    o7 = ((Object[]) o1)[i2];
                    i8 = Float.floatToRawIntBits(((float[]) o7)[i2]);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i0));
                    i9 = Float.floatToRawIntBits(((float[]) o7)[i5]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i4));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i9));
                    i7 = Float.floatToRawIntBits(((float[]) o7)[i6]);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i3));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7));
                    o7 = ((Object[]) o1)[i5];
                    i9 = Float.floatToRawIntBits(((float[]) o7)[i2]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i0));
                    i10 = Float.floatToRawIntBits(((float[]) o7)[i5]);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i4));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i10));
                    i7 = Float.floatToRawIntBits(((float[]) o7)[i6]);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i3));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i7));
                    o1 = ((Object[]) o1)[i6];
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i5]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i6]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i3));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    i0 = api.androidx.core.graphics.ColorUtils.XYZToColor(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    return i0;
            }
        }
    }

    /** viewedInSrgb()I */
    public static int viewedInSrgb(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.androidx.core.content.res.ViewingConditions.DEFAULT;
        i0 = ((api.androidx.core.content.res.CamColor) self).viewed(o0);
        return i0;
    }
}
