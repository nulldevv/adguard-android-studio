package com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** AbstractDialogActivity.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a e;
    public final y4.d i;
    public final g5.b$a j;

    public a$c(com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a item, y4.d item2, g5.b$a item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final void a(y4.o requestResult) {
        kotlin.jvm.internal.p.g((Object) requestResult, "requestResult");
        com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a item = this.e;
        I4.a item2 = item.W();
        y4.d$e item3 = item2.f();
        if (item3 == null) {
            return;
        }
        y4.d item4 = this.i;
        g5.b$a item5 = this.j;
        item3.a(item4, item5, requestResult);
    }

    public Object invoke(Object object) {
        y4.o item = (y4.o) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
