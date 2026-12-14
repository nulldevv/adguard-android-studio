package com.skydoves.balloon;

/** Balloon.kt */
public final class Balloon$k implements android.view.View.OnTouchListener {
    public final com.skydoves.balloon.Balloon e;

    public Balloon$k(com.skydoves.balloon.Balloon balloon, z6.n item) {
        this.e = balloon;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent event) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) event, "event");
        int value = event.getAction();
        if (value != 4) {
            return false;
        }
        com.skydoves.balloon.Balloon balloon = this.e;
        com.skydoves.balloon.Balloon$b item = com.skydoves.balloon.Balloon.l(balloon);
        boolean flag = item.k0;
        if (!flag) {
            return true;
        }
        com.skydoves.balloon.Balloon balloon2 = this.e;
        balloon2.D();
        return true;
    }
}
