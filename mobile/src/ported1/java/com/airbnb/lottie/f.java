package com.airbnb.lottie;

/** R8$$SyntheticClass */
public final class f implements java.util.concurrent.Callable {
    public final com.airbnb.lottie.LottieAnimationView e;
    public final int i;

    public f(com.airbnb.lottie.LottieAnimationView lottieAnimationView, int value) {
        this.e = lottieAnimationView;
        this.i = value;
    }

    public final Object call() {
        com.airbnb.lottie.LottieAnimationView lottieAnimationView = this.e;
        int value = this.i;
        com.airbnb.lottie.J item = com.airbnb.lottie.LottieAnimationView.c(lottieAnimationView, value);
        return item;
    }
}
