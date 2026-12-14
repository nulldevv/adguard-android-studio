package androidx.core.splashscreen;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final androidx.core.splashscreen.SplashScreenViewProvider e;
    public final androidx.core.splashscreen.SplashScreen$OnExitAnimationListener i;

    public b(androidx.core.splashscreen.SplashScreenViewProvider splashScreenViewProvider, androidx.core.splashscreen.SplashScreen$OnExitAnimationListener onExitAnimationListener) {
        this.e = splashScreenViewProvider;
        this.i = onExitAnimationListener;
    }

    public final void run() {
        androidx.core.splashscreen.SplashScreenViewProvider splashScreenViewProvider = this.e;
        androidx.core.splashscreen.SplashScreen$OnExitAnimationListener onExitAnimationListener = this.i;
        androidx.core.splashscreen.SplashScreen$Impl.b(splashScreenViewProvider, onExitAnimationListener);
    }
}
