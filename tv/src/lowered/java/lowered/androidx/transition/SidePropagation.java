package lowered.androidx.transition;

/** androidx.transition.SidePropagation */
public final class SidePropagation {
    public float mPropagationSpeed;
    public int mSide;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.transition.VisibilityPropagation) self).$init();
        i0 = 0x40400000;
        ((api.androidx.transition.SidePropagation) self).mPropagationSpeed = Float.intBitsToFloat(i0);
        i0 = 80;
        ((api.androidx.transition.SidePropagation) self).mSide = i0;
        return;
    }

    /** distance(Landroid/view/View;IIIIIIII)I */
    public static int distance(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.SidePropagation) self).mSide;
                    i1 = 0x800003;
                    i2 = 1;
                    i3 = 3;
                    i4 = 5;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    iA1 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
                    if (iA1 != i2) { block = 3; continue; }
                case 2:
                    i0 = i4;
                    block = 7; continue;
                case 3:
                    i0 = i3;
                    block = 7; continue;
                case 4:
                    i1 = 0x800005;
                    if (i0 != i1) { block = 7; continue; }
                case 5:
                    iA1 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
                    if (iA1 != i2) { block = 2; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    if (i0 == i3) { block = 15; continue; }
                case 8:
                    if (i0 == i4) { block = 14; continue; }
                case 9:
                    iA1 = 48;
                    if (i0 == iA1) { block = 13; continue; }
                case 10:
                    iA1 = 80;
                    if (i0 == iA1) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    block = 16; continue;
                case 12:
                    arg3 = arg3 - arg7;
                    arg4 = arg4 - arg2;
                    iA1 = api.java.lang.Math.abs(arg4);
                    iA1 = iA1 + arg3;
                    block = 16; continue;
                case 13:
                    arg9 = arg9 - arg3;
                    arg4 = arg4 - arg2;
                    iA1 = api.java.lang.Math.abs(arg4);
                    iA1 = iA1 + arg9;
                    block = 16; continue;
                case 14:
                    arg2 = arg2 - arg6;
                    arg5 = arg5 - arg3;
                    iA1 = api.java.lang.Math.abs(arg5);
                    iA1 = iA1 + arg2;
                    block = 16; continue;
                case 15:
                    arg8 = arg8 - arg2;
                    arg5 = arg5 - arg3;
                    iA1 = api.java.lang.Math.abs(arg5);
                    iA1 = iA1 + arg8;
                case 16:
                    return iA1;
            }
        }
    }

    /** getMaxDistance(Landroid/view/ViewGroup;)I */
    public static int getMaxDistance(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.SidePropagation) self).mSide;
                    i1 = 3;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 5;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 0x800003;
                    if (i0 == i1) { block = 5; continue; }
                case 3:
                    i1 = 0x800005;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    return iA1;
                case 5:
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    return iA1;
            }
        }
    }

    /** getStartDelay(Landroid/view/ViewGroup;Landroidx/transition/Transition;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)J */
    public static long getStartDelay(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o10 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i13 = 0, i15 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    o0 = arg3;
                    l11 = 0L;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    if (arg4 != null) { block = 3; continue; }
                case 2:
                    return l11;
                case 3:
                    o1 = ((api.androidx.transition.Transition) arg2).getEpicenter();
                    i2 = 1;
                    if (arg4 == null) { block = 7; continue; }
                case 4:
                    i3 = ((api.androidx.transition.VisibilityPropagation) o10).getViewVisibility(o0);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = arg4;
                    i13 = i2;
                    block = 8; continue;
                case 7:
                    i3 = -1;
                    i13 = i3;
                case 8:
                    i3 = ((api.androidx.transition.VisibilityPropagation) o10).getViewX(o0);
                    i4 = ((api.androidx.transition.VisibilityPropagation) o10).getViewY(o0);
                    i0 = 2;
                    o5 = new int[i0];
                    o14 = arg1;
                    ((api.android.view.View) o14).getLocationOnScreen(o5);
                    i6 = 0;
                    o6 = null;
                    i6 = ((int[]) o5)[i6];
                    i7 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationX());
                    i7 = api.java.lang.Math.round(Float.intBitsToFloat(i7));
                    i6 = i6 + i7;
                    i2 = ((int[]) o5)[i2];
                    i5 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationY());
                    i5 = api.java.lang.Math.round(Float.intBitsToFloat(i5));
                    i7 = i2 + i5;
                    i2 = ((api.android.view.View) arg1).getWidth();
                    i8 = i6 + i2;
                    i2 = ((api.android.view.View) arg1).getHeight();
                    i9 = i7 + i2;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    i0 = ((api.android.graphics.Rect) o1).centerX();
                    i1 = ((api.android.graphics.Rect) o1).centerY();
                    i5 = i0;
                    i15 = i1;
                    block = 11; continue;
                case 10:
                    i1 = i6 + i8;
                    i1 = i1 / i0;
                    i2 = i7 + i9;
                    i2 = i2 / i0;
                    i5 = i1;
                    i15 = i2;
                case 11:
                    o0 = self;
                    o1 = arg1;
                    i2 = i3;
                    i3 = i4;
                    i4 = i5;
                    i5 = i15;
                    i0 = ((api.androidx.transition.SidePropagation) o0).distance(o1, i2, i3, i4, i5, i6, i7, i8, i9);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.androidx.transition.SidePropagation) self).getMaxDistance(arg1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    l1 = ((api.androidx.transition.Transition) arg2).getDuration();
                    i3 = Long.compare(l1, l11);
                    if (i3 >= 0) { block = 13; continue; }
                case 12:
                    l1 = 300L;
                case 13:
                    l3 = (long) i13;
                    l1 = l1 * l3;
                    i1 = Float.floatToRawIntBits((float) l1);
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.SidePropagation) o10).mPropagationSpeed);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    l0 = (long) i0;
                    return l0;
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
                    ((api.androidx.transition.SidePropagation) self).mPropagationSpeed = Float.intBitsToFloat(bits1);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "propagationSpeed may not be 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setSide(I)V */
    public static void setSide(Object self, int arg1) throws Throwable {
        ((api.androidx.transition.SidePropagation) self).mSide = arg1;
        return;
    }
}
