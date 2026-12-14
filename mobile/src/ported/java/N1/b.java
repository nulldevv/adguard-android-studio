package N1;

/** R8$$SyntheticClass */
public final class b implements androidx.core.splashscreen.SplashScreen$OnExitAnimationListener {
    public final kotlin.jvm.internal.G a;
    public final com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView b;

    public b(kotlin.jvm.internal.G item, com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView) {
        this.a = item;
        this.b = lottieAnimationView;
    }

    public final void onSplashScreenExit(androidx.core.splashscreen.SplashScreenViewProvider splashScreenViewProvider) {
        kotlin.jvm.internal.G item = this.a;
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView = this.b;
        N1.c.q(item, lottieAnimationView, splashScreenViewProvider);
    }
}
