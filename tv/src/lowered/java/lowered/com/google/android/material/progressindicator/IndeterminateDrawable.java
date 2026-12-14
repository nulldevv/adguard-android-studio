package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.IndeterminateDrawable */
public final class IndeterminateDrawable {
    /** Lcom/google/android/material/progressindicator/IndeterminateAnimatorDelegate; */
    public Object animatorDelegate;
    /** Lcom/google/android/material/progressindicator/DrawingDelegate; */
    public Object drawingDelegate;

    /** <init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec;Lcom/google/android/material/progressindicator/DrawingDelegate;Lcom/google/android/material/progressindicator/IndeterminateAnimatorDelegate;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$init(arg1, arg2);
        ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).setDrawingDelegate(arg3);
        ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).setAnimatorDelegate(arg4);
        return;
    }

    /** createCircularDrawable(Landroid/content/Context;Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)Lcom/google/android/material/progressindicator/IndeterminateDrawable; */
    public static Object createCircularDrawable(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.google.android.material.progressindicator.IndeterminateDrawable.$allocate();
        o1 = api.com.google.android.material.progressindicator.CircularDrawingDelegate.$allocate();
        ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o1).$init(arg2);
        o2 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.$allocate();
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) o2).$init(arg2);
        ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o0).$init(arg1, arg2, o1, o2);
        return o0;
    }

    /** createLinearDrawable(Landroid/content/Context;Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)Lcom/google/android/material/progressindicator/IndeterminateDrawable; */
    public static Object createLinearDrawable(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.progressindicator.IndeterminateDrawable.$allocate();
                    o1 = api.com.google.android.material.progressindicator.LinearDrawingDelegate.$allocate();
                    ((api.com.google.android.material.progressindicator.LinearDrawingDelegate) o1).$init(arg2);
                    i2 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) arg2).indeterminateAnimationType;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    o2 = api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.$allocate();
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate) o2).$init(arg2);
                    block = 3; continue;
                case 2:
                    o2 = api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.$allocate();
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) o2).$init(arg1, arg2);
                case 3:
                    ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o0).$init(arg1, arg2, o1, o2);
                    return o0;
            }
        }
    }

    /** clearAnimationCallbacks()V */
    public static void clearAnimationCallbacks(Object self) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$clearAnimationCallbacks();
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i1 = ((api.android.graphics.Rect) o1).isEmpty();
                    if (i1 != 0) { block = 8; continue; }
                case 1:
                    i1 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    i0 = ((api.android.graphics.Canvas) arg1).getClipBounds(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    ((api.android.graphics.Canvas) arg1).save();
                    o0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).drawingDelegate;
                    o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).getGrowFraction());
                    ((api.com.google.android.material.progressindicator.DrawingDelegate) o0).validateSpecAndAdjustCanvas(arg1, o1, Float.intBitsToFloat(i2));
                    o0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).drawingDelegate;
                    o1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).paint;
                    ((api.com.google.android.material.progressindicator.DrawingDelegate) o0).fillTrack(arg1, o1);
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).animatorDelegate;
                    o2 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) o1).segmentColors;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i0 >= i3) { block = 7; continue; }
                case 6:
                    o4 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).drawingDelegate;
                    o6 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).paint;
                    o1 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) o1).segmentPositions;
                    i3 = i0 * 2;
                    i7 = Float.floatToRawIntBits(((float[]) o1)[i3]);
                    i3 = i3 + 1;
                    i8 = Float.floatToRawIntBits(((float[]) o1)[i3]);
                    i9 = ((int[]) o2)[i0];
                    o5 = arg1;
                    ((api.com.google.android.material.progressindicator.DrawingDelegate) o4).fillIndicator(o5, o6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), i9);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    ((api.android.graphics.Canvas) arg1).restore();
                case 8:
                    return;
            }
        }
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$getAlpha();
        return i0;
    }

    /** getAnimatorDelegate()Lcom/google/android/material/progressindicator/IndeterminateAnimatorDelegate; */
    public static Object getAnimatorDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).animatorDelegate;
        return o0;
    }

    /** getDrawingDelegate()Lcom/google/android/material/progressindicator/DrawingDelegate; */
    public static Object getDrawingDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).drawingDelegate;
        return o0;
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).drawingDelegate;
        i0 = ((api.com.google.android.material.progressindicator.DrawingDelegate) o0).getPreferredHeight();
        return i0;
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).drawingDelegate;
        i0 = ((api.com.google.android.material.progressindicator.DrawingDelegate) o0).getPreferredWidth();
        return i0;
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$getOpacity();
        return i0;
    }

    /** hideNow()Z */
    public static int hideNow(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$hideNow();
        return i0;
    }

    /** isHiding()Z */
    public static int isHiding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$isHiding();
        return i0;
    }

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$isRunning();
        return i0;
    }

    /** isShowing()Z */
    public static int isShowing(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$isShowing();
        return i0;
    }

    /** registerAnimationCallback(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)V */
    public static void registerAnimationCallback(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$registerAnimationCallback(arg1);
        return;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$setAlpha(arg1);
        return;
    }

    /** setAnimatorDelegate(Lcom/google/android/material/progressindicator/IndeterminateAnimatorDelegate;)V */
    public static void setAnimatorDelegate(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).animatorDelegate = arg1;
        ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) arg1).registerDrawable(self);
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$setColorFilter(arg1);
        return;
    }

    /** setDrawingDelegate(Lcom/google/android/material/progressindicator/DrawingDelegate;)V */
    public static void setDrawingDelegate(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).drawingDelegate = arg1;
        ((api.com.google.android.material.progressindicator.DrawingDelegate) arg1).registerDrawable(self);
        return;
    }

    /** setVisible(ZZ)Z */
    public static int setVisible(Object self, int arg1, int arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$setVisible(arg1, arg2);
        return arg1;
    }

    /** setVisible(ZZZ)Z */
    public static int setVisible$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$setVisible(arg1, arg2, arg3);
        return arg1;
    }

    /** setVisibleInternal(ZZZ)Z */
    public static int setVisibleInternal(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$setVisibleInternal(arg1, arg2, arg3);
                    i0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).isRunning();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).animatorDelegate;
                    ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) o0).cancelAnimatorImmediately();
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animatorDurationScaleProvider;
                    o1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).context;
                    o1 = ((api.android.content.Context) o1).getContentResolver();
                    ((api.com.google.android.material.progressindicator.AnimatorDurationScaleProvider) o0).getSystemAnimatorDurationScale(o1);
                    if (arg1 == 0) { block = 6; continue; }
                case 3:
                    if (arg3 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA1 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) self).animatorDelegate;
                    ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) oA1).startAnimator();
                case 6:
                    return arg2;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$start();
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$stop();
        return;
    }

    /** unregisterAnimationCallback(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)Z */
    public static int unregisterAnimationCallback(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).$parent$unregisterAnimationCallback(arg1);
        return iA1;
    }
}
