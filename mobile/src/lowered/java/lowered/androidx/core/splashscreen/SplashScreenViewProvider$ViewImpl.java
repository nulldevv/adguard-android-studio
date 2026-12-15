package lowered.androidx.core.splashscreen;

/** SplashScreenViewProvider.kt (androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) */
public final class SplashScreenViewProvider$ViewImpl {
    /** Le7/g; */
    public Object _splashScreenView;
    /** Landroid/app/Activity; */
    public Object activity;

    /** <init>(Landroid/app/Activity;)V */
    public static void initialize(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self).activity = activity;
        activity = api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl$_splashScreenView$2.$allocate();
        ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl$_splashScreenView$2) activity).$init(self);
        activity = api.e7.h.b(activity);
        ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self)._splashScreenView = activity;
        return;
    }

    /** get_splashScreenView()Landroid/view/ViewGroup; */
    public static Object get_splashScreenView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self)._splashScreenView;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
        return o0;
    }

    /** createSplashScreenView()V */
    public static void createSplashScreenView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self).activity;
                    i1 = 0x1020002;
                    o0 = ((api.android.app.Activity) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    o0 = ((api.android.view.View) o0).getRootView();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self).get_splashScreenView();
                    ((api.android.view.ViewGroup) o0).addView(o1);
                case 5:
                    return;
            }
        }
    }

    /** getActivity()Landroid/app/Activity; */
    public static Object getActivity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self).activity;
        return o0;
    }

    /** getIconAnimationDurationMillis()J */
    public static long getIconAnimationDurationMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        return l0;
    }

    /** getIconAnimationStartMillis()J */
    public static long getIconAnimationStartMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        return l0;
    }

    /** getIconView()Landroid/view/View; */
    public static Object getIconView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self).getSplashScreenView();
        i1 = api.androidx.core.splashscreen.R$id.splashscreen_icon_view;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o1 = "splashScreenView.findVie\u2026d.splashscreen_icon_view)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** getSplashScreenView()Landroid/view/ViewGroup; */
    public static Object getSplashScreenView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self).get_splashScreenView();
        return o0;
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self).getSplashScreenView();
                    o0 = ((api.android.view.View) o0).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) self).getSplashScreenView();
                    ((api.android.view.ViewGroup) o0).removeView(o1);
                case 5:
                    return;
            }
        }
    }
}
