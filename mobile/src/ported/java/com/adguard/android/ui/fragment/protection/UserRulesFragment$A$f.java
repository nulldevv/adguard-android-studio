package com.adguard.android.ui.fragment.protection;
import t7.a;
import e7.E;
import e.b;
import X2.c$d;
import L4.c;

/** UserRulesFragment.kt */
public final class UserRulesFragment$A$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final c$d i;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment j;

    public UserRulesFragment$A$f(android.widget.ImageView imageView, c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment) {
        super(1);
        this.e = imageView;
        this.i = item;
        this.j = userRulesFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.widget.ImageView imageView = this.e;
        android.content.Context context = ((android.view.View) imageView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        c$d item2 = this.i;
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.j;
        android.widget.ImageView imageView2 = this.e;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$A$f$a item3 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$A$f$a(item2, userRulesFragment, imageView2);
        item.f((a) item3);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
