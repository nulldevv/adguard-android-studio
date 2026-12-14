package com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** AbstractDialogActivity.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a e;
    public final z3.c i;
    public final c4.b j;

    public a$c(com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a item, z3.c item2, c4.b item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final void a(z3.m requestResult) {
        kotlin.jvm.internal.p.f((Object) requestResult, "requestResult");
        com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a item = this.e;
        I3.a item2 = item.O();
        item2.f();
    }

    public Object invoke(Object object) {
        z3.m item = (z3.m) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
