package com.airbnb.lottie;

/** R8$$SyntheticClass */
public final class n implements com.airbnb.lottie.F {
    public final String a;
    public final java.util.concurrent.atomic.AtomicBoolean b;

    public n(String text, java.util.concurrent.atomic.AtomicBoolean atomicBoolean) {
        this.a = text;
        this.b = atomicBoolean;
    }

    public final void onResult(Object object) {
        String text = this.a;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.b;
        Throwable throwable = (Throwable) object;
        com.airbnb.lottie.p.c(text, atomicBoolean, throwable);
    }
}
