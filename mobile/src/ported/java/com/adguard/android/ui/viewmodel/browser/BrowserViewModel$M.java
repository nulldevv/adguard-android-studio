package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$M extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;

    public BrowserViewModel$M(String text, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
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
        C3.a item = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'reconfiguration session ");
        stringBuilder.append(text);
        stringBuilder.append("\' received");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.i;
        java.util.HashMap hashMap = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel);
        String text3 = this.e;
        Object object = hashMap.get((Object) text3);
        K2.g item2 = (K2.g) object;
        if (item2 == null) {
            C3.a item3 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            String text4 = this.e;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Request \'reconfiguration session ");
            stringBuilder2.append(text4);
            stringBuilder2.append("\' processed");
            String text5 = stringBuilder2.toString();
            item3.debug(text5);
            return;
        }
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
        boolean flag = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.A(browserViewModel2);
        item2.L(flag);
        C3.a item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text6 = this.e;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Request \'reconfiguration session ");
        stringBuilder3.append(text6);
        stringBuilder3.append("\' processed");
        String text7 = stringBuilder3.toString();
        item4.debug(text7);
    }
}
