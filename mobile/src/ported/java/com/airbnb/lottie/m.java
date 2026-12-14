package com.airbnb.lottie;

/** R8$$SyntheticClass */
public final class m implements com.airbnb.lottie.F {
    public final String a;
    public final java.util.concurrent.atomic.AtomicBoolean b;

    public m(String text, java.util.concurrent.atomic.AtomicBoolean atomicBoolean) {
        this.a = text;
        this.b = atomicBoolean;
    }

    public final void onResult(Object object) {
        String text = this.a;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.b;
        com.airbnb.lottie.h item = (com.airbnb.lottie.h) object;
        com.airbnb.lottie.p.f(text, atomicBoolean, item);
    }
}
