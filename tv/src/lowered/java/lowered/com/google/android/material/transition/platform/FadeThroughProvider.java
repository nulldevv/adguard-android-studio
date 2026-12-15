package lowered.com.google.android.material.transition.platform;

/** FadeThroughProvider.java (com.google.android.material.transition.platform.FadeThroughProvider) */
public final class FadeThroughProvider {
    public static final float FADE_THROUGH_THRESHOLD = 0x1.6666660000000p-2f;
    public float progressThreshold;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0x3eb33333;
        ((api.com.google.android.material.transition.platform.FadeThroughProvider) self).progressThreshold = Float.intBitsToFloat(i0);
        return;
    }

    /** createFadeThroughAnimator(Landroid/view/View;FFFFF)Landroid/animation/Animator; */
    public static Object createFadeThroughAnimator(Object arg1, float arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        Object o0 = null, o1 = null, o2 = null, o7 = null, oA1 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i0 = 2;
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(0);
        ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
        o0 = api.android.animation.ValueAnimator.ofFloat(o0);
        o7 = api.com.google.android.material.transition.platform.FadeThroughProvider$1.$allocate();
        o1 = o7;
        o2 = arg1;
        i3 = bits1;
        i4 = bits2;
        i5 = bits3;
        i6 = bits4;
        ((api.com.google.android.material.transition.platform.FadeThroughProvider$1) o1).$init(o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(o7);
        oA1 = api.com.google.android.material.transition.platform.FadeThroughProvider$2.$allocate();
        ((api.com.google.android.material.transition.platform.FadeThroughProvider$2) oA1).$init(arg1, Float.intBitsToFloat(bits5));
        ((api.android.animation.Animator) o0).addListener(oA1);
        return o0;
    }

    /** createAppear(Landroid/view/ViewGroup;Landroid/view/View;)Landroid/animation/Animator; */
    public static Object createAppear(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg2).getAlpha());
                    i0 = 0;
                    o0 = null;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 != 0) { block = 3; continue; }
                case 1:
                    iA1 = 0x3f800000;
                case 2:
                    i5 = iA1;
                    block = 4; continue;
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg2).getAlpha());
                    block = 2; continue;
                case 4:
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.FadeThroughProvider) self).progressThreshold);
                    i4 = 0x3f800000;
                    i1 = 0;
                    o1 = null;
                    o0 = arg2;
                    i2 = i5;
                    arg1 = api.com.google.android.material.transition.platform.FadeThroughProvider.createFadeThroughAnimator(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    return arg1;
            }
        }
    }

    /** createDisappear(Landroid/view/ViewGroup;Landroid/view/View;)Landroid/animation/Animator; */
    public static Object createDisappear(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg2).getAlpha());
                    i0 = 0;
                    o0 = null;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 != 0) { block = 3; continue; }
                case 1:
                    iA1 = 0x3f800000;
                case 2:
                    i5 = iA1;
                    block = 4; continue;
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg2).getAlpha());
                    block = 2; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.FadeThroughProvider) self).progressThreshold);
                    i2 = 0;
                    o2 = null;
                    o0 = arg2;
                    i1 = i5;
                    arg1 = api.com.google.android.material.transition.platform.FadeThroughProvider.createFadeThroughAnimator(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    return arg1;
            }
        }
    }

    /** getProgressThreshold()F */
    public static float getProgressThreshold(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.FadeThroughProvider) self).progressThreshold);
        return Float.intBitsToFloat(i0);
    }

    /** setProgressThreshold(F)V */
    public static void setProgressThreshold(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.transition.platform.FadeThroughProvider) self).progressThreshold = Float.intBitsToFloat(bits1);
        return;
    }
}
