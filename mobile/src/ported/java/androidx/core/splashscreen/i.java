package androidx.core.splashscreen;

/** R8$$SyntheticClass */
public final class i implements android.window.SplashScreen.OnExitAnimationListener {
    public final androidx.core.splashscreen.SplashScreen$Impl31 a;
    public final androidx.core.splashscreen.SplashScreen$OnExitAnimationListener b;

    public i(androidx.core.splashscreen.SplashScreen$Impl31 impl31, androidx.core.splashscreen.SplashScreen$OnExitAnimationListener onExitAnimationListener) {
        this.a = impl31;
        this.b = onExitAnimationListener;
    }

    public final void onSplashScreenExit(android.window.SplashScreenView splashScreenView) {
        androidx.core.splashscreen.SplashScreen$Impl31 impl31 = this.a;
        androidx.core.splashscreen.SplashScreen$OnExitAnimationListener onExitAnimationListener = this.b;
        androidx.core.splashscreen.SplashScreen$Impl31.c(impl31, onExitAnimationListener, splashScreenView);
    }
}
