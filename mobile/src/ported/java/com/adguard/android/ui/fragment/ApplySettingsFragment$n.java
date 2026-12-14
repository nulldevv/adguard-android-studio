package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final java.util.List i;
    public final t7.a j;
    public final kotlin.jvm.functions.Function1 k;
    public final kotlin.jvm.functions.Function1 l;

    public ApplySettingsFragment$n(int value, java.util.List list, t7.a item, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12) {
        super(1);
        this.e = value;
        this.i = list;
        this.j = item;
        this.k = function1;
        this.l = function12;
    }

    public final void a(C4.k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        i5.d item2 = ((C4.a) item).v();
        int value = this.e;
        item2.h(value);
        java.util.List list = this.i;
        t7.a item3 = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        kotlin.jvm.functions.Function1 function12 = this.l;
        com.adguard.android.ui.fragment.ApplySettingsFragment$n$a item4 = new com.adguard.android.ui.fragment.ApplySettingsFragment$n$a(list, item3, function1, function12);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        C4.k item = (C4.k) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
