package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.MultiViewUpdateListener */
public final class MultiViewUpdateListener {
    /** Lcom/google/android/material/internal/MultiViewUpdateListener$Listener; */
    public Object listener;
    /** [Landroid/view/View; */
    public Object[] views;

    /** <init>(Lcom/google/android/material/internal/MultiViewUpdateListener$Listener;Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) self).listener = arg1;
        iA1 = 0;
        arg1 = null;
        arg1 = new api.android.view.View[iA1];
        arg1 = ((api.java.util.Collection) arg2).toArray(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View[].class);
        ((api.com.google.android.material.internal.MultiViewUpdateListener) self).views = arg1;
        return;
    }

    /** <init>(Lcom/google/android/material/internal/MultiViewUpdateListener$Listener;[Landroid/view/View;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) self).listener = arg1;
        ((api.com.google.android.material.internal.MultiViewUpdateListener) self).views = arg2;
        return;
    }

    /** a(Landroid/animation/ValueAnimator;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.google.android.material.internal.MultiViewUpdateListener.setScale(arg1, arg2);
        return;
    }

    /** alphaListener(Ljava/util/Collection;)Lcom/google/android/material/internal/MultiViewUpdateListener; */
    public static Object alphaListener(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.MultiViewUpdateListener.$allocate();
        o1 = api.com.google.android.material.internal.e.$allocate();
        ((api.com.google.android.material.internal.e) o1).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) o0).$init(o1, arg1);
        return o0;
    }

    /** alphaListener([Landroid/view/View;)Lcom/google/android/material/internal/MultiViewUpdateListener; */
    public static Object alphaListener$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.MultiViewUpdateListener.$allocate();
        o1 = api.com.google.android.material.internal.e.$allocate();
        ((api.com.google.android.material.internal.e) o1).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) o0).$init$2(o1, arg1);
        return o0;
    }

    /** b(Landroid/animation/ValueAnimator;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.google.android.material.internal.MultiViewUpdateListener.setTranslationY(arg1, arg2);
        return;
    }

    /** c(Landroid/animation/ValueAnimator;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        api.com.google.android.material.internal.MultiViewUpdateListener.setAlpha(arg1, arg2);
        return;
    }

    /** d(Landroid/animation/ValueAnimator;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.com.google.android.material.internal.MultiViewUpdateListener.setTranslationX(arg1, arg2);
        return;
    }

    /** scaleListener(Ljava/util/Collection;)Lcom/google/android/material/internal/MultiViewUpdateListener; */
    public static Object scaleListener(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.MultiViewUpdateListener.$allocate();
        o1 = api.com.google.android.material.internal.c.$allocate();
        ((api.com.google.android.material.internal.c) o1).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) o0).$init(o1, arg1);
        return o0;
    }

    /** scaleListener([Landroid/view/View;)Lcom/google/android/material/internal/MultiViewUpdateListener; */
    public static Object scaleListener$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.MultiViewUpdateListener.$allocate();
        o1 = api.com.google.android.material.internal.c.$allocate();
        ((api.com.google.android.material.internal.c) o1).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) o0).$init$2(o1, arg1);
        return o0;
    }

    /** setAlpha(Landroid/animation/ValueAnimator;Landroid/view/View;)V */
    public static void setAlpha(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        ((api.android.view.View) arg2).setAlpha(Float.intBitsToFloat(iA0));
        return;
    }

    /** setScale(Landroid/animation/ValueAnimator;Landroid/view/View;)V */
    public static void setScale(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        arg1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        i0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        ((api.android.view.View) arg2).setScaleX(Float.intBitsToFloat(i0));
        iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        ((api.android.view.View) arg2).setScaleY(Float.intBitsToFloat(iA0));
        return;
    }

    /** setTranslationX(Landroid/animation/ValueAnimator;Landroid/view/View;)V */
    public static void setTranslationX(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        ((api.android.view.View) arg2).setTranslationX(Float.intBitsToFloat(iA0));
        return;
    }

    /** setTranslationY(Landroid/animation/ValueAnimator;Landroid/view/View;)V */
    public static void setTranslationY(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        ((api.android.view.View) arg2).setTranslationY(Float.intBitsToFloat(iA0));
        return;
    }

    /** translationXListener(Ljava/util/Collection;)Lcom/google/android/material/internal/MultiViewUpdateListener; */
    public static Object translationXListener(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.MultiViewUpdateListener.$allocate();
        o1 = api.com.google.android.material.internal.b.$allocate();
        ((api.com.google.android.material.internal.b) o1).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) o0).$init(o1, arg1);
        return o0;
    }

    /** translationXListener([Landroid/view/View;)Lcom/google/android/material/internal/MultiViewUpdateListener; */
    public static Object translationXListener$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.MultiViewUpdateListener.$allocate();
        o1 = api.com.google.android.material.internal.b.$allocate();
        ((api.com.google.android.material.internal.b) o1).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) o0).$init$2(o1, arg1);
        return o0;
    }

    /** translationYListener(Ljava/util/Collection;)Lcom/google/android/material/internal/MultiViewUpdateListener; */
    public static Object translationYListener(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.MultiViewUpdateListener.$allocate();
        o1 = api.com.google.android.material.internal.d.$allocate();
        ((api.com.google.android.material.internal.d) o1).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) o0).$init(o1, arg1);
        return o0;
    }

    /** translationYListener([Landroid/view/View;)Lcom/google/android/material/internal/MultiViewUpdateListener; */
    public static Object translationYListener$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.MultiViewUpdateListener.$allocate();
        o1 = api.com.google.android.material.internal.d.$allocate();
        ((api.com.google.android.material.internal.d) o1).$init();
        ((api.com.google.android.material.internal.MultiViewUpdateListener) o0).$init$2(o1, arg1);
        return o0;
    }

    /** onAnimationUpdate(Landroid/animation/ValueAnimator;)V */
    public static void onAnimationUpdate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.MultiViewUpdateListener) self).views;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.com.google.android.material.internal.MultiViewUpdateListener) self).listener;
                    ((api.com.google.android.material.internal.MultiViewUpdateListener$Listener) o4).onAnimationUpdate(arg1, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
