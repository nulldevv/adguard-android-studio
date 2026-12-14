package lowered.androidx.core.view;

/** androidx.core.view.WindowInsetsAnimationCompat$Callback */
public abstract class WindowInsetsAnimationCompat$Callback {
    public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
    public static int DISPATCH_MODE_STOP;
    /** Landroid/view/WindowInsets; */
    public Object mDispachedInsets;
    public int mDispatchMode;

    /** onProgress(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat; */
    public abstract Object onProgress(Object arg1, Object arg2);

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) self).mDispatchMode = arg1;
        return;
    }

    /** getDispatchMode()I */
    public static int getDispatchMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) self).mDispatchMode;
        return i0;
    }

    /** onEnd(Landroidx/core/view/WindowInsetsAnimationCompat;)V */
    public static void onEnd(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onPrepare(Landroidx/core/view/WindowInsetsAnimationCompat;)V */
    public static void onPrepare(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onStart(Landroidx/core/view/WindowInsetsAnimationCompat;Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;)Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat; */
    public static Object onStart(Object self, Object arg1, Object arg2) throws Throwable {
        return arg2;
    }
}
