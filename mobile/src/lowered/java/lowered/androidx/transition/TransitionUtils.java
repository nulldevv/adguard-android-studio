package lowered.androidx.transition;

/** TransitionUtils.java (androidx.transition.TransitionUtils) */
public final class TransitionUtils {
    public static final boolean HAS_IS_ATTACHED_TO_WINDOW = false;
    public static final boolean HAS_OVERLAY = false;
    public static final boolean HAS_PICTURE_BITMAP = false;
    public static final int MAX_IMAGE_SIZE = 1048576;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = 1;
        api.androidx.transition.TransitionUtils.HAS_IS_ATTACHED_TO_WINDOW = i0;
        api.androidx.transition.TransitionUtils.HAS_OVERLAY = i0;
        api.androidx.transition.TransitionUtils.HAS_PICTURE_BITMAP = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** copyViewImage(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)Landroid/view/View; */
    public static Object copyViewImage(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    i1 = ((api.android.view.View) arg3).getScrollX();
                    i1 = -i1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    iA2 = ((api.android.view.View) arg3).getScrollY();
                    iA2 = -iA2;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    ((api.android.graphics.Matrix) o0).setTranslate(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA2));
                    api.androidx.transition.ViewUtils.transformMatrixToGlobal(arg2, o0);
                    api.androidx.transition.ViewUtils.transformMatrixToLocal(arg1, o0);
                    arg3 = api.android.graphics.RectF.$allocate();
                    i1 = ((api.android.view.View) arg2).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.view.View) arg2).getHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.RectF) arg3).$init(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    ((api.android.graphics.Matrix) o0).mapRect(arg3);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).left);
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).top);
                    i2 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).right);
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).bottom);
                    i4 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    o5 = api.android.widget.ImageView.$allocate();
                    o6 = ((api.android.view.View) arg2).getContext();
                    ((api.android.widget.ImageView) o5).$init(o6);
                    o6 = api.android.widget.ImageView$ScaleType.CENTER_CROP;
                    ((api.android.widget.ImageView) o5).setScaleType(o6);
                    arg1 = api.androidx.transition.TransitionUtils.createViewBitmap(arg2, o0, arg3, arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.ImageView) o5).setImageBitmap(arg1);
                case 2:
                    iA0 = i3 - i1;
                    iA1 = 0x40000000;
                    iA0 = api.android.view.View$MeasureSpec.makeMeasureSpec(iA0, iA1);
                    iA2 = i4 - i2;
                    iA1 = api.android.view.View$MeasureSpec.makeMeasureSpec(iA2, iA1);
                    ((api.android.view.View) o5).measure(iA0, iA1);
                    ((api.android.view.View) o5).layout(i1, i2, i3, i4);
                    return o5;
            }
        }
    }

    /** createViewBitmap(Landroid/view/View;Landroid/graphics/Matrix;Landroid/graphics/RectF;Landroid/view/ViewGroup;)Landroid/graphics/Bitmap; */
    public static Object createViewBitmap(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.TransitionUtils.HAS_IS_ATTACHED_TO_WINDOW;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).isAttachedToWindow();
                    i0 = i0 ^ 1;
                    if (arg4 != null) { block = 3; continue; }
                case 2:
                    i2 = i1;
                    block = 5; continue;
                case 3:
                    i2 = ((api.android.view.View) arg4).isAttachedToWindow();
                    block = 5; continue;
                case 4:
                    i0 = i1;
                    i2 = i0;
                case 5:
                    i3 = api.androidx.transition.TransitionUtils.HAS_OVERLAY;
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 10; continue; }
                case 6:
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    return o4;
                case 9:
                    o1 = ((api.android.view.View) arg1).getParent();
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    i2 = ((api.android.view.ViewGroup) o1).indexOfChild(arg1);
                    o5 = ((api.android.view.ViewGroup) arg4).getOverlay();
                    ((api.android.view.ViewGroupOverlay) o5).add(arg1);
                    block = 11; continue;
                case 10:
                    i2 = i1;
                    o1 = o4;
                case 11:
                    i5 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).width());
                    i5 = api.java.lang.Math.round(Float.intBitsToFloat(i5));
                    i6 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).height());
                    i6 = api.java.lang.Math.round(Float.intBitsToFloat(i6));
                    if (i5 <= 0) { block = 16; continue; }
                case 12:
                    if (i6 <= 0) { block = 16; continue; }
                case 13:
                    i4 = i5 * i6;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i7 = 0x49800000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i4));
                    i4 = 0x3f800000;
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i4), Float.intBitsToFloat(i7)));
                    i5 = Float.floatToRawIntBits((float) i5);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i5 = api.java.lang.Math.round(Float.intBitsToFloat(i5));
                    i6 = Float.floatToRawIntBits((float) i6);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i4));
                    i6 = api.java.lang.Math.round(Float.intBitsToFloat(i6));
                    i7 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).left);
                    i7 = Float.floatToRawIntBits(-Float.intBitsToFloat(i7));
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).top);
                    iA2 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA2));
                    ((api.android.graphics.Matrix) arg2).postTranslate(Float.intBitsToFloat(i7), Float.intBitsToFloat(iA2));
                    ((api.android.graphics.Matrix) arg2).postScale(Float.intBitsToFloat(i4), Float.intBitsToFloat(i4));
                    iA2 = api.androidx.transition.TransitionUtils.HAS_PICTURE_BITMAP;
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    arg3 = api.android.graphics.Picture.$allocate();
                    ((api.android.graphics.Picture) arg3).$init();
                    o4 = ((api.android.graphics.Picture) arg3).beginRecording(i5, i6);
                    ((api.android.graphics.Canvas) o4).concat(arg2);
                    ((api.android.view.View) arg1).draw(o4);
                    ((api.android.graphics.Picture) arg3).endRecording();
                    o4 = api.android.graphics.Bitmap.createBitmap(arg3);
                    block = 16; continue;
                case 15:
                    arg3 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o4 = api.android.graphics.Bitmap.createBitmap(i5, i6, arg3);
                    arg3 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) arg3).$init(o4);
                    ((api.android.graphics.Canvas) arg3).concat(arg2);
                    ((api.android.view.View) arg1).draw(arg3);
                case 16:
                    if (i3 == 0) { block = 19; continue; }
                case 17:
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    arg2 = ((api.android.view.ViewGroup) arg4).getOverlay();
                    ((api.android.view.ViewGroupOverlay) arg2).remove(arg1);
                    ((api.android.view.ViewGroup) o1).addView(arg1, i2);
                case 19:
                    return o4;
            }
        }
    }

    /** mergeAnimators(Landroid/animation/Animator;Landroid/animation/Animator;)Landroid/animation/Animator; */
    public static Object mergeAnimators(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    arg1 = new api.android.animation.Animator[] {(api.android.animation.Animator) arg1, (api.android.animation.Animator) arg2};
                    ((api.android.animation.AnimatorSet) o0).playTogether(arg1);
                    return o0;
            }
        }
    }
}
