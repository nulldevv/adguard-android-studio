package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$L$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment i;
    public final kotlin.jvm.internal.G j;
    public final kotlin.jvm.functions.Function1 k;

    public UserRulesFragment$L$c(int value, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, kotlin.jvm.internal.G item, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = value;
        this.i = userRulesFragment;
        this.j = item;
        this.k = function1;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        int value = this.e;
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.i;
        kotlin.jvm.internal.G item2 = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$L$c$a item3 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$L$c$a(value, userRulesFragment, item2, function1);
        item.q((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
