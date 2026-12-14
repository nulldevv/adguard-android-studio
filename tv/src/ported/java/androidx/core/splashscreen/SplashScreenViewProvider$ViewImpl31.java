package androidx.core.splashscreen;

/** SplashScreenViewProvider.kt */
final class SplashScreenViewProvider$ViewImpl31 extends androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl {
    public android.window.SplashScreenView platformView;

    public SplashScreenViewProvider$ViewImpl31(android.app.Activity activity) {
        super(activity);
        kotlin.jvm.internal.p.f((Object) activity, "activity");
    }

    public void createSplashScreenView() {

    }

    public long getIconAnimationDurationMillis() {
        android.window.SplashScreenView splashScreenView = this.getPlatformView();
        java.time.Duration duration = androidx.core.splashscreen.n.a(splashScreenView);
        if (duration == null) {
            return 0L;
        }
        long value = duration.toMillis();
        return value;
    }

    public long getIconAnimationStartMillis() {
        android.window.SplashScreenView splashScreenView = this.getPlatformView();
        java.time.Instant instant = androidx.core.splashscreen.m.a(splashScreenView);
        if (instant == null) {
            return 0L;
        }
        long value = instant.toEpochMilli();
        return value;
    }

    public android.view.View getIconView() {
        android.window.SplashScreenView splashScreenView = this.getPlatformView();
        android.view.View view = androidx.core.splashscreen.l.a(splashScreenView);
        kotlin.jvm.internal.p.c((Object) view);
        return view;
    }

    public final android.window.SplashScreenView getPlatformView() {
        android.window.SplashScreenView splashScreenView = this.platformView;
        if (splashScreenView == null) {
            kotlin.jvm.internal.p.w("platformView");
            return null;
        }
        return splashScreenView;
    }

    public android.view.ViewGroup getSplashScreenView() {
        android.window.SplashScreenView splashScreenView = this.getSplashScreenViewTyped();
        return (android.view.ViewGroup) splashScreenView;
    }

    public android.window.SplashScreenView getSplashScreenViewTyped() {
        return this.getPlatformView();
    }

    public void remove() {
        android.window.SplashScreenView splashScreenView = this.getPlatformView();
        androidx.core.splashscreen.o.a(splashScreenView);
        android.app.Activity activity = this.getActivity();
        android.content.res.Resources.Theme theme = ((android.content.Context) activity).getTheme();
        kotlin.jvm.internal.p.e((Object) theme, "activity.theme");
        android.app.Activity activity2 = this.getActivity();
        android.view.Window window = activity2.getWindow();
        android.view.View view = window.getDecorView();
        kotlin.jvm.internal.p.e((Object) view, "activity.window.decorView");
        androidx.core.splashscreen.ThemeUtils$Api31.applyThemesSystemBarAppearance$default(theme, view, (android.util.TypedValue) null, 4, (Object) null);
    }

    public final void setPlatformView(android.window.SplashScreenView splashScreenView) {
        kotlin.jvm.internal.p.f((Object) splashScreenView, "<set-?>");
        this.platformView = splashScreenView;
    }
}
