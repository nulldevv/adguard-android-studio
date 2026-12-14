package com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** TvDialogActivity.kt */
public final class TvDialogActivity$c$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity e;
    public final long i;

    public TvDialogActivity$c$a(com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity, long value) {
        super(0);
        this.e = tvDialogActivity;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        h5.a item = h5.a.a;
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity = this.e;
        android.view.ViewGroup viewGroup = com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.J(tvDialogActivity);
        android.view.View[] array = new android.view.View[1];
        array[0] = viewGroup;
        h5.a.h(item, array, false, 0L, 6, (Object) null);
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity tvDialogActivity2 = this.e;
        m3.e item2 = com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.I(tvDialogActivity2);
        long value = this.i;
        H4.c item3 = new H4.c(value);
        Class type = H4.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item2.a((Object) kClass, (Object) item3);
    }
}
