package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment e;
    public final kotlin.jvm.internal.G i;

    public ExtensionsFragment$w$a$a(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, kotlin.jvm.internal.G item) {
        super(1);
        this.e = extensionsFragment;
        this.i = item;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, kotlin.jvm.internal.G item, android.view.View view, y4.p item2) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a.c(extensionsFragment, item, view, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, kotlin.jvm.internal.G item, android.view.View view, y4.p item2) {
        kotlin.jvm.internal.p.g((Object) extensionsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$selectedType");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        boolean flag = view instanceof androidx.recyclerview.widget.RecyclerView;
        if (!flag) {
            if (0 != 0) {
                m7.a item3 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d.getEntries();
                java.util.Set set = f7.q.d1((Iterable) item3);
                com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a item4 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a(set, extensionsFragment, item, (androidx.recyclerview.widget.RecyclerView) null);
                N4.K.d((androidx.recyclerview.widget.RecyclerView) null, (N4.T) null, (kotlin.jvm.functions.Function1) item4, 2, (Object) null);
                return;
            }
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        if (recyclerView != null) {
            m7.a item5 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d.getEntries();
            java.util.Set set2 = f7.q.d1((Iterable) item5);
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a item6 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a(set2, extensionsFragment, item, recyclerView);
            N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item6, 2, (Object) null);
            return;
        }
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(false);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.e;
        kotlin.jvm.internal.G item2 = this.i;
        W1.E0 item3 = new W1.E0(extensionsFragment, item2);
        item.a((E4.f) item3);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
