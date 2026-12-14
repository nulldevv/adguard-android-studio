package lowered.com.google.android.material.bottomappbar;

/** com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment */
public final class BottomAppBarTopEdgeTreatment {
    public static final int ANGLE_LEFT = 180;
    public static final int ANGLE_UP = 270;
    public static final int ARC_HALF = 180;
    public static final int ARC_QUARTER = 90;
    public static final float ROUNDED_CORNER_FAB_OFFSET = 0x1.c000000000000p+0f;
    public float cradleVerticalOffset;
    public float fabCornerSize;
    public float fabDiameter;
    public float fabMargin;
    public float horizontalOffset;
    public float roundedCornerRadius;

    /** <init>(FFF)V */
    public static void initialize(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object oA1 = null;
        int i0 = 0;
        ((api.com.google.android.material.shape.EdgeTreatment) self).$init();
        i0 = -1082130432;
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).fabCornerSize = Float.intBitsToFloat(i0);
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).fabMargin = Float.intBitsToFloat(bits1);
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).roundedCornerRadius = Float.intBitsToFloat(bits2);
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).setCradleVerticalOffset(Float.intBitsToFloat(bits3));
        bits1 = 0;
        oA1 = null;
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).horizontalOffset = Float.intBitsToFloat(bits1);
        return;
    }

    /** getCradleVerticalOffset()F */
    public static float getCradleVerticalOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).cradleVerticalOffset);
        return Float.intBitsToFloat(i0);
    }

    /** getEdgePath(FFFLcom/google/android/material/shape/ShapePath;)V */
    public static void getEdgePath(Object self, float arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o2 = null, o4 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = bits1;
                    o9 = arg4;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).fabDiameter);
                    i10 = 0;
                    o10 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i10));
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.ShapePath) o9).lineTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i10));
                    return;
                case 2:
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).fabMargin);
                    i11 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i11));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i11));
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).roundedCornerRadius);
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).horizontalOffset);
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).cradleVerticalOffset);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits3));
                    i4 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(bits3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i12));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i12));
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    if (i4 < 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.shape.ShapePath) o9).lineTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i10));
                    return;
                case 4:
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).fabCornerSize);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits3));
                    i5 = -1082130432;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i5 == 0) { block = 9; continue; }
                case 5:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i11));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i4 = 0x3dcccccd;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i2 >= 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    i16 = i2;
                    block = 10; continue;
                case 9:
                    i2 = 1;
                    block = 8; continue;
                case 10:
                    if (i16 != 0) { block = 12; continue; }
                case 11:
                    i2 = 0x3fe00000;
                    i17 = i10;
                    block = 13; continue;
                case 12:
                    i17 = i3;
                    i2 = i10;
                case 13:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i13));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i17) + Float.intBitsToFloat(i13));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i5));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l5)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) - Float.intBitsToFloat(i3));
                    i18 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) + Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.atan(Double.longBitsToDouble(l3)));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l3)));
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i3 = 0x42b40000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i8));
                    i19 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    ((api.com.google.android.material.shape.ShapePath) o9).lineTo(Float.intBitsToFloat(i5), Float.intBitsToFloat(i10));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i13));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i13));
                    i20 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) * Float.intBitsToFloat(i11));
                    i7 = 0x43870000;
                    i4 = 0;
                    o4 = null;
                    o2 = arg4;
                    i6 = i20;
                    i21 = i8;
                    ((api.com.google.android.material.shape.ShapePath) o2).addArc(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    i2 = 0x43340000;
                    if (i16 == 0) { block = 15; continue; }
                case 14:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) - Float.intBitsToFloat(i12));
                    i4 = Float.floatToRawIntBits(-Float.intBitsToFloat(i12));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i17));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) + Float.intBitsToFloat(i12));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i17));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i19));
                    i19 = Float.floatToRawIntBits(Float.intBitsToFloat(i19) * Float.intBitsToFloat(i11));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i19) - Float.intBitsToFloat(i2));
                    o2 = arg4;
                    ((api.com.google.android.material.shape.ShapePath) o2).addArc(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    block = 16; continue;
                case 15:
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).fabMargin);
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) * Float.intBitsToFloat(i11));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i16));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) - Float.intBitsToFloat(i12));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i3));
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i15));
                    i17 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i19));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i19) * Float.intBitsToFloat(i11));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    i22 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i11));
                    o2 = arg4;
                    i3 = i5;
                    i4 = i6;
                    i5 = i7;
                    i6 = i8;
                    i7 = i17;
                    i8 = i22;
                    ((api.com.google.android.material.shape.ShapePath) o2).addArc(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) + Float.intBitsToFloat(i12));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).fabMargin);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i11));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i15));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i15));
                    ((api.com.google.android.material.shape.ShapePath) o9).lineTo(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) o0).fabMargin);
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i16) + Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i16));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(-Float.intBitsToFloat(i4));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i15));
                    i2 = -1028390912;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i19) + Float.intBitsToFloat(i2));
                    i7 = 0x42b40000;
                    o2 = arg4;
                    ((api.com.google.android.material.shape.ShapePath) o2).addArc(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                case 16:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i18) - Float.intBitsToFloat(i13));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i18) + Float.intBitsToFloat(i13));
                    i2 = 0x43870000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i21));
                    i4 = 0;
                    o4 = null;
                    o2 = arg4;
                    i6 = i20;
                    i8 = i21;
                    ((api.com.google.android.material.shape.ShapePath) o2).addArc(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    ((api.com.google.android.material.shape.ShapePath) o9).lineTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i10));
                    return;
            }
        }
    }

    /** getFabCornerRadius()F */
    public static float getFabCornerRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).fabCornerSize);
        return Float.intBitsToFloat(i0);
    }

    /** getFabCradleMargin()F */
    public static float getFabCradleMargin(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).fabMargin);
        return Float.intBitsToFloat(i0);
    }

    /** getFabCradleRoundedCornerRadius()F */
    public static float getFabCradleRoundedCornerRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).roundedCornerRadius);
        return Float.intBitsToFloat(i0);
    }

    /** getFabDiameter()F */
    public static float getFabDiameter(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).fabDiameter);
        return Float.intBitsToFloat(i0);
    }

    /** getHorizontalOffset()F */
    public static float getHorizontalOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).horizontalOffset);
        return Float.intBitsToFloat(i0);
    }

    /** setCradleVerticalOffset(F)V */
    public static void setCradleVerticalOffset(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).cradleVerticalOffset = Float.intBitsToFloat(bits1);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "cradleVerticalOffset must be positive.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setFabCornerSize(F)V */
    public static void setFabCornerSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).fabCornerSize = Float.intBitsToFloat(bits1);
        return;
    }

    /** setFabCradleMargin(F)V */
    public static void setFabCradleMargin(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).fabMargin = Float.intBitsToFloat(bits1);
        return;
    }

    /** setFabCradleRoundedCornerRadius(F)V */
    public static void setFabCradleRoundedCornerRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).roundedCornerRadius = Float.intBitsToFloat(bits1);
        return;
    }

    /** setFabDiameter(F)V */
    public static void setFabDiameter(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).fabDiameter = Float.intBitsToFloat(bits1);
        return;
    }

    /** setHorizontalOffset(F)V */
    public static void setHorizontalOffset(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment) self).horizontalOffset = Float.intBitsToFloat(bits1);
        return;
    }
}
