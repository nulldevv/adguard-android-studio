package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$S extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;

    public BrowserViewModel$S(String text, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
        super(0);
        this.e = text;
        this.i = browserViewModel;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        String text = this.e;
        if (text != null) {
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.i;
            java.util.HashMap hashMap = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel);
            String text2 = this.e;
            Object object = hashMap.get((Object) text2);
            K2.d item = (K2.d) object;
            if (item != null) {
                item.p();
                return;
            }
            C3.a item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            String text3 = this.e;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot find assistant for session ");
            stringBuilder.append(text3);
            String text4 = stringBuilder.toString();
            item2.warn(text4);
            return;
        }
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
        K2.c item3 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.n(browserViewModel2);
        if (item3 != null) {
            ((K2.d) item3).p();
            return;
        }
        C3.a item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text5 = this.e;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Cannot find assistant for session ");
        stringBuilder2.append(text5);
        String text6 = stringBuilder2.toString();
        item4.warn(text6);
    }
}
