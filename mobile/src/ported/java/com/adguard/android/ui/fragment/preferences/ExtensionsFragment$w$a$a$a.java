package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.Set e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;
    public final kotlin.jvm.internal.G j;
    public final androidx.recyclerview.widget.RecyclerView k;

    public ExtensionsFragment$w$a$a$a(java.util.Set set, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, kotlin.jvm.internal.G item, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = set;
        this.i = extensionsFragment;
        this.j = item;
        this.k = recyclerView;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        java.util.Set set = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        kotlin.jvm.internal.G item2 = this.j;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.k;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a item3 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a(set, extensionsFragment, item2, recyclerView);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
