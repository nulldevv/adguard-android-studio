package com.adguard.android.ui.fragment.tv;

/** TvUpdatesFragment.kt */
public final class TvUpdatesFragment$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvUpdatesFragment e;
    public final androidx.constraintlayout.widget.ConstraintLayout i;
    public final androidx.constraintlayout.widget.ConstraintLayout j;
    public final androidx.constraintlayout.widget.ConstraintLayout k;
    public final android.widget.Button l;

    public TvUpdatesFragment$o(com.adguard.android.ui.fragment.tv.TvUpdatesFragment tvUpdatesFragment, androidx.constraintlayout.widget.ConstraintLayout constraintLayout, androidx.constraintlayout.widget.ConstraintLayout constraintLayout2, androidx.constraintlayout.widget.ConstraintLayout constraintLayout3, android.widget.Button button) {
        super(1);
        this.e = tvUpdatesFragment;
        this.i = constraintLayout;
        this.j = constraintLayout2;
        this.k = constraintLayout3;
        this.l = button;
    }

    public static void a(com.adguard.android.ui.fragment.tv.TvUpdatesFragment tvUpdatesFragment, android.view.View view) {
        com.adguard.android.ui.fragment.tv.TvUpdatesFragment$o.b(tvUpdatesFragment, view);
    }

    public static final void b(com.adguard.android.ui.fragment.tv.TvUpdatesFragment tvUpdatesFragment, android.view.View view) {
        kotlin.jvm.internal.p.f((Object) tvUpdatesFragment, "this$0");
        com.adguard.android.ui.fragment.tv.TvUpdatesFragment.t(tvUpdatesFragment);
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped(Object it) {
        kotlin.jvm.internal.p.f(it, "it");
        com.adguard.android.ui.fragment.tv.TvUpdatesFragment tvUpdatesFragment = this.e;
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout = this.i;
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout2 = this.j;
        android.view.View[] array = new android.view.View[2];
        array[0] = constraintLayout;
        array[1] = constraintLayout2;
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout3 = this.k;
        kotlin.jvm.internal.p.e((Object) constraintLayout3, "$finishContainer");
        android.widget.Button button = this.l;
        com.adguard.android.ui.fragment.tv.TvUpdatesFragment$o$a item = new com.adguard.android.ui.fragment.tv.TvUpdatesFragment$o$a(button);
        com.adguard.android.ui.fragment.tv.TvUpdatesFragment.r(tvUpdatesFragment, array, (android.view.View) constraintLayout3, (B6.a) item);
        android.widget.Button button2 = this.l;
        com.adguard.android.ui.fragment.tv.TvUpdatesFragment tvUpdatesFragment2 = this.e;
        G1.e0 item2 = new G1.e0(tvUpdatesFragment2);
        ((android.view.View) button2).setOnClickListener((android.view.View.OnClickListener) item2);
    }
}
