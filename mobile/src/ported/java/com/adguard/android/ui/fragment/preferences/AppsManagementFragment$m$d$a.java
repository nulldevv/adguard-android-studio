package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment i;

    public AppsManagementFragment$m$d$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(1);
        this.e = item;
        this.i = appsManagementFragment;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, android.view.View view, y4.p item2) {
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a.c(item, appsManagementFragment, view, item2);
    }

    public static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, android.view.View view, y4.p item2) {
        kotlin.jvm.internal.p.g((Object) item, "$bundle");
        kotlin.jvm.internal.p.g((Object) appsManagementFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        boolean flag = view instanceof androidx.recyclerview.widget.RecyclerView;
        if (!flag) {
            if (0 != 0) {
                com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a item3 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a(item, appsManagementFragment);
                N4.K.d((androidx.recyclerview.widget.RecyclerView) null, (N4.T) null, (kotlin.jvm.functions.Function1) item3, 2, (Object) null);
                return;
            }
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        if (recyclerView != null) {
            com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a item4 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a(item, appsManagementFragment);
            N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item4, 2, (Object) null);
            return;
        }
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(true);
        kotlin.jvm.internal.G item2 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.i;
        W1.M item3 = new W1.M(item2, appsManagementFragment);
        item.a((E4.f) item3);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
