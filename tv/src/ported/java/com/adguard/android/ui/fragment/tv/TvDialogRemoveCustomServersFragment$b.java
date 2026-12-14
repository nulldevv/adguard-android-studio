package com.adguard.android.ui.fragment.tv;

/** TvDialogRemoveCustomServersFragment.kt */
public final class TvDialogRemoveCustomServersFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;

    public TvDialogRemoveCustomServersFragment$b(com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = tvDialogRemoveCustomServersFragment;
        this.i = recyclerView;
    }

    public final void a(y4.b holder) {
        kotlin.jvm.internal.p.f((Object) holder, "holder");
        Object object = holder.a();
        b2.r$a item = (b2.r$a) object;
        if (item != null) {
            java.util.List list = item.a();
            boolean flag = list.isEmpty();
            if (!flag) {
                com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment = this.e;
                L3.o item2 = com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment.t(tvDialogRemoveCustomServersFragment);
                if (item2 == null) {
                    com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment2 = this.e;
                    androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
                    kotlin.jvm.internal.p.e((Object) recyclerView, "$recyclerView");
                    L3.o item3 = com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment.w(tvDialogRemoveCustomServersFragment2, recyclerView, holder);
                    com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment.v(tvDialogRemoveCustomServersFragment2, item3);
                    return;
                }
                item2.a();
                return;
            }
            com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment3 = this.e;
            com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment.s(tvDialogRemoveCustomServersFragment3);
            com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment4 = this.e;
            L3.o item4 = com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment.t(tvDialogRemoveCustomServersFragment4);
            if (item4 == null) {
                com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment5 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
                kotlin.jvm.internal.p.e((Object) recyclerView2, "$recyclerView");
                L3.o item5 = com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment.w(tvDialogRemoveCustomServersFragment5, recyclerView2, holder);
                com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment.v(tvDialogRemoveCustomServersFragment5, item5);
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
