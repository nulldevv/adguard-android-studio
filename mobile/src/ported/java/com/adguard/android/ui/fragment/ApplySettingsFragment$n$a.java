package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final t7.a i;
    public final kotlin.jvm.functions.Function1 j;
    public final kotlin.jvm.functions.Function1 k;

    public ApplySettingsFragment$n$a(java.util.List list, t7.a item, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12) {
        super(1);
        this.e = list;
        this.i = item;
        this.j = function1;
        this.k = function12;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        java.util.List list = this.e;
        item.f(list);
        t7.a item2 = this.i;
        Object object = item2.invoke();
        item.e(object);
        kotlin.jvm.functions.Function1 function1 = this.j;
        com.adguard.android.ui.fragment.ApplySettingsFragment$n$a$a item3 = new com.adguard.android.ui.fragment.ApplySettingsFragment$n$a$a(function1);
        item.c((kotlin.jvm.functions.Function2) item3);
        kotlin.jvm.functions.Function1 function12 = this.k;
        com.adguard.android.ui.fragment.ApplySettingsFragment$n$a$b item4 = new com.adguard.android.ui.fragment.ApplySettingsFragment$n$a$b(function12);
        item.d((kotlin.jvm.functions.Function2) item4);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
