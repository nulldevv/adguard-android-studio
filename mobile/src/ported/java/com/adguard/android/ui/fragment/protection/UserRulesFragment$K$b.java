package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$K$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final android.view.View i;
    public final int j;

    public UserRulesFragment$K$b(androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view, int value) {
        super(1);
        this.e = fragmentActivity;
        this.i = view;
        this.j = value;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        android.view.View view = this.i;
        int value = this.j;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a item2 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a(fragmentActivity, view, value);
        item.q((kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
