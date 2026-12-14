package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$Y extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;

    public BrowserViewModel$Y(String text, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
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
        stringBuilder.append("Request \'undo close tab in list for session ");
        stringBuilder.append(text);
        stringBuilder.append("\' received");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.i;
        String text3 = this.e;
        s1.d item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.O(browserViewModel, text3);
        if (item2 != null) {
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.M(browserViewModel2);
            C3.a item3 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            String text4 = this.e;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Request \'undo close tab in list for session ");
            stringBuilder2.append(text4);
            stringBuilder2.append("\' processed");
            String text5 = stringBuilder2.toString();
            item3.debug(text5);
            return;
        }
    }
}
