package lowered.com.google.android.material.bottomsheet;

/** com.google.android.material.bottomsheet.InsetsAnimationCallback */
public final class InsetsAnimationCallback {
    public int startTranslationY;
    public int startY;
    /** [I */
    public int[] tmpLocation;
    /** Landroid/view/View; */
    public Object view;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) self).$init(i0);
        i0 = 2;
        o0 = new int[i0];
        ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).tmpLocation = o0;
        ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).view = arg1;
        return;
    }

    /** onEnd(Landroidx/core/view/WindowInsetsAnimationCompat;)V */
    public static void onEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).view;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
        return;
    }

    /** onPrepare(Landroidx/core/view/WindowInsetsAnimationCompat;)V */
    public static void onPrepare(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        arg1 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).view;
        o0 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).tmpLocation;
        ((api.android.view.View) arg1).getLocationOnScreen(o0);
        arg1 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).tmpLocation;
        i0 = 1;
        iA1 = ((int[]) arg1)[i0];
        ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).startY = iA1;
        return;
    }

    /** onProgress(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object onProgress(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.WindowInsetsAnimationCompat.class);
                    i1 = ((api.androidx.core.view.WindowInsetsAnimationCompat) o0).getTypeMask();
                    i2 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    i1 = i1 & i2;
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    iA2 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).startTranslationY;
                    i1 = 0;
                    o1 = null;
                    i0 = Float.floatToRawIntBits(((api.androidx.core.view.WindowInsetsAnimationCompat) o0).getInterpolatedFraction());
                    iA2 = api.com.google.android.material.animation.AnimationUtils.lerp(iA2, i1, Float.intBitsToFloat(i0));
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    o0 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).view;
                    ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(iA2));
                case 4:
                    return arg1;
            }
        }
    }

    /** onStart(Landroidx/core/view/WindowInsetsAnimationCompat;Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;)Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat; */
    public static Object onStart(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        arg1 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).view;
        o0 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).tmpLocation;
        ((api.android.view.View) arg1).getLocationOnScreen(o0);
        arg1 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).tmpLocation;
        i0 = 1;
        iA1 = ((int[]) arg1)[i0];
        i0 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).startY;
        i0 = i0 - iA1;
        ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).startTranslationY = i0;
        arg1 = ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) self).view;
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
        return arg2;
    }
}
