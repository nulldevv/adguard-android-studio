package lowered.androidx.constraintlayout.utils.widget;

/** androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix */
public final class ImageFilterView$ImageMatrix {
    /** [F */
    public float[] m;
    public float mBrightness;
    /** Landroid/graphics/ColorMatrix; */
    public Object mColorMatrix;
    public float mContrast;
    public float mSaturation;
    /** Landroid/graphics/ColorMatrix; */
    public Object mTmpColorMatrix;
    public float mWarmth;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 20;
        o0 = new float[i0];
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).m = o0;
        o0 = api.android.graphics.ColorMatrix.$allocate();
        ((api.android.graphics.ColorMatrix) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mColorMatrix = o0;
        o0 = api.android.graphics.ColorMatrix.$allocate();
        ((api.android.graphics.ColorMatrix) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mTmpColorMatrix = o0;
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mBrightness = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mSaturation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mContrast = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mWarmth = Float.intBitsToFloat(i0);
        return;
    }

    /** brightness(F)V */
    public static void brightness(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).m;
        i1 = 0;
        o1 = null;
        ((float[]) o0)[i1] = Float.intBitsToFloat(bits1);
        i1 = 1;
        i2 = 0;
        o2 = null;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 2;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 3;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 4;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 5;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 6;
        ((float[]) o0)[i1] = Float.intBitsToFloat(bits1);
        i1 = 7;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 8;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 9;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 10;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 11;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 12;
        ((float[]) o0)[i1] = Float.intBitsToFloat(bits1);
        bits1 = 13;
        ((float[]) o0)[bits1] = Float.intBitsToFloat(i2);
        bits1 = 14;
        ((float[]) o0)[bits1] = Float.intBitsToFloat(i2);
        bits1 = 15;
        ((float[]) o0)[bits1] = Float.intBitsToFloat(i2);
        bits1 = 16;
        ((float[]) o0)[bits1] = Float.intBitsToFloat(i2);
        bits1 = 17;
        ((float[]) o0)[bits1] = Float.intBitsToFloat(i2);
        bits1 = 18;
        i1 = 0x3f800000;
        ((float[]) o0)[bits1] = Float.intBitsToFloat(i1);
        bits1 = 19;
        ((float[]) o0)[bits1] = Float.intBitsToFloat(i2);
        return;
    }

    /** saturation(F)V */
    public static void saturation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        i0 = 0x3f800000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
        i2 = 0x3e998c7e;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
        i3 = 0x3f1645a2;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
        i4 = 0x3de978d5;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i4));
        o4 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).m;
        i5 = 0;
        o5 = null;
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(bits1));
        ((float[]) o4)[i5] = Float.intBitsToFloat(i6);
        i5 = 1;
        ((float[]) o4)[i5] = Float.intBitsToFloat(i3);
        i5 = 2;
        ((float[]) o4)[i5] = Float.intBitsToFloat(i1);
        i5 = 3;
        i6 = 0;
        o6 = null;
        ((float[]) o4)[i5] = Float.intBitsToFloat(i6);
        i5 = 4;
        ((float[]) o4)[i5] = Float.intBitsToFloat(i6);
        i5 = 5;
        ((float[]) o4)[i5] = Float.intBitsToFloat(i2);
        i5 = 6;
        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(bits1));
        ((float[]) o4)[i5] = Float.intBitsToFloat(i7);
        i5 = 7;
        ((float[]) o4)[i5] = Float.intBitsToFloat(i1);
        i5 = 8;
        ((float[]) o4)[i5] = Float.intBitsToFloat(i6);
        i5 = 9;
        ((float[]) o4)[i5] = Float.intBitsToFloat(i6);
        i5 = 10;
        ((float[]) o4)[i5] = Float.intBitsToFloat(i2);
        i2 = 11;
        ((float[]) o4)[i2] = Float.intBitsToFloat(i3);
        i2 = 12;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits1));
        ((float[]) o4)[i2] = Float.intBitsToFloat(i1);
        bits1 = 13;
        ((float[]) o4)[bits1] = Float.intBitsToFloat(i6);
        bits1 = 14;
        ((float[]) o4)[bits1] = Float.intBitsToFloat(i6);
        bits1 = 15;
        ((float[]) o4)[bits1] = Float.intBitsToFloat(i6);
        bits1 = 16;
        ((float[]) o4)[bits1] = Float.intBitsToFloat(i6);
        bits1 = 17;
        ((float[]) o4)[bits1] = Float.intBitsToFloat(i6);
        bits1 = 18;
        ((float[]) o4)[bits1] = Float.intBitsToFloat(i0);
        bits1 = 19;
        ((float[]) o4)[bits1] = Float.intBitsToFloat(i6);
        return;
    }

    /** warmth(F)V */
    public static void warmth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l3 = 0L, l6 = 0L, l8 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 > 0) { block = 2; continue; }
                case 1:
                    bits1 = 0x3c23d70a;
                case 2:
                    i1 = 0x459c4000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(bits1));
                    bits1 = 0x42c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(bits1));
                    bits1 = 0x42840000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    i3 = 0x43211e9c;
                    i4 = 0x42c6f10d;
                    i5 = 0x437f0000;
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    i2 = 0x42700000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l8 = -4629404809370271744L;
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    i8 = 0x43a4d970;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i8));
                    l8 = 4590105838747648000L;
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8)));
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i7 = 0x43900fa3;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
                    block = 5; continue;
                case 4:
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l6)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i2 = i5;
                case 5:
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    i7 = 0x439885bc;
                    i8 = 0x430a848a;
                    if (bits1 >= 0) { block = 9; continue; }
                case 6:
                    bits1 = 0x41980000;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    if (bits1 <= 0) { block = 8; continue; }
                case 7:
                    bits1 = 0x41200000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(bits1));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l9)));
                    bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i8));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i7));
                    block = 10; continue;
                case 8:
                    bits1 = i0;
                    block = 10; continue;
                case 9:
                    bits1 = i5;
                case 10:
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0)));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i1)));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i0)));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2)));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0)));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(bits1)));
                    i6 = 0x42480000;
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l9)));
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i4));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i3));
                    i3 = 0x42200000;
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l3)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i8));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i7));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i5), Float.intBitsToFloat(i0)));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4)));
                    i6 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i0)));
                    i6 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0)));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i3)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i6));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).m;
                    i4 = 0;
                    o4 = null;
                    ((float[]) o3)[i4] = Float.intBitsToFloat(i1);
                    i1 = 1;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 2;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 3;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 4;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 5;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 6;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i2);
                    i1 = 7;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 8;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 9;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 10;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 11;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i0);
                    i1 = 12;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(bits1);
                    bits1 = 13;
                    ((float[]) o3)[bits1] = Float.intBitsToFloat(i0);
                    bits1 = 14;
                    ((float[]) o3)[bits1] = Float.intBitsToFloat(i0);
                    bits1 = 15;
                    ((float[]) o3)[bits1] = Float.intBitsToFloat(i0);
                    bits1 = 16;
                    ((float[]) o3)[bits1] = Float.intBitsToFloat(i0);
                    bits1 = 17;
                    ((float[]) o3)[bits1] = Float.intBitsToFloat(i0);
                    bits1 = 18;
                    i1 = 0x3f800000;
                    ((float[]) o3)[bits1] = Float.intBitsToFloat(i1);
                    bits1 = 19;
                    ((float[]) o3)[bits1] = Float.intBitsToFloat(i0);
                    return;
            }
        }
    }

    /** updateMatrix(Landroid/widget/ImageView;)V */
    public static void updateMatrix(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mColorMatrix;
                    ((api.android.graphics.ColorMatrix) o0).reset();
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mSaturation);
                    i1 = 0x3f800000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i3 = 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).saturation(Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mColorMatrix;
                    o2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).m;
                    ((api.android.graphics.ColorMatrix) o0).set(o2);
                    i0 = i3;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mContrast);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mTmpColorMatrix;
                    ((api.android.graphics.ColorMatrix) o0).setScale(Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mColorMatrix;
                    o2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mTmpColorMatrix;
                    ((api.android.graphics.ColorMatrix) o0).postConcat(o2);
                    i0 = i3;
                case 5:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mWarmth);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).warmth(Float.intBitsToFloat(i2));
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mTmpColorMatrix;
                    o2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).m;
                    ((api.android.graphics.ColorMatrix) o0).set(o2);
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mColorMatrix;
                    o2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mTmpColorMatrix;
                    ((api.android.graphics.ColorMatrix) o0).postConcat(o2);
                    block = 8; continue;
                case 7:
                    i3 = i0;
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mBrightness);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).brightness(Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mTmpColorMatrix;
                    o1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).m;
                    ((api.android.graphics.ColorMatrix) o0).set(o1);
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mColorMatrix;
                    o1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mTmpColorMatrix;
                    ((api.android.graphics.ColorMatrix) o0).postConcat(o1);
                    block = 11; continue;
                case 10:
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.android.graphics.ColorMatrixColorFilter.$allocate();
                    o1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) self).mColorMatrix;
                    ((api.android.graphics.ColorMatrixColorFilter) o0).$init(o1);
                    ((api.android.widget.ImageView) arg1).setColorFilter(o0);
                    block = 13; continue;
                case 12:
                    ((api.android.widget.ImageView) arg1).clearColorFilter();
                case 13:
                    return;
            }
        }
    }
}
