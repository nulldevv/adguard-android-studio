package com.airbnb.lottie;

/** LottieDrawable.java */
public class D$a implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.airbnb.lottie.D a;

    public D$a(com.airbnb.lottie.D item) {
        this.a = item;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.airbnb.lottie.D item = this.a;
        Q4.c item2 = com.airbnb.lottie.D.n(item);
        if (item2 == null) {
            return;
        }
        com.airbnb.lottie.D item3 = this.a;
        Q4.c item4 = com.airbnb.lottie.D.n(item3);
        com.airbnb.lottie.D item5 = this.a;
        U4.e item6 = com.airbnb.lottie.D.o(item5);
        float value = item6.h();
        item4.L(value);
    }
}
