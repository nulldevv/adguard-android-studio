package com.adguard.android.ui.activity.tv;
import m6.E;
import e.g;
import G3.d;

/** TvMainActivity.kt */
public final class TvMainActivity$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.activity.tv.TvMainActivity e;

    public TvMainActivity$f(com.adguard.android.ui.activity.tv.TvMainActivity tvMainActivity) {
        super(1);
        this.e = tvMainActivity;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        com.adguard.android.ui.activity.tv.TvMainActivity tvMainActivity = this.e;
        androidx.lifecycle.Lifecycle lifecycle = ((androidx.activity.ComponentActivity) tvMainActivity).getLifecycle();
        kotlin.jvm.internal.p.e((Object) lifecycle, "<get-lifecycle>(...)");
        int value = g.x;
        d.d("TV Updates", (android.app.Activity) tvMainActivity, lifecycle, value, 0, (android.os.Bundle) null, it, 48, (Object) null);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        E item = E.a;
        return item;
    }
}
