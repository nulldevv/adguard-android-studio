package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$U extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;
    public final String j;

    public BrowserViewModel$U(String text, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, String text2) {
        super(0);
        this.e = text;
        this.i = browserViewModel;
        this.j = text2;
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
                String text3 = this.j;
                item.q(text3);
                return;
            }
            C3.a item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            String text4 = this.e;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot find assistant for session ");
            stringBuilder.append(text4);
            String text5 = stringBuilder.toString();
            item2.warn(text5);
            return;
        }
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
        K2.c item3 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.n(browserViewModel2);
        if (item3 != null) {
            String text6 = this.j;
            ((K2.d) item3).q(text6);
            return;
        }
        C3.a item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text7 = this.e;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Cannot find assistant for session ");
        stringBuilder2.append(text7);
        String text8 = stringBuilder2.toString();
        item4.warn(text8);
    }
}
