package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$h$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final android.widget.ImageView i;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment j;

    public AllowListFragment$h$b(androidx.fragment.app.FragmentActivity fragmentActivity, android.widget.ImageView imageView, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment) {
        super(1);
        this.e = fragmentActivity;
        this.i = imageView;
        this.j = allowListFragment;
    }

    public final void a(L4.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        android.widget.ImageView imageView = this.i;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.j;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a item2 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a(fragmentActivity, imageView, allowListFragment);
        item.f((t7.a) item2);
    }

    public Object invoke(Object object) {
        L4.c item = (L4.c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
