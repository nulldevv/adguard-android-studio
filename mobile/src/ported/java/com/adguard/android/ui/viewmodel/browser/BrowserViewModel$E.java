package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$E extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final String i;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel j;

    public BrowserViewModel$E(String text, String text2, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
        super(0);
        this.e = text;
        this.i = text2;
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
        String text2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'open saved session with sessionId ");
        stringBuilder.append(text);
        stringBuilder.append(" and input ");
        stringBuilder.append(text2);
        stringBuilder.append(" or open existing tab\' received");
        String text3 = stringBuilder.toString();
        item.debug(text3);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.j;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.h(browserViewModel);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.j;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.e(browserViewModel2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.j;
        s1.d item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.v(browserViewModel3);
        if (item2 == null) {
            String text4 = this.e;
            boolean flag = kotlin.jvm.internal.p.b((Object) null, (Object) text4);
            if (!flag) {
                String text5 = this.e;
                String text6 = this.i;
                s1.d item3 = new s1.d(text5, text6, (String) null, (android.graphics.drawable.Drawable) null, (v2.k) null, false, false, (H0.a) null, (Integer) null, false);
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel4 = this.j;
                java.util.HashMap hashMap = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel4);
                String text7 = this.e;
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel5 = this.j;
                android.content.Context context = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.k(browserViewModel5);
                String text8 = this.e;
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel6 = this.j;
                O0.a item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.t(browserViewModel6);
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel7 = this.j;
                v2.c item5 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.i(browserViewModel7);
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel8 = this.j;
                v2.A item6 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.x(browserViewModel8);
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel9 = this.j;
                m3.N item7 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.z(browserViewModel9);
                K2.g item8 = new K2.g(context, item3, text8, item4, item5, item6, item7);
                ((java.util.Map) hashMap).put((Object) text7, (Object) item8);
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel10 = this.j;
                java.util.ArrayList arrayList = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.p(browserViewModel10);
                arrayList.add((Object) item3);
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel11 = this.j;
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel.P(browserViewModel11, item3);
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel12 = this.j;
                C5.b item9 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel12);
                String text9 = this.e;
                String text10 = this.i;
                com.adguard.android.ui.viewmodel.browser.a$j item10 = new com.adguard.android.ui.viewmodel.browser.a$j(text9, text10, false, 4, (kotlin.jvm.internal.h) null);
                item9.e((Object) item10);
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel13 = this.j;
                g5.l item11 = browserViewModel13.i0();
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel14 = this.j;
                C5.b item12 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel14);
                ((androidx.lifecycle.MutableLiveData) item11).postValue((Object) item12);
                C3.a item13 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                String text11 = this.e;
                String text12 = this.i;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Request \'open saved session with sessionId ");
                stringBuilder2.append(text11);
                stringBuilder2.append(" and input ");
                stringBuilder2.append(text12);
                stringBuilder2.append(" or open existing tab\' processed");
                String text13 = stringBuilder2.toString();
                item13.debug(text13);
                return;
            }
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel15 = this.j;
            String text14 = this.e;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.E(browserViewModel15, text14, (String) null);
            C3.a item14 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            String text15 = this.e;
            String text16 = this.i;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Request \'open saved session with sessionId ");
            stringBuilder3.append(text15);
            stringBuilder3.append(" and input ");
            stringBuilder3.append(text16);
            stringBuilder3.append(" or open existing tab\' processed: already opened tab");
            String text17 = stringBuilder3.toString();
            item14.debug(text17);
            return;
        }
        String text18 = item2.g();
        String text19 = this.e;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text18, (Object) text19);
        if (!flag2) {
            String text20 = this.e;
            String text21 = this.i;
            s1.d item15 = new s1.d(text20, text21, (String) null, (android.graphics.drawable.Drawable) null, (v2.k) null, false, false, (H0.a) null, (Integer) null, false);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel16 = this.j;
            java.util.HashMap hashMap2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel16);
            String text22 = this.e;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel17 = this.j;
            android.content.Context context2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.k(browserViewModel17);
            String text23 = this.e;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel18 = this.j;
            O0.a item16 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.t(browserViewModel18);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel19 = this.j;
            v2.c item17 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.i(browserViewModel19);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel20 = this.j;
            v2.A item18 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.x(browserViewModel20);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel21 = this.j;
            m3.N item19 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.z(browserViewModel21);
            K2.g item20 = new K2.g(context2, item15, text23, item16, item17, item18, item19);
            ((java.util.Map) hashMap2).put((Object) text22, (Object) item20);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel22 = this.j;
            java.util.ArrayList arrayList2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.p(browserViewModel22);
            arrayList2.add((Object) item15);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel23 = this.j;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.P(browserViewModel23, item15);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel24 = this.j;
            C5.b item21 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel24);
            String text24 = this.e;
            String text25 = this.i;
            com.adguard.android.ui.viewmodel.browser.a$j item22 = new com.adguard.android.ui.viewmodel.browser.a$j(text24, text25, false, 4, (kotlin.jvm.internal.h) null);
            item21.e((Object) item22);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel25 = this.j;
            g5.l item23 = browserViewModel25.i0();
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel26 = this.j;
            C5.b item24 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel26);
            ((androidx.lifecycle.MutableLiveData) item23).postValue((Object) item24);
            C3.a item25 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            String text26 = this.e;
            String text27 = this.i;
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Request \'open saved session with sessionId ");
            stringBuilder4.append(text26);
            stringBuilder4.append(" and input ");
            stringBuilder4.append(text27);
            stringBuilder4.append(" or open existing tab\' processed");
            String text28 = stringBuilder4.toString();
            item25.debug(text28);
            return;
        }
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel27 = this.j;
        String text29 = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.E(browserViewModel27, text29, (String) null);
        C3.a item26 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text30 = this.e;
        String text31 = this.i;
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("Request \'open saved session with sessionId ");
        stringBuilder5.append(text30);
        stringBuilder5.append(" and input ");
        stringBuilder5.append(text31);
        stringBuilder5.append(" or open existing tab\' processed: already opened tab");
        String text32 = stringBuilder5.toString();
        item26.debug(text32);
    }
}
