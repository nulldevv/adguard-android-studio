package com.adguard.mobile.multikit.common.ui.extension;

/** NavControllerExtensions.kt */
public final class k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.mobile.multikit.common.ui.extension.k$a e;

    static {
        com.adguard.mobile.multikit.common.ui.extension.k$a item = new com.adguard.mobile.multikit.common.ui.extension.k$a();
        e = item;
    }

    public k$a() {
        super(1);
    }

    public final Integer a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = it.getId();
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        Integer integer = this.a(view);
        return integer;
    }
}
