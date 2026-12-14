package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$L$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment i;
    public final kotlin.jvm.internal.G j;
    public final kotlin.jvm.functions.Function1 k;

    public UserRulesFragment$L$c$a(int value, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, kotlin.jvm.internal.G item, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = value;
        this.i = userRulesFragment;
        this.j = item;
        this.k = function1;
    }

    public static void a(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, kotlin.jvm.internal.G item, kotlin.jvm.functions.Function1 function1, y4.b item2, D4.j item3) {
        com.adguard.android.ui.fragment.protection.UserRulesFragment$L$c$a.c(userRulesFragment, item, function1, item2, item3);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, kotlin.jvm.internal.G item, kotlin.jvm.functions.Function1 function1, y4.b dialog, D4.j item2) {
        kotlin.jvm.internal.p.g((Object) userRulesFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) function1, "$lambda");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        com.adguard.android.ui.fragment.protection.UserRulesFragment.D(userRulesFragment, constructLEIT, dialog, function1);
    }

    public final void b(D4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        i5.d item2 = item.d();
        int value = this.e;
        item2.h(value);
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.i;
        kotlin.jvm.internal.G item3 = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        d2.O item4 = new d2.O(userRulesFragment, item3, function1);
        item.e((y4.d$b) item4);
    }

    public Object invoke(Object object) {
        D4.e item = (D4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
