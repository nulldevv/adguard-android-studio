package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$F extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public BrowserViewModel$F(Object object) {
        super(1, object, C3.a.class, "info", "info(Ljava/lang/String;)V", 0);
    }

    public final void b(String p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        C3.a item = (C3.a) object;
        item.info(p0);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.b(text);
        e7.E item = e7.E.a;
        return item;
    }
}
