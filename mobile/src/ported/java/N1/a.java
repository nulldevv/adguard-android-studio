package N1;

/** R8$$SyntheticClass */
public final class a implements androidx.core.splashscreen.SplashScreen$KeepOnScreenCondition {
    public final com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView a;

    public a(com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView) {
        this.a = lottieAnimationView;
    }

    public final boolean shouldKeepOnScreen() {
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView = this.a;
        return N1.c.r(lottieAnimationView);
    }
}
