package com.airbnb.lottie;

/** R8$$SyntheticClass */
public final class k implements java.util.concurrent.Callable {
    public final android.content.Context e;
    public final String i;
    public final String j;

    public k(android.content.Context context, String text, String text2) {
        this.e = context;
        this.i = text;
        this.j = text2;
    }

    public final Object call() {
        android.content.Context context = this.e;
        String text = this.i;
        String text2 = this.j;
        com.airbnb.lottie.J item = com.airbnb.lottie.p.e(context, text, text2);
        return item;
    }
}
