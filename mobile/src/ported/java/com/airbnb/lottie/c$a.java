package com.airbnb.lottie;

/** L.java */
public class c$a implements V5.e {
    public final android.content.Context a;

    public c$a(android.content.Context context) {
        this.a = context;
    }

    public java.io.File b() {
        android.content.Context context = this.a;
        java.io.File file = context.getCacheDir();
        return new java.io.File(file, "lottie_network_cache");
    }
}
