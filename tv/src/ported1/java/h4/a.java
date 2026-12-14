package h4;

/** R8$$SyntheticClass */
public final class a implements com.airbnb.lottie.F {
    public final com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView a;
    public final int b;

    public a(com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView, int value) {
        this.a = lottieAnimationView;
        this.b = value;
    }

    public final void onResult(Object object) {
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView = this.a;
        int value = this.b;
        com.airbnb.lottie.h item = (com.airbnb.lottie.h) object;
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.A(lottieAnimationView, value, item);
    }
}
