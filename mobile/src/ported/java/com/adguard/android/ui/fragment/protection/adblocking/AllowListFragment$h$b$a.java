package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$h$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final androidx.fragment.app.FragmentActivity e;
    public final android.widget.ImageView i;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment j;

    public AllowListFragment$h$b$a(androidx.fragment.app.FragmentActivity fragmentActivity, android.widget.ImageView imageView, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment) {
        super(0);
        this.e = fragmentActivity;
        this.i = imageView;
        this.j = allowListFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        android.widget.ImageView imageView = this.i;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.j;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a item = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a(allowListFragment);
        C4.c.b((android.app.Activity) fragmentActivity, "AllowList Disable all exclusions dialog", (y4.f) null, (android.view.View) imageView, (kotlin.jvm.functions.Function1) item, 4, (Object) null);
    }
}
