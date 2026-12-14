package com.airbnb.lottie;

/** R8$$SyntheticClass */
public final class o implements java.util.concurrent.Callable {
    public final java.lang.ref.WeakReference e;
    public final android.content.Context i;
    public final int j;
    public final String k;

    public o(java.lang.ref.WeakReference weakReference, android.content.Context context, int value, String text) {
        this.e = weakReference;
        this.i = context;
        this.j = value;
        this.k = text;
    }

    public final Object call() {
        java.lang.ref.WeakReference weakReference = this.e;
        android.content.Context context = this.i;
        int value = this.j;
        String text = this.k;
        com.airbnb.lottie.J item = com.airbnb.lottie.p.a(weakReference, context, value, text);
        return item;
    }
}
