package com.skydoves.balloon;

/** Balloon.kt */
public final class Balloon$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.skydoves.balloon.Balloon e;

    public Balloon$d(com.skydoves.balloon.Balloon balloon) {
        super(0);
        this.e = balloon;
    }

    public final z6.h a() {
        z6.h$a item = z6.h.c;
        com.skydoves.balloon.Balloon balloon = this.e;
        android.content.Context context = com.skydoves.balloon.Balloon.m(balloon);
        return item.a(context);
    }

    public Object invoke() {
        z6.h item = this.a();
        return item;
    }
}
