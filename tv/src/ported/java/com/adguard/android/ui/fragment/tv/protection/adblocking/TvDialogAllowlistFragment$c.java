package com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistFragment.kt */
public final class TvDialogAllowlistFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment e;

    public TvDialogAllowlistFragment$c(com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment tvDialogAllowlistFragment) {
        super(1);
        this.e = tvDialogAllowlistFragment;
    }

    public final void a(y4.b holder) {
        kotlin.jvm.internal.p.f((Object) holder, "holder");
        Object object = holder.a();
        b2.l$b item = (b2.l$b) object;
        if (item != null) {
            com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment tvDialogAllowlistFragment = this.e;
            com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment.x(tvDialogAllowlistFragment, item);
            com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment tvDialogAllowlistFragment2 = this.e;
            L3.o item2 = com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment.s(tvDialogAllowlistFragment2);
            if (item2 == null) {
                com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment tvDialogAllowlistFragment3 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment.t(tvDialogAllowlistFragment3);
                if (recyclerView == null) {
                    return;
                }
                com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment tvDialogAllowlistFragment4 = this.e;
                L3.o item3 = com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment.w(tvDialogAllowlistFragment4, recyclerView, holder);
                com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment.v(tvDialogAllowlistFragment4, item3);
                return;
            }
            item2.a();
            return;
        }
    }

    public Object invoke(Object object) {
        y4.b item = (y4.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
