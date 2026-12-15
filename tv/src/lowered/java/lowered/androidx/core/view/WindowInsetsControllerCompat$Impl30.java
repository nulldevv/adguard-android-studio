package lowered.androidx.core.view;

/** WindowInsetsControllerCompat.java (androidx.core.view.WindowInsetsControllerCompat$Impl30) */
public final class WindowInsetsControllerCompat$Impl30 {
    /** Landroidx/core/view/WindowInsetsControllerCompat; */
    public Object mCompatController;
    /** Landroid/view/WindowInsetsController; */
    public Object mInsetsController;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mListeners;
    /** Landroidx/core/view/SoftwareKeyboardControllerCompat; */
    public Object mSoftwareKeyboardControllerCompat;
    /** Landroid/view/Window; */
    public Object mWindow;

    /** <init>(Landroid/view/Window;Landroidx/core/view/WindowInsetsControllerCompat;Landroidx/core/view/SoftwareKeyboardControllerCompat;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.H0.a(arg1);
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).$init(o0, arg2, arg3);
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mWindow = arg1;
        return;
    }

    /** <init>(Landroid/view/WindowInsetsController;Landroidx/core/view/WindowInsetsControllerCompat;Landroidx/core/view/SoftwareKeyboardControllerCompat;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl) self).$init();
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mListeners = o0;
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController = arg1;
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mCompatController = arg2;
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mSoftwareKeyboardControllerCompat = arg3;
        return;
    }

    /** a(Landroidx/core/view/WindowInsetsControllerCompat$Impl30;Landroidx/core/view/WindowInsetsControllerCompat$OnControllableInsetsChangedListener;Landroid/view/WindowInsetsController;I)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) arg1).lambda$addOnControllableInsetsChangedListener$0(arg2, arg3, arg4);
        return;
    }

    /** lambda$addOnControllableInsetsChangedListener$0(Landroidx/core/view/WindowInsetsControllerCompat$OnControllableInsetsChangedListener;Landroid/view/WindowInsetsController;I)V */
    public static void lambda$addOnControllableInsetsChangedListener$0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    if (o0 != arg2) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mCompatController;
                    ((api.androidx.core.view.WindowInsetsControllerCompat$OnControllableInsetsChangedListener) arg1).onControllableInsetsChanged(arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** addOnControllableInsetsChangedListener(Landroidx/core/view/WindowInsetsControllerCompat$OnControllableInsetsChangedListener;)V */
    public static void addOnControllableInsetsChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mListeners;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.core.view.M0.$allocate();
                    ((api.androidx.core.view.M0) o0).$init(self, arg1);
                    o1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mListeners;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                    arg1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    api.androidx.core.view.z.a(arg1, o0);
                    return;
            }
        }
    }

    /** controlWindowInsetsAnimation(IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Landroidx/core/view/WindowInsetsAnimationControlListenerCompat;)V */
    public static void controlWindowInsetsAnimation(Object self, int arg1, long arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        long l2 = 0L;
        o6 = api.androidx.core.view.WindowInsetsControllerCompat$Impl30$1.$allocate();
        ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30$1) o6).$init(self, arg5);
        o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
        i1 = arg1;
        l2 = arg2;
        o4 = arg3;
        o5 = arg4;
        api.androidx.core.view.I0.a(o0, i1, l2, o4, o5, o6);
        return;
    }

    /** getSystemBarsBehavior()I */
    public static int getSystemBarsBehavior(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
        i0 = api.androidx.core.view.L0.a(o0);
        return i0;
    }

    /** hide(I)V */
    public static void hide(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & 8;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mSoftwareKeyboardControllerCompat;
                    ((api.androidx.core.view.SoftwareKeyboardControllerCompat) o0).hide();
                case 2:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    arg1 = arg1 & -9;
                    api.androidx.core.view.B.a(o0, arg1);
                    return;
            }
        }
    }

    /** isAppearanceLightNavigationBars()Z */
    public static int isAppearanceLightNavigationBars(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    i1 = 0;
                    o1 = null;
                    api.androidx.core.splashscreen.q.a(o0, i1, i1);
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    i0 = api.androidx.core.view.G0.a(o0);
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    return i1;
            }
        }
    }

    /** isAppearanceLightStatusBars()Z */
    public static int isAppearanceLightStatusBars(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    i1 = 0;
                    o1 = null;
                    api.androidx.core.splashscreen.q.a(o0, i1, i1);
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    i0 = api.androidx.core.view.G0.a(o0);
                    i0 = i0 & 8;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    return i1;
            }
        }
    }

    /** removeOnControllableInsetsChangedListener(Landroidx/core/view/WindowInsetsControllerCompat$OnControllableInsetsChangedListener;)V */
    public static void removeOnControllableInsetsChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mListeners;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).remove(arg1);
                    arg1 = api.androidx.core.view.K0.a(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    api.androidx.core.view.A.a(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setAppearanceLightNavigationBars(Z)V */
    public static void setAppearanceLightNavigationBars(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mWindow;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).setSystemUiFlag(i0);
                case 3:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    api.androidx.core.splashscreen.q.a(oA1, i0, i0);
                    block = 7; continue;
                case 4:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mWindow;
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).unsetSystemUiFlag(i0);
                case 6:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    i1 = 0;
                    o1 = null;
                    api.androidx.core.splashscreen.q.a(oA1, i1, i0);
                case 7:
                    return;
            }
        }
    }

    /** setAppearanceLightStatusBars(Z)V */
    public static void setAppearanceLightStatusBars(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8192;
                    i1 = 8;
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mWindow;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).setSystemUiFlag(i0);
                case 3:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    api.androidx.core.splashscreen.q.a(oA1, i1, i1);
                    block = 7; continue;
                case 4:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mWindow;
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).unsetSystemUiFlag(i0);
                case 6:
                    oA1 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    i0 = 0;
                    o0 = null;
                    api.androidx.core.splashscreen.q.a(oA1, i0, i1);
                case 7:
                    return;
            }
        }
    }

    /** setSystemBarsBehavior(I)V */
    public static void setSystemBarsBehavior(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
        api.androidx.core.view.J0.a(o0, arg1);
        return;
    }

    /** setSystemUiFlag(I)V */
    public static void setSystemUiFlag(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mWindow;
        o0 = ((api.android.view.Window) o0).getDecorView();
        i1 = ((api.android.view.View) o0).getSystemUiVisibility();
        arg1 = arg1 | i1;
        ((api.android.view.View) o0).setSystemUiVisibility(arg1);
        return;
    }

    /** show(I)V */
    public static void show(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & 8;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mSoftwareKeyboardControllerCompat;
                    ((api.androidx.core.view.SoftwareKeyboardControllerCompat) o0).show();
                case 2:
                    o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mInsetsController;
                    arg1 = arg1 & -9;
                    api.androidx.core.view.y.a(o0, arg1);
                    return;
            }
        }
    }

    /** unsetSystemUiFlag(I)V */
    public static void unsetSystemUiFlag(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsControllerCompat$Impl30) self).mWindow;
        o0 = ((api.android.view.Window) o0).getDecorView();
        i1 = ((api.android.view.View) o0).getSystemUiVisibility();
        arg1 = ~arg1;
        arg1 = arg1 & i1;
        ((api.android.view.View) o0).setSystemUiVisibility(arg1);
        return;
    }
}
