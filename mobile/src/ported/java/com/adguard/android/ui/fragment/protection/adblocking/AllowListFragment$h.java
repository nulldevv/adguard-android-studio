package com.adguard.android.ui.fragment.protection.adblocking;
import e7.E;
import e.f;
import L4.e;

/** AllowListFragment.kt */
public final class AllowListFragment$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment e;
    public final android.widget.ImageView i;

    public AllowListFragment$h(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = allowListFragment;
        this.i = imageView;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) allowListFragment).getActivity();
        if (fragmentActivity != null) {
            int value = f.o3;
            android.widget.ImageView imageView = this.i;
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment2 = this.e;
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$a item2 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$a(fragmentActivity, imageView, allowListFragment2);
            item.c(value, (kotlin.jvm.functions.Function1) item2);
            int value2 = f.T2;
            android.widget.ImageView imageView2 = this.i;
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment3 = this.e;
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b item3 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b(fragmentActivity, imageView2, allowListFragment3);
            item.c(value2, (kotlin.jvm.functions.Function1) item3);
            int value3 = f.d2;
            android.widget.ImageView imageView3 = this.i;
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment4 = this.e;
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c item4 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c(imageView3, fragmentActivity, allowListFragment4);
            item.c(value3, (kotlin.jvm.functions.Function1) item4);
            return;
        }
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
