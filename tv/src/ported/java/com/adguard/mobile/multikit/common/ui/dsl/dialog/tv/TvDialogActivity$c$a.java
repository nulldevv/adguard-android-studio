package com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** TvDialogActivity.kt */
public final class TvDialogActivity$c$a extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity e;
    public final long i;

    public TvDialogActivity$c$a(com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity, long value) {
        super(0);
        this.e = tvDialogActivity;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        d4.a item = d4.a.a;
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity = this.e;
        android.view.ViewGroup viewGroup = com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.B(tvDialogActivity);
        android.view.View[] array = new android.view.View[1];
        array[0] = viewGroup;
        d4.a.h(item, array, false, 0L, 6, (Object) null);
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity2 = this.e;
        p2.e item2 = com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.A(tvDialogActivity2);
        long value = this.i;
        H3.c item3 = new H3.c(value);
        Class type = H3.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        item2.b((Object) kClass, (Object) item3);
    }
}
