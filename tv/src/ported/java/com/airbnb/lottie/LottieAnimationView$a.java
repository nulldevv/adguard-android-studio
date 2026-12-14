package com.airbnb.lottie;

/** LottieAnimationView.java */
public class LottieAnimationView$a implements com.airbnb.lottie.F {
    public final com.airbnb.lottie.LottieAnimationView a;

    public LottieAnimationView$a(com.airbnb.lottie.LottieAnimationView lottieAnimationView) {
        this.a = lottieAnimationView;
    }

    public void a(Throwable throwable) {
        com.airbnb.lottie.LottieAnimationView lottieAnimationView = this.a;
        int value = com.airbnb.lottie.LottieAnimationView.d(lottieAnimationView);
        if (value == 0) {
            com.airbnb.lottie.LottieAnimationView lottieAnimationView2 = this.a;
            com.airbnb.lottie.F item = com.airbnb.lottie.LottieAnimationView.e(lottieAnimationView2);
            if (item != null) {
                com.airbnb.lottie.LottieAnimationView lottieAnimationView3 = this.a;
                com.airbnb.lottie.F item2 = com.airbnb.lottie.LottieAnimationView.e(lottieAnimationView3);
                item2.onResult((Object) throwable);
                return;
            }
            com.airbnb.lottie.F item3 = com.airbnb.lottie.LottieAnimationView.f();
            item3.onResult((Object) throwable);
            return;
        }
        com.airbnb.lottie.LottieAnimationView lottieAnimationView4 = this.a;
        int value2 = com.airbnb.lottie.LottieAnimationView.d(lottieAnimationView4);
        lottieAnimationView4.setImageResource(value2);
        com.airbnb.lottie.LottieAnimationView lottieAnimationView5 = this.a;
        com.airbnb.lottie.F item4 = com.airbnb.lottie.LottieAnimationView.e(lottieAnimationView5);
        if (item4 != null) {
            com.airbnb.lottie.LottieAnimationView lottieAnimationView6 = this.a;
            com.airbnb.lottie.F item5 = com.airbnb.lottie.LottieAnimationView.e(lottieAnimationView6);
            item5.onResult((Object) throwable);
            return;
        }
        com.airbnb.lottie.F item6 = com.airbnb.lottie.LottieAnimationView.f();
        item6.onResult((Object) throwable);
    }

    public void onResult(Object object) {
        Throwable throwable = (Throwable) object;
        this.a(throwable);
    }
}
