package lowered.androidx.core.content.res;

/** androidx.core.content.res.CamUtils */
public final class CamUtils {
    /** [[F */
    public static float[][] CAM16RGB_TO_XYZ;
    /** [[F */
    public static float[][] SRGB_TO_XYZ;
    /** [F */
    public static float[] WHITE_POINT_D65;
    /** [[F */
    public static float[][] XYZ_TO_CAM16RGB;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = 3;
        o1 = new float[i0];
        ((float[]) o1)[0] = Float.intBitsToFloat(1053652383);
        ((float[]) o1)[1] = Float.intBitsToFloat(1059484093);
        ((float[]) o1)[2] = Float.intBitsToFloat(-1118648123);
        o2 = new float[i0];
        ((float[]) o2)[0] = Float.intBitsToFloat(-1098898655);
        ((float[]) o2)[1] = Float.intBitsToFloat(1067067965);
        ((float[]) o2)[2] = Float.intBitsToFloat(1027330407);
        o3 = new float[i0];
        ((float[]) o3)[0] = Float.intBitsToFloat(-1157087275);
        ((float[]) o3)[1] = Float.intBitsToFloat(1028162020);
        ((float[]) o3)[2] = Float.intBitsToFloat(1064566818);
        o1 = new float[][] {(float[]) o1, (float[]) o2, (float[]) o3};
        api.androidx.core.content.res.CamUtils.XYZ_TO_CAM16RGB = o1;
        o1 = new float[i0];
        ((float[]) o1)[0] = Float.intBitsToFloat(1072584765);
        ((float[]) o1)[1] = Float.intBitsToFloat(-1082036021);
        ((float[]) o1)[2] = Float.intBitsToFloat(1041810539);
        o2 = new float[i0];
        ((float[]) o2)[0] = Float.intBitsToFloat(1053190625);
        ((float[]) o2)[1] = Float.intBitsToFloat(1059002158);
        ((float[]) o2)[2] = Float.intBitsToFloat(-1139603558);
        o3 = new float[i0];
        ((float[]) o3)[0] = Float.intBitsToFloat(-1132345847);
        ((float[]) o3)[1] = Float.intBitsToFloat(-1123302273);
        ((float[]) o3)[2] = Float.intBitsToFloat(1065772348);
        o1 = new float[][] {(float[]) o1, (float[]) o2, (float[]) o3};
        api.androidx.core.content.res.CamUtils.CAM16RGB_TO_XYZ = o1;
        o1 = new float[i0];
        ((float[]) o1)[0] = Float.intBitsToFloat(1119754256);
        ((float[]) o1)[1] = Float.intBitsToFloat(1120403456);
        ((float[]) o1)[2] = Float.intBitsToFloat(1121567769);
        api.androidx.core.content.res.CamUtils.WHITE_POINT_D65 = o1;
        o1 = new float[i0];
        ((float[]) o1)[0] = Float.intBitsToFloat(1054023191);
        ((float[]) o1)[1] = Float.intBitsToFloat(1052187149);
        ((float[]) o1)[2] = Float.intBitsToFloat(1043912633);
        o2 = new float[i0];
        ((float[]) o2)[0] = Float.intBitsToFloat(1046066128);
        ((float[]) o2)[1] = Float.intBitsToFloat(1060575065);
        ((float[]) o2)[2] = Float.intBitsToFloat(1033100696);
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(1017006063);
        ((float[]) o0)[1] = Float.intBitsToFloat(1039404073);
        ((float[]) o0)[2] = Float.intBitsToFloat(1064520140);
        o0 = new float[][] {(float[]) o1, (float[]) o2, (float[]) o0};
        api.androidx.core.content.res.CamUtils.SRGB_TO_XYZ = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** intFromLStar(F)I */
    public static int intFromLStar(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l9 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    bits0 = -16777216;
                    return bits0;
                case 2:
                    i0 = 0x42c60000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    bits0 = -1;
                    return bits0;
                case 4:
                    i0 = 0x41800000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(i0));
                    i2 = 0x42e80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i3 = 0x41000000;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i3));
                    i4 = 0x4461d2f7;
                    if (i3 <= 0) { block = 6; continue; }
                case 5:
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i1));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i1));
                    block = 7; continue;
                case 6:
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) / Float.intBitsToFloat(i4));
                case 7:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    i5 = 0x3c111aa7;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    if (i5 <= 0) { block = 9; continue; }
                case 8:
                    i5 = i7;
                    block = 10; continue;
                case 9:
                    i5 = i6;
                case 10:
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    i8 = i3;
                    block = 13; continue;
                case 12:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i0));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i4));
                case 13:
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i4));
                case 16:
                    o0 = api.androidx.core.content.res.CamUtils.WHITE_POINT_D65;
                    i1 = Float.floatToRawIntBits(((float[]) o0)[i6]);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i1));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    i1 = Float.floatToRawIntBits(((float[]) o0)[i7]);
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i1));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits0));
                    bits0 = 2;
                    bits0 = Float.floatToRawIntBits(((float[]) o0)[bits0]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits0));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    bits0 = api.androidx.core.graphics.ColorUtils.XYZToColor(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11), Double.longBitsToDouble(l13));
                    return bits0;
            }
        }
    }

    /** lStarFromInt(I)F */
    public static float lStarFromInt(int arg1) throws Throwable {
        arg1 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.yFromInt(arg1));
        arg1 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.lStarFromY(Float.intBitsToFloat(arg1)));
        return Float.intBitsToFloat(arg1);
    }

    /** lStarFromY(F)F */
    public static float lStarFromY(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x42c80000;
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) / Float.intBitsToFloat(i0));
                    i0 = 0x3c111aa7;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    i0 = 0x4461d2f7;
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(bits0);
                case 2:
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.cbrt(Double.longBitsToDouble(l0)));
                    bits0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    i0 = 0x42e80000;
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i0));
                    i0 = 0x41800000;
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) - Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** lerp(FFF)F */
    public static float lerp(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits0));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits2));
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(bits1));
        return Float.intBitsToFloat(bits0);
    }

    /** linearized(I)F */
    public static float linearized(int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = 0x437f0000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    i0 = 0x3d25aee6;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
                    i1 = 0x42c80000;
                    if (i0 > 0) { block = 3; continue; }
                case 1:
                    i0 = 0x414eb852;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                case 2:
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(arg1);
                case 3:
                    i0 = 0x3d6147ae;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i0));
                    i0 = 0x3f870a3d;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(arg1));
                    l4 = 4612586738567610368L;
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4)));
                    arg1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    block = 2; continue;
            }
        }
    }

    /** xyzFromInt(I[F)V */
    public static void xyzFromInt(int arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i0 = api.android.graphics.Color.red(arg1);
        i0 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.linearized(i0));
        i1 = api.android.graphics.Color.green(arg1);
        i1 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.linearized(i1));
        arg1 = api.android.graphics.Color.blue(arg1);
        arg1 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.linearized(arg1));
        o2 = api.androidx.core.content.res.CamUtils.SRGB_TO_XYZ;
        i3 = 0;
        o3 = null;
        o4 = ((Object[]) o2)[i3];
        i5 = Float.floatToRawIntBits(((float[]) o4)[i3]);
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i0));
        i6 = 1;
        i7 = Float.floatToRawIntBits(((float[]) o4)[i6]);
        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i1));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i7));
        i7 = 2;
        i4 = Float.floatToRawIntBits(((float[]) o4)[i7]);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(arg1));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4));
        ((float[]) arg2)[i3] = Float.intBitsToFloat(i5);
        o4 = ((Object[]) o2)[i6];
        i5 = Float.floatToRawIntBits(((float[]) o4)[i3]);
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i0));
        i8 = Float.floatToRawIntBits(((float[]) o4)[i6]);
        i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i1));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i8));
        i4 = Float.floatToRawIntBits(((float[]) o4)[i7]);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(arg1));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4));
        ((float[]) arg2)[i6] = Float.intBitsToFloat(i5);
        o2 = ((Object[]) o2)[i7];
        i3 = Float.floatToRawIntBits(((float[]) o2)[i3]);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i3));
        i3 = Float.floatToRawIntBits(((float[]) o2)[i6]);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(((float[]) o2)[i7]);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(arg1));
        ((float[]) arg2)[i7] = Float.intBitsToFloat(i0);
        return;
    }

    /** yFromInt(I)F */
    public static float yFromInt(int arg1) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        i0 = api.android.graphics.Color.red(arg1);
        i0 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.linearized(i0));
        i1 = api.android.graphics.Color.green(arg1);
        i1 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.linearized(i1));
        arg1 = api.android.graphics.Color.blue(arg1);
        arg1 = Float.floatToRawIntBits(api.androidx.core.content.res.CamUtils.linearized(arg1));
        o2 = api.androidx.core.content.res.CamUtils.SRGB_TO_XYZ;
        i3 = 1;
        o2 = ((Object[]) o2)[i3];
        i4 = 0;
        o4 = null;
        i4 = Float.floatToRawIntBits(((float[]) o2)[i4]);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
        i3 = Float.floatToRawIntBits(((float[]) o2)[i3]);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i1 = 2;
        i1 = Float.floatToRawIntBits(((float[]) o2)[i1]);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(arg1));
        return Float.intBitsToFloat(i0);
    }

    /** yFromLStar(F)F */
    public static float yFromLStar(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x41000000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    i1 = 0x42c80000;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits0));
                    l4 = 4625196817309499392L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l4));
                    l4 = 4637863191261478912L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l4));
                    l4 = 4613937818241073152L;
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4)));
                    bits0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                case 2:
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(bits0);
                case 3:
                    i0 = 0x4461d2f7;
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) / Float.intBitsToFloat(i0));
                    block = 2; continue;
            }
        }
    }
}
