package com.adguard.android.ui.fragment.protection.adblocking;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** AllowListFragment.kt */
public final class AllowListFragment$h$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final androidx.fragment.app.FragmentActivity i;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment j;

    public AllowListFragment$h$c(android.widget.ImageView imageView, androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment) {
        super(1);
        this.e = imageView;
        this.i = fragmentActivity;
        this.j = allowListFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.widget.ImageView imageView = this.e;
        android.content.Context context = ((android.view.View) imageView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        android.widget.ImageView imageView2 = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.j;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c$a item2 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c$a(fragmentActivity, imageView2, allowListFragment);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
