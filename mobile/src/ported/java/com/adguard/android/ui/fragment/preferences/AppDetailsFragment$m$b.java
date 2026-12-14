package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$m$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final android.view.View i;
    public final kotlin.jvm.internal.G j;

    public AppDetailsFragment$m$b(androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view, kotlin.jvm.internal.G item) {
        super(1);
        this.e = fragmentActivity;
        this.i = view;
        this.j = item;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        android.view.View view = this.i;
        kotlin.jvm.internal.G item2 = this.j;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$b$a item3 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$b$a(fragmentActivity, view, item2);
        item.o((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
