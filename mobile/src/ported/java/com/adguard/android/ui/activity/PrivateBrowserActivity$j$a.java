package com.adguard.android.ui.activity;

/** PrivateBrowserActivity.kt */
public final class PrivateBrowserActivity$j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.activity.PrivateBrowserActivity e;
    public final z.e i;

    public PrivateBrowserActivity$j$a(com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity, z.e item) {
        super(1);
        this.e = privateBrowserActivity;
        this.i = item;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity = this.e;
        z.e item2 = this.i;
        com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a item3 = new com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a(privateBrowserActivity, item2);
        item.m((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
