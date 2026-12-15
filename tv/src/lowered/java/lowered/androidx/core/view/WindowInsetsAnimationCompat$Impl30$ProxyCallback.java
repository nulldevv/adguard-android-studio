package lowered.androidx.core.view;

/** WindowInsetsAnimationCompat.java (androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) */
public final class WindowInsetsAnimationCompat$Impl30$ProxyCallback {
    /** Ljava/util/HashMap; */
    public Object mAnimations;
    /** Landroidx/core/view/WindowInsetsAnimationCompat$Callback; */
    public Object mCompat;
    /** Ljava/util/List; */
    public Object mRORunningAnimations;
    /** Ljava/util/ArrayList; */
    public Object mTmpRunningAnimations;

    /** <init>(Landroidx/core/view/WindowInsetsAnimationCompat$Callback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) arg1).getDispatchMode();
        ((api.android.view.WindowInsetsAnimation$Callback) self).$init(i0);
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mAnimations = o0;
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mCompat = arg1;
        return;
    }

    /** getWindowInsetsAnimationCompat(Landroid/view/WindowInsetsAnimation;)Landroidx/core/view/WindowInsetsAnimationCompat; */
    public static Object getWindowInsetsAnimationCompat(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mAnimations;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.WindowInsetsAnimationCompat.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.WindowInsetsAnimationCompat.toWindowInsetsAnimationCompat(arg1);
                    o1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mAnimations;
                    ((api.java.util.HashMap) o1).put(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** onEnd(Landroid/view/WindowInsetsAnimation;)V */
    public static void onEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mCompat;
        o1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).getWindowInsetsAnimationCompat(arg1);
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).onEnd(o1);
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mAnimations;
        ((api.java.util.HashMap) o0).remove(arg1);
        return;
    }

    /** onPrepare(Landroid/view/WindowInsetsAnimation;)V */
    public static void onPrepare(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mCompat;
        arg1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).getWindowInsetsAnimationCompat(arg1);
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).onPrepare(arg1);
        return;
    }

    /** onProgress(Landroid/view/WindowInsets;Ljava/util/List;)Landroid/view/WindowInsets; */
    public static Object onProgress(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mTmpRunningAnimations;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg2).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mTmpRunningAnimations = o0;
                    o0 = api.java.util.Collections.unmodifiableList(o0);
                    ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mRORunningAnimations = o0;
                    block = 3; continue;
                case 2:
                    ((api.java.util.ArrayList) o0).clear();
                case 3:
                    i0 = ((api.java.util.List) arg2).size();
                    i0 = i0 + -1;
                case 4:
                    if (i0 < 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = api.androidx.core.view.W.a(o1);
                    o2 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).getWindowInsetsAnimationCompat(o1);
                    i1 = Float.floatToRawIntBits(api.androidx.core.view.P.a(o1));
                    ((api.androidx.core.view.WindowInsetsAnimationCompat) o2).setFraction(Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mTmpRunningAnimations;
                    ((api.java.util.ArrayList) o1).add(o2);
                    i0 = i0 + -1;
                    block = 4; continue;
                case 6:
                    arg2 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mCompat;
                    arg1 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(arg1);
                    o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mRORunningAnimations;
                    arg1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) arg2).onProgress(arg1, o0);
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).toWindowInsets();
                    return arg1;
            }
        }
    }

    /** onStart(Landroid/view/WindowInsetsAnimation;Landroid/view/WindowInsetsAnimation$Bounds;)Landroid/view/WindowInsetsAnimation$Bounds; */
    public static Object onStart(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).mCompat;
        arg1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) self).getWindowInsetsAnimationCompat(arg1);
        arg2 = api.androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat.toBoundsCompat(arg2);
        arg1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).onStart(arg1, arg2);
        arg1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat) arg1).toBounds();
        return arg1;
    }
}
