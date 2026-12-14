package com.adguard.android.ui.fragment.protection.adblocking;
import e7.E;
import e.f;
import L4.e;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment e;
    public final android.widget.ImageView i;

    public RegionalListsFragment$h(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = regionalListsFragment;
        this.i = imageView;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.T2;
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment = this.e;
        android.widget.ImageView imageView = this.i;
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$h$a item2 = new com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$h$a(regionalListsFragment, imageView);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
