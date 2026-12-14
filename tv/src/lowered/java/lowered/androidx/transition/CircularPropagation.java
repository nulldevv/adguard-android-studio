package lowered.androidx.transition;

/** androidx.transition.CircularPropagation */
public final class CircularPropagation {
    public float mPropagationSpeed;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.transition.VisibilityPropagation) self).$init();
        i0 = 0x40400000;
        ((api.androidx.transition.CircularPropagation) self).mPropagationSpeed = Float.intBitsToFloat(i0);
        return;
    }

    /** distance(FFFF)F */
    public static float distance(float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        long lA0 = 0L;
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits0));
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits2));
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(bits3));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
        lA0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits2));
        lA0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(lA0)));
        bits0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA0));
        return Float.intBitsToFloat(bits0);
    }

    /** getStartDelay(Landroid/view/ViewGroup;Landroidx/transition/Transition;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)J */
    public static long getStartDelay(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    if (arg3 != null) { block = 3; continue; }
                case 1:
                    if (arg4 != null) { block = 3; continue; }
                case 2:
                    return l0;
                case 3:
                    i2 = 1;
                    if (arg4 == null) { block = 7; continue; }
                case 4:
                    i3 = ((api.androidx.transition.VisibilityPropagation) self).getViewVisibility(arg3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg3 = arg4;
                    iA4 = i2;
                    block = 8; continue;
                case 7:
                    iA4 = -1;
                case 8:
                    i3 = ((api.androidx.transition.VisibilityPropagation) self).getViewX(arg3);
                    iA3 = ((api.androidx.transition.VisibilityPropagation) self).getViewY(arg3);
                    o4 = ((api.androidx.transition.Transition) arg2).getEpicenter();
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    i2 = ((api.android.graphics.Rect) o4).centerX();
                    i4 = ((api.android.graphics.Rect) o4).centerY();
                    block = 11; continue;
                case 10:
                    i4 = 2;
                    o5 = new int[i4];
                    ((api.android.view.View) arg1).getLocationOnScreen(o5);
                    i6 = 0;
                    o6 = null;
                    i6 = ((int[]) o5)[i6];
                    i7 = ((api.android.view.View) arg1).getWidth();
                    i7 = i7 / i4;
                    i6 = i6 + i7;
                    i6 = Float.floatToRawIntBits((float) i6);
                    i7 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationX());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i7));
                    i6 = api.java.lang.Math.round(Float.intBitsToFloat(i6));
                    i2 = ((int[]) o5)[i2];
                    i5 = ((api.android.view.View) arg1).getHeight();
                    i5 = i5 / i4;
                    i2 = i2 + i5;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i4 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationY());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    i4 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
                    i2 = i6;
                case 11:
                    i3 = Float.floatToRawIntBits((float) i3);
                    iA3 = Float.floatToRawIntBits((float) iA3);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i4 = Float.floatToRawIntBits((float) i4);
                    iA3 = Float.floatToRawIntBits(api.androidx.transition.CircularPropagation.distance(Float.intBitsToFloat(i3), Float.intBitsToFloat(iA3), Float.intBitsToFloat(i2), Float.intBitsToFloat(i4)));
                    i2 = ((api.android.view.View) arg1).getWidth();
                    i2 = Float.floatToRawIntBits((float) i2);
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i3 = 0;
                    o3 = null;
                    iA1 = Float.floatToRawIntBits(api.androidx.transition.CircularPropagation.distance(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1)));
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) / Float.intBitsToFloat(iA1));
                    lA1 = ((api.androidx.transition.Transition) arg2).getDuration();
                    i0 = Long.compare(lA1, l0);
                    if (i0 >= 0) { block = 13; continue; }
                case 12:
                    lA1 = 300L;
                case 13:
                    l0 = (long) iA4;
                    lA1 = lA1 * l0;
                    iA1 = Float.floatToRawIntBits((float) lA1);
                    iA2 = Float.floatToRawIntBits(((api.androidx.transition.CircularPropagation) self).mPropagationSpeed);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(iA2));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA3));
                    iA1 = api.java.lang.Math.round(Float.intBitsToFloat(iA1));
                    lA1 = (long) iA1;
                    return lA1;
            }
        }
    }

    /** setPropagationSpeed(F)V */
    public static void setPropagationSpeed(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.transition.CircularPropagation) self).mPropagationSpeed = Float.intBitsToFloat(bits1);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "propagationSpeed may not be 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }
}
