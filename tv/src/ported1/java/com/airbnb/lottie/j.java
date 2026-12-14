package com.airbnb.lottie;

/** R8$$SyntheticClass */
public final class j implements java.util.concurrent.Callable {
    public final java.io.InputStream e;
    public final String i;

    public j(java.io.InputStream inputStream, String text) {
        this.e = inputStream;
        this.i = text;
    }

    public final Object call() {
        java.io.InputStream inputStream = this.e;
        String text = this.i;
        com.airbnb.lottie.J item = com.airbnb.lottie.p.d(inputStream, text);
        return item;
    }
}
