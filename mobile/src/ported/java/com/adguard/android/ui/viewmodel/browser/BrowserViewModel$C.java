package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$C extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;
    public final boolean j;

    public BrowserViewModel$C(String text, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, boolean flag) {
        super(0);
        this.e = text;
        this.i = browserViewModel;
        this.j = flag;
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
        stringBuilder.append("Request \'open new tab for input ");
        stringBuilder.append(text);
        stringBuilder.append("\' received");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.i;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.h(browserViewModel);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.e(browserViewModel2);
        long value = System.currentTimeMillis();
        String text3 = String.valueOf(value);
        s1.d item2 = new s1.d(text3, "", (String) null, (android.graphics.drawable.Drawable) null, (v2.k) null, false, false, (H0.a) null, (Integer) null, false);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.i;
        java.util.HashMap hashMap = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel3);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel4 = this.i;
        android.content.Context context = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.k(browserViewModel4);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel5 = this.i;
        O0.a item3 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.t(browserViewModel5);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel6 = this.i;
        v2.c item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.i(browserViewModel6);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel7 = this.i;
        v2.A item5 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.x(browserViewModel7);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel8 = this.i;
        m3.N item6 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.z(browserViewModel8);
        K2.g item7 = new K2.g(context, item2, text3, item3, item4, item5, item6);
        ((java.util.Map) hashMap).put((Object) text3, (Object) item7);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel9 = this.i;
        java.util.ArrayList arrayList = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.p(browserViewModel9);
        arrayList.add((Object) item2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel10 = this.i;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.P(browserViewModel10, item2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel11 = this.i;
        C5.b item8 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel11);
        String text4 = this.e;
        boolean flag = this.j;
        com.adguard.android.ui.viewmodel.browser.a$j item9 = new com.adguard.android.ui.viewmodel.browser.a$j(text3, text4, flag);
        item8.e((Object) item9);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel12 = this.i;
        g5.l item10 = browserViewModel12.i0();
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel13 = this.i;
        C5.b item11 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel13);
        ((androidx.lifecycle.MutableLiveData) item10).postValue((Object) item11);
        C3.a item12 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text5 = this.e;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Request \'open new tab for input ");
        stringBuilder2.append(text5);
        stringBuilder2.append("\' processed");
        String text6 = stringBuilder2.toString();
        item12.debug(text6);
    }
}
