package com.skydoves.balloon;

/** Balloon.kt */
public final class Balloon$g extends kotlin.jvm.internal.r implements t7.a {
    public static final com.skydoves.balloon.Balloon$g e;

    static {
        com.skydoves.balloon.Balloon$g item = new com.skydoves.balloon.Balloon$g();
        e = item;
    }

    public Balloon$g() {
        super(0);
    }

    public final android.os.Handler a() {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        return new android.os.Handler(looper);
    }

    public Object invoke() {
        android.os.Handler handler = this.a();
        return handler;
    }
}
