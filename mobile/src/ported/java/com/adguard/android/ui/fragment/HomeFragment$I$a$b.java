package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$I$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final androidx.fragment.app.FragmentActivity i;

    public HomeFragment$I$a$b(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = homeFragment;
        this.i = fragmentActivity;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        item.u(true);
        com.adguard.android.ui.fragment.HomeFragment$I$a$b$a item2 = com.adguard.android.ui.fragment.HomeFragment$I$a$b$a.e;
        item.q((kotlin.jvm.functions.Function1) item2);
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        com.adguard.android.ui.fragment.HomeFragment$I$a$b$b item3 = new com.adguard.android.ui.fragment.HomeFragment$I$a$b$b(homeFragment, fragmentActivity);
        item.o((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
