package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$a$a$a$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final androidx.recyclerview.widget.RecyclerView i;

    public ExtensionsFragment$w$a$a$a$a$b(kotlin.jvm.internal.G item, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = item;
        this.i = recyclerView;
    }

    public final void a(com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        kotlin.jvm.internal.G item = this.e;
        item.e = it;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item = (com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
