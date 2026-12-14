package com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** TvDialogActivity.kt */
public final class TvDialogActivity$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity e;
    public final long i;

    public TvDialogActivity$c(com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity, long value) {
        super(1);
        this.e = tvDialogActivity;
        this.i = value;
    }

    public final void a(android.view.ViewGroup it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity = this.e;
        long value = this.i;
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$c$a item = new com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$c$a(tvDialogActivity, value);
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.K(tvDialogActivity, (android.view.View) it, false, 0L, 0L, (B6.a) null, (B6.a) item, 30, (Object) null);
    }

    public Object invoke(Object object) {
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) object;
        this.a(viewGroup);
        m6.E item = m6.E.a;
        return item;
    }
}
