package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$G$a extends kotlin.jvm.internal.r implements t7.a {
    public final K2.b e;

    public BrowserViewModel$G$a(K2.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        K2.b item = this.e;
        n0.d item2 = item.e();
        String text = String.valueOf((Object) item2);
        String[] array = new String[] {"Protection functionality state", text};
        return f7.q.p((Object[]) array);
    }
}
