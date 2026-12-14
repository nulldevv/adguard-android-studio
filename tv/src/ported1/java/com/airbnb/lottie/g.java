package com.airbnb.lottie;

/** R8$$SyntheticClass */
public final class g implements com.airbnb.lottie.F {
    public final com.airbnb.lottie.LottieAnimationView a;

    public g(com.airbnb.lottie.LottieAnimationView lottieAnimationView) {
        this.a = lottieAnimationView;
    }

    public final void onResult(Object object) {
        com.airbnb.lottie.LottieAnimationView lottieAnimationView = this.a;
        com.airbnb.lottie.h item = (com.airbnb.lottie.h) object;
        lottieAnimationView.setComposition(item);
    }
}
