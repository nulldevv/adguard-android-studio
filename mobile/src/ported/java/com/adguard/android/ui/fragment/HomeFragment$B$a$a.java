package com.adguard.android.ui.fragment;
import z.e;
import x3.c;
import s2.n;
import e7.E;
import e.f;
import J3.k;

/** HomeFragment.kt */
public final class HomeFragment$B$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final java.util.List i;
    public final java.util.Map j;

    public HomeFragment$B$a$a(com.adguard.android.ui.fragment.HomeFragment homeFragment, java.util.List list, java.util.Map map) {
        super(1);
        this.e = homeFragment;
        this.i = list;
        this.j = map;
    }

    public final void a(com.adguard.android.model.Card card) {
        kotlin.jvm.internal.p.g((Object) card, "card");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        n item = com.adguard.android.ui.fragment.HomeFragment.a0(homeFragment, card);
        if (item == null) {
            return;
        }
        com.adguard.android.ui.fragment.HomeFragment homeFragment2 = this.e;
        java.util.List list = this.i;
        java.util.Map map = this.j;
        int value = f.O;
        android.os.Bundle bundle = new android.os.Bundle();
        e item2 = homeFragment2.f0();
        android.os.Bundle bundle2 = c.i(bundle, (k) item2);
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) list);
        bundle2.putSerializable("arg_strategies", (java.io.Serializable) arrayList);
        bundle2.putSerializable("arg_current_strategy", (java.io.Serializable) item);
        java.util.HashMap hashMap = new java.util.HashMap(map);
        bundle2.putSerializable("arg_stories_args", (java.io.Serializable) hashMap);
        E item3 = E.a;
        com.adguard.android.ui.fragment.HomeFragment.L(homeFragment2, value, bundle2);
    }

    public Object invoke(Object object) {
        com.adguard.android.model.Card card = (com.adguard.android.model.Card) object;
        this.a(card);
        E item = E.a;
        return item;
    }
}
