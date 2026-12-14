package lowered.androidx.core.view;

/** androidx.core.view.WindowInsetsControllerCompat$Impl20 */
public final class WindowInsetsControllerCompat$Impl20 {
    /** Landroidx/core/view/SoftwareKeyboardControllerCompat; */
    public Object mSoftwareKeyboardControllerCompat;
    /** Landroid/view/Window; */
    public Object mWindow;

    /** <init>(Landroid/view/Window;Landroidx/core/view/SoftwareKeyboardControllerCompat;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl) self).$init();
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).mWindow = arg1;
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).mSoftwareKeyboardControllerCompat = arg2;
        return;
    }

    /** hideForType(I)V */
    public static void hideForType(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 6; continue; }
                case 2:
                    i0 = 8;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).mSoftwareKeyboardControllerCompat;
                    ((api.androidx.core.view.SoftwareKeyboardControllerCompat) oA1).hide();
                case 5:
                    return;
                case 6:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).setSystemUiFlag(i0);
                    return;
                case 7:
                    arg1 = 4;
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).setSystemUiFlag(arg1);
                    return;
            }
        }
    }

    /** showForType(I)V */
    public static void showForType(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 6; continue; }
                case 2:
                    i0 = 8;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).mSoftwareKeyboardControllerCompat;
                    ((api.androidx.core.view.SoftwareKeyboardControllerCompat) oA1).show();
                case 5:
                    return;
                case 6:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).unsetSystemUiFlag(i0);
                    return;
                case 7:
                    arg1 = 4;
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).unsetSystemUiFlag(arg1);
                    arg1 = 1024;
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).unsetWindowFlag(arg1);
                    return;
            }
        }
    }

    /** addOnControllableInsetsChangedListener(Landroidx/core/view/WindowInsetsControllerCompat$OnControllableInsetsChangedListener;)V */
    public static void addOnControllableInsetsChangedListener(Object self, Object arg1) throws Throwable {
        return;
    }

    /** controlWindowInsetsAnimation(IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Landroidx/core/view/WindowInsetsAnimationControlListenerCompat;)V */
    public static void controlWindowInsetsAnimation(Object self, int arg1, long arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        return;
    }

    /** getSystemBarsBehavior()I */
    public static int getSystemBarsBehavior(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** hide(I)V */
    public static void hide(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    i1 = 256;
                    if (i0 > i1) { block = 6; continue; }
                case 2:
                    i1 = arg1 & i0;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).hideForType(i0);
                case 5:
                    i0 = i0 << 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** removeOnControllableInsetsChangedListener(Landroidx/core/view/WindowInsetsControllerCompat$OnControllableInsetsChangedListener;)V */
    public static void removeOnControllableInsetsChangedListener(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setSystemBarsBehavior(I)V */
    public static void setSystemBarsBehavior(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                    i1 = 4096;
                    i2 = 2048;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).unsetSystemUiFlag(i2);
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).setSystemUiFlag(i1);
                    block = 7; continue;
                case 5:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).unsetSystemUiFlag(i1);
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).setSystemUiFlag(i2);
                    block = 7; continue;
                case 6:
                    arg1 = 6144;
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).unsetSystemUiFlag(arg1);
                case 7:
                    return;
            }
        }
    }

    /** setSystemUiFlag(I)V */
    public static void setSystemUiFlag(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).mWindow;
        o0 = ((api.android.view.Window) o0).getDecorView();
        i1 = ((api.android.view.View) o0).getSystemUiVisibility();
        arg1 = arg1 | i1;
        ((api.android.view.View) o0).setSystemUiVisibility(arg1);
        return;
    }

    /** setWindowFlag(I)V */
    public static void setWindowFlag(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).mWindow;
        ((api.android.view.Window) o0).addFlags(arg1);
        return;
    }

    /** show(I)V */
    public static void show(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    i1 = 256;
                    if (i0 > i1) { block = 6; continue; }
                case 2:
                    i1 = arg1 & i0;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).showForType(i0);
                case 5:
                    i0 = i0 << 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** unsetSystemUiFlag(I)V */
    public static void unsetSystemUiFlag(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).mWindow;
        o0 = ((api.android.view.Window) o0).getDecorView();
        i1 = ((api.android.view.View) o0).getSystemUiVisibility();
        arg1 = ~arg1;
        arg1 = arg1 & i1;
        ((api.android.view.View) o0).setSystemUiVisibility(arg1);
        return;
    }

    /** unsetWindowFlag(I)V */
    public static void unsetWindowFlag(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl20) self).mWindow;
        ((api.android.view.Window) o0).clearFlags(arg1);
        return;
    }
}
