package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$n extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final boolean i;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel j;

    public BrowserViewModel$n(String text, boolean flag, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
        super(0);
        this.e = text;
        this.i = flag;
        this.j = browserViewModel;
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
        stringBuilder.append("Request \'close tab for session ");
        stringBuilder.append(text);
        stringBuilder.append("\' received");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        boolean flag = this.i;
        if (!flag) {
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.j;
            String text3 = this.e;
            boolean flag2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.C(browserViewModel, text3);
            if (flag2) {
                boolean flag3 = this.i;
                if (!flag3) {
                    C3.a item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                    String text4 = this.e;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Request \'close tab for session ");
                    stringBuilder2.append(text4);
                    stringBuilder2.append("\' processed");
                    String text5 = stringBuilder2.toString();
                    item2.debug(text5);
                    return;
                }
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.j;
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel.K(browserViewModel2);
                C3.a item3 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                String text6 = this.e;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Request \'close tab for session ");
                stringBuilder3.append(text6);
                stringBuilder3.append("\' processed");
                String text7 = stringBuilder3.toString();
                item3.debug(text7);
                return;
            }
            return;
        }
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.j;
        String text8 = this.e;
        boolean flag4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.B(browserViewModel3, text8);
        if (flag4) {
            boolean flag5 = this.i;
            if (!flag5) {
                C3.a item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                String text9 = this.e;
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("Request \'close tab for session ");
                stringBuilder4.append(text9);
                stringBuilder4.append("\' processed");
                String text10 = stringBuilder4.toString();
                item4.debug(text10);
                return;
            }
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel4 = this.j;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.K(browserViewModel4);
            C3.a item5 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            String text11 = this.e;
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("Request \'close tab for session ");
            stringBuilder5.append(text11);
            stringBuilder5.append("\' processed");
            String text12 = stringBuilder5.toString();
            item5.debug(text12);
            return;
        }
    }
}
