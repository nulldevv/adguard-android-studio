package lowered.androidx.constraintlayout.core.motion.utils;

/** VelocityMatrix.java (androidx.constraintlayout.core.motion.utils.VelocityMatrix) */
public final class VelocityMatrix {
    public static String TAG;
    public float mDRotate;
    public float mDScaleX;
    public float mDScaleY;
    public float mDTranslateX;
    public float mDTranslateY;
    public float mRotate;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** applyTransform(FFII[F)V */
    public static void applyTransform(Object self, float arg1, float arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l6 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L;
        o0 = self;
        i1 = arg3;
        i2 = 0;
        o2 = null;
        i3 = Float.floatToRawIntBits(((float[]) arg5)[i2]);
        i4 = 1;
        i5 = Float.floatToRawIntBits(((float[]) arg5)[i4]);
        i6 = 0x3f000000;
        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i6));
        i8 = 0x40000000;
        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i8));
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i6));
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i8));
        i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o0).mDTranslateX);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i8));
        i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o0).mDTranslateY);
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i8));
        i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o0).mDScaleX);
        i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i7));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i8));
        i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o0).mDScaleY);
        i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i6));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i8));
        i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o0).mRotate);
        l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
        l8 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l8)));
        i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
        i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o0).mDRotate);
        l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
        l9 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l9)));
        i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
        i10 = -i1;
        i10 = Float.floatToRawIntBits((float) i10);
        i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i7));
        l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
        l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
        l14 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l12)));
        l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l14));
        i8 = arg4;
        i8 = Float.floatToRawIntBits((float) i8);
        i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i6));
        l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
        l16 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l12)));
        l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) * Double.longBitsToDouble(l14));
        l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l16));
        i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l10));
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i9));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i6));
        i1 = Float.floatToRawIntBits((float) i1);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i7));
        l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
        l10 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l12)));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l10));
        l10 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l12)));
        l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l10));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l14));
        i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
        i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i1));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i9));
        ((float[]) arg5)[i2] = Float.intBitsToFloat(i3);
        ((float[]) arg5)[i4] = Float.intBitsToFloat(i5);
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDTranslateY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDTranslateX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDScaleY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDScaleX = Float.intBitsToFloat(i0);
        return;
    }

    /** setRotationVelocity(Landroidx/constraintlayout/core/motion/utils/KeyCycleOscillator;F)V */
    public static void setRotationVelocity(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) arg1).getSlope(Float.intBitsToFloat(bits2)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDRotate = Float.intBitsToFloat(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setRotationVelocity(Landroidx/constraintlayout/core/motion/utils/SplineSet;F)V */
    public static void setRotationVelocity$2(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) arg1).getSlope(Float.intBitsToFloat(bits2)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDRotate = Float.intBitsToFloat(i0);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) arg1).get(Float.intBitsToFloat(bits2)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mRotate = Float.intBitsToFloat(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setScaleVelocity(Landroidx/constraintlayout/core/motion/utils/KeyCycleOscillator;Landroidx/constraintlayout/core/motion/utils/KeyCycleOscillator;F)V */
    public static void setScaleVelocity(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) arg1).getSlope(Float.intBitsToFloat(bits3)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDScaleX = Float.intBitsToFloat(iA1);
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) arg2).getSlope(Float.intBitsToFloat(bits3)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDScaleY = Float.intBitsToFloat(iA1);
                case 4:
                    return;
            }
        }
    }

    /** setScaleVelocity(Landroidx/constraintlayout/core/motion/utils/SplineSet;Landroidx/constraintlayout/core/motion/utils/SplineSet;F)V */
    public static void setScaleVelocity$2(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) arg1).getSlope(Float.intBitsToFloat(bits3)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDScaleX = Float.intBitsToFloat(iA1);
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) arg2).getSlope(Float.intBitsToFloat(bits3)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDScaleY = Float.intBitsToFloat(iA1);
                case 4:
                    return;
            }
        }
    }

    /** setTranslationVelocity(Landroidx/constraintlayout/core/motion/utils/KeyCycleOscillator;Landroidx/constraintlayout/core/motion/utils/KeyCycleOscillator;F)V */
    public static void setTranslationVelocity(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) arg1).getSlope(Float.intBitsToFloat(bits3)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDTranslateX = Float.intBitsToFloat(iA1);
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) arg2).getSlope(Float.intBitsToFloat(bits3)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDTranslateY = Float.intBitsToFloat(iA1);
                case 4:
                    return;
            }
        }
    }

    /** setTranslationVelocity(Landroidx/constraintlayout/core/motion/utils/SplineSet;Landroidx/constraintlayout/core/motion/utils/SplineSet;F)V */
    public static void setTranslationVelocity$2(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) arg1).getSlope(Float.intBitsToFloat(bits3)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDTranslateX = Float.intBitsToFloat(iA1);
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) arg2).getSlope(Float.intBitsToFloat(bits3)));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) self).mDTranslateY = Float.intBitsToFloat(iA1);
                case 4:
                    return;
            }
        }
    }
}
