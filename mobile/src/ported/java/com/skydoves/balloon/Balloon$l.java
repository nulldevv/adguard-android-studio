package com.skydoves.balloon;

/** Balloon.kt */
public final class Balloon$l implements android.view.View.OnClickListener {
    public final com.skydoves.balloon.Balloon e;

    public Balloon$l(com.skydoves.balloon.Balloon balloon, z6.o item) {
        this.e = balloon;
    }

    public final void onClick(android.view.View view) {
        com.skydoves.balloon.Balloon balloon = this.e;
        com.skydoves.balloon.Balloon$b item = com.skydoves.balloon.Balloon.l(balloon);
        boolean flag = item.n0;
        if (!flag) {
            return;
        }
        com.skydoves.balloon.Balloon balloon2 = this.e;
        balloon2.D();
    }
}
