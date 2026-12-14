package com.skydoves.balloon;

/** Balloon.kt */
public final class Balloon$n implements Runnable {
    public final com.skydoves.balloon.Balloon e;

    public Balloon$n(com.skydoves.balloon.Balloon balloon) {
        this.e = balloon;
    }

    public final void run() {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        com.skydoves.balloon.Balloon$n$a item = new com.skydoves.balloon.Balloon$n$a(this);
        com.skydoves.balloon.Balloon balloon = this.e;
        com.skydoves.balloon.Balloon$b item2 = com.skydoves.balloon.Balloon.l(balloon);
        long value = item2.y0;
        handler.postDelayed((Runnable) item, value);
    }
}
