package com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistRemoveItemFragment.kt */
public final class TvDialogAllowlistRemoveItemFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;

    public TvDialogAllowlistRemoveItemFragment$b(com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = tvDialogAllowlistRemoveItemFragment;
        this.i = recyclerView;
    }

    public final void a(y4.b holder) {
        kotlin.jvm.internal.p.f((Object) holder, "holder");
        Object object = holder.a();
        b2.k$a item = (b2.k$a) object;
        if (item != null) {
            java.util.List list = item.a();
            boolean flag = list.isEmpty();
            if (!flag) {
                com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment = this.e;
                L3.o item2 = com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment.t(tvDialogAllowlistRemoveItemFragment);
                if (item2 == null) {
                    com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment2 = this.e;
                    androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
                    kotlin.jvm.internal.p.e((Object) recyclerView, "$recyclerView");
                    L3.o item3 = com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment.w(tvDialogAllowlistRemoveItemFragment2, recyclerView, holder);
                    com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment.v(tvDialogAllowlistRemoveItemFragment2, item3);
                    return;
                }
                item2.a();
                return;
            }
            com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment3 = this.e;
            com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment.s(tvDialogAllowlistRemoveItemFragment3);
            com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment4 = this.e;
            L3.o item4 = com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment.t(tvDialogAllowlistRemoveItemFragment4);
            if (item4 == null) {
                com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment5 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
                kotlin.jvm.internal.p.e((Object) recyclerView2, "$recyclerView");
                L3.o item5 = com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment.w(tvDialogAllowlistRemoveItemFragment5, recyclerView2, holder);
                com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment.v(tvDialogAllowlistRemoveItemFragment5, item5);
                return;
            }
            item4.a();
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
