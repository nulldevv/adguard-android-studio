package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$m$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment e;
    public final I2.i$c i;
    public final kotlin.jvm.internal.G j;

    public AppDetailsFragment$m$a(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, I2.i$c item, kotlin.jvm.internal.G item2) {
        super(1);
        this.e = appDetailsFragment;
        this.i = item;
        this.j = item2;
    }

    public final void a(C4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$invoke");
        i5.d item2 = item.d();
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.e;
        I2.i$c item3 = this.i;
        kotlin.jvm.internal.G item4 = this.j;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$a$a item5 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$a$a(appDetailsFragment, item3, item4);
        item2.j((kotlin.jvm.functions.Function1) item5);
        item.g(4);
    }

    public Object invoke(Object object) {
        C4.e item = (C4.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
