package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment e;
    public final android.widget.ImageView i;

    public RegionalListsFragment$h$a(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = regionalListsFragment;
        this.i = imageView;
    }

    public final void a(L4.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment = this.e;
        android.widget.ImageView imageView = this.i;
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$h$a$a item2 = new com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$h$a$a(regionalListsFragment, imageView);
        item.f((t7.a) item2);
    }

    public Object invoke(Object object) {
        L4.c item = (L4.c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
