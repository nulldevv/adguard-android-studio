package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$X extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;

    public BrowserViewModel$X(String text, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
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
        stringBuilder.append("Request \'undo close tab for session ");
        stringBuilder.append(text);
        stringBuilder.append("\' received");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.i;
        String text3 = this.e;
        s1.d item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.O(browserViewModel, text3);
        if (item2 != null) {
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.P(browserViewModel2, item2);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.i;
            v2.c item3 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.i(browserViewModel3);
            String text4 = item2.g();
            item3.k(text4);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel4 = this.i;
            C5.b item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel4);
            String text5 = this.e;
            com.adguard.android.ui.viewmodel.browser.a$m item5 = new com.adguard.android.ui.viewmodel.browser.a$m(text5);
            item4.e((Object) item5);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel5 = this.i;
            g5.l item6 = browserViewModel5.i0();
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel6 = this.i;
            C5.b item7 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel6);
            ((androidx.lifecycle.MutableLiveData) item6).postValue((Object) item7);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel7 = this.i;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.M(browserViewModel7);
            C3.a item8 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            String text6 = this.e;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Request \'undo close tab for session ");
            stringBuilder2.append(text6);
            stringBuilder2.append("\' processed");
            String text7 = stringBuilder2.toString();
            item8.debug(text7);
            return;
        }
    }
}
