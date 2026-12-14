package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.viewmodel.browser.BrowserViewModel$r e;

    static {
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel$r item = new com.adguard.android.ui.viewmodel.browser.BrowserViewModel$r();
        e = item;
    }

    public BrowserViewModel$r() {
        super(2);
    }

    public final Boolean a(p1.d key, String text) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) text, "<anonymous parameter 1>");
        int value = key.b();
        if (value != -1) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        p1.d item = (p1.d) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
