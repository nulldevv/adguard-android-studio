package com.airbnb.lottie;

/** R8$$SyntheticClass */
public final class d implements java.util.concurrent.Callable {
    public final com.airbnb.lottie.LottieAnimationView e;
    public final String i;

    public d(com.airbnb.lottie.LottieAnimationView lottieAnimationView, String text) {
        this.e = lottieAnimationView;
        this.i = text;
    }

    public final Object call() {
        com.airbnb.lottie.LottieAnimationView lottieAnimationView = this.e;
        String text = this.i;
        com.airbnb.lottie.J item = com.airbnb.lottie.LottieAnimationView.a(lottieAnimationView, text);
        return item;
    }
}
