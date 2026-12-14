package com.skydoves.balloon;

/** Balloon.kt */
public final class Balloon$n$a implements Runnable {
    public final com.skydoves.balloon.Balloon$n e;

    public Balloon$n$a(com.skydoves.balloon.Balloon$n item) {
        this.e = item;
    }

    public final void run() {
        com.skydoves.balloon.Balloon$n item = this.e;
        com.skydoves.balloon.Balloon balloon = item.e;
        android.view.animation.Animation animation = com.skydoves.balloon.Balloon.h(balloon);
        if (animation == null) {
            return;
        }
        com.skydoves.balloon.Balloon$n item2 = this.e;
        com.skydoves.balloon.Balloon balloon2 = item2.e;
        A6.a item3 = com.skydoves.balloon.Balloon.j(balloon2);
        android.widget.FrameLayout frameLayout = item3.b;
        ((android.view.View) frameLayout).startAnimation(animation);
    }
}
