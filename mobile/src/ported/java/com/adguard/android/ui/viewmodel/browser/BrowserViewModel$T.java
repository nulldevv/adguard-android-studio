package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$T extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;
    public final String i;
    public final android.webkit.WebView j;
    public final boolean k;

    public BrowserViewModel$T(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, String text, android.webkit.WebView webView, boolean flag) {
        super(0);
        this.e = browserViewModel;
        this.i = text;
        this.j = webView;
        this.k = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        java.util.HashMap hashMap = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel);
        String text = this.i;
        Object object = hashMap.get((Object) text);
        K2.g item = (K2.g) object;
        if (item != null) {
            android.webkit.WebView webView = this.j;
            boolean flag = this.k;
            String text2 = item.O(webView, flag);
            if (text2 != null) {
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.e;
                com.adguard.android.management.filtering.a item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel2);
                java.util.List list = item2.a();
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.e;
                com.adguard.android.management.filtering.a item3 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel3);
                java.util.List list2 = item3.c();
                boolean flag2 = list.contains((Object) text2);
                if (!flag2) {
                    if (!flag2) {
                        if (flag2) {
                            C3.a item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Filtering rule ");
                            stringBuilder.append(text2);
                            stringBuilder.append(" already not exists in all user rules, do nothing");
                            String text3 = stringBuilder.toString();
                            item4.debug(text3);
                            item.M();
                            return;
                        }
                        boolean flag3 = this.k;
                        if (flag3) {
                            C3.a item5 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Filtering rule ");
                            stringBuilder2.append(text2);
                            stringBuilder2.append(" already not exists in all user rules, do nothing");
                            String text4 = stringBuilder2.toString();
                            item5.debug(text4);
                            item.M();
                            return;
                        }
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel4 = this.e;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e item6 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Add;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.G(browserViewModel4, text2, item6);
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel5 = this.e;
                        com.adguard.android.management.filtering.a item7 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel5);
                        item7.h0(text2);
                        C3.a item8 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("Disable web filtering, filtering rule ");
                        stringBuilder3.append(text2);
                        stringBuilder3.append(" should be added to user rules");
                        String text5 = stringBuilder3.toString();
                        item8.debug(text5);
                        item.M();
                        return;
                    }
                    boolean flag4 = this.k;
                    if (flag4) {
                        if (flag2) {
                            C3.a item9 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder4 = new StringBuilder();
                            stringBuilder4.append("Filtering rule ");
                            stringBuilder4.append(text2);
                            stringBuilder4.append(" already not exists in all user rules, do nothing");
                            String text6 = stringBuilder4.toString();
                            item9.debug(text6);
                            item.M();
                            return;
                        }
                        boolean flag5 = this.k;
                        if (flag5) {
                            C3.a item10 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder5 = new StringBuilder();
                            stringBuilder5.append("Filtering rule ");
                            stringBuilder5.append(text2);
                            stringBuilder5.append(" already not exists in all user rules, do nothing");
                            String text7 = stringBuilder5.toString();
                            item10.debug(text7);
                            item.M();
                            return;
                        }
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel6 = this.e;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e item11 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Add;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.G(browserViewModel6, text2, item11);
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel7 = this.e;
                        com.adguard.android.management.filtering.a item12 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel7);
                        item12.h0(text2);
                        C3.a item13 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                        StringBuilder stringBuilder6 = new StringBuilder();
                        stringBuilder6.append("Disable web filtering, filtering rule ");
                        stringBuilder6.append(text2);
                        stringBuilder6.append(" should be added to user rules");
                        String text8 = stringBuilder6.toString();
                        item13.debug(text8);
                        item.M();
                        return;
                    }
                    boolean flag6 = list2.contains((Object) text2);
                    if (!flag6) {
                        if (flag2) {
                            C3.a item14 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder7 = new StringBuilder();
                            stringBuilder7.append("Filtering rule ");
                            stringBuilder7.append(text2);
                            stringBuilder7.append(" already not exists in all user rules, do nothing");
                            String text9 = stringBuilder7.toString();
                            item14.debug(text9);
                            item.M();
                            return;
                        }
                        boolean flag7 = this.k;
                        if (flag7) {
                            C3.a item15 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder8 = new StringBuilder();
                            stringBuilder8.append("Filtering rule ");
                            stringBuilder8.append(text2);
                            stringBuilder8.append(" already not exists in all user rules, do nothing");
                            String text10 = stringBuilder8.toString();
                            item15.debug(text10);
                            item.M();
                            return;
                        }
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel8 = this.e;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e item16 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Add;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.G(browserViewModel8, text2, item16);
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel9 = this.e;
                        com.adguard.android.management.filtering.a item17 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel9);
                        item17.h0(text2);
                        C3.a item18 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                        StringBuilder stringBuilder9 = new StringBuilder();
                        stringBuilder9.append("Disable web filtering, filtering rule ");
                        stringBuilder9.append(text2);
                        stringBuilder9.append(" should be added to user rules");
                        String text11 = stringBuilder9.toString();
                        item18.debug(text11);
                        item.M();
                        return;
                    }
                    com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel10 = this.e;
                    com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e item19 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Add;
                    com.adguard.android.ui.viewmodel.browser.BrowserViewModel.G(browserViewModel10, text2, item19);
                    com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel11 = this.e;
                    com.adguard.android.management.filtering.a item20 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel11);
                    item20.E1(text2);
                    C3.a item21 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                    StringBuilder stringBuilder10 = new StringBuilder();
                    stringBuilder10.append("Disable web filtering, filtering rule ");
                    stringBuilder10.append(text2);
                    stringBuilder10.append(" already exists but disabled");
                    String text12 = stringBuilder10.toString();
                    item21.debug(text12);
                    item.M();
                    return;
                }
                boolean flag8 = this.k;
                if (!flag8) {
                    if (!flag2) {
                        if (flag2) {
                            C3.a item22 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder11 = new StringBuilder();
                            stringBuilder11.append("Filtering rule ");
                            stringBuilder11.append(text2);
                            stringBuilder11.append(" already not exists in all user rules, do nothing");
                            String text13 = stringBuilder11.toString();
                            item22.debug(text13);
                            item.M();
                            return;
                        }
                        boolean flag9 = this.k;
                        if (flag9) {
                            C3.a item23 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder12 = new StringBuilder();
                            stringBuilder12.append("Filtering rule ");
                            stringBuilder12.append(text2);
                            stringBuilder12.append(" already not exists in all user rules, do nothing");
                            String text14 = stringBuilder12.toString();
                            item23.debug(text14);
                            item.M();
                            return;
                        }
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel12 = this.e;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e item24 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Add;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.G(browserViewModel12, text2, item24);
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel13 = this.e;
                        com.adguard.android.management.filtering.a item25 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel13);
                        item25.h0(text2);
                        C3.a item26 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                        StringBuilder stringBuilder13 = new StringBuilder();
                        stringBuilder13.append("Disable web filtering, filtering rule ");
                        stringBuilder13.append(text2);
                        stringBuilder13.append(" should be added to user rules");
                        String text15 = stringBuilder13.toString();
                        item26.debug(text15);
                        item.M();
                        return;
                    }
                    boolean flag10 = this.k;
                    if (flag10) {
                        if (flag2) {
                            C3.a item27 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder14 = new StringBuilder();
                            stringBuilder14.append("Filtering rule ");
                            stringBuilder14.append(text2);
                            stringBuilder14.append(" already not exists in all user rules, do nothing");
                            String text16 = stringBuilder14.toString();
                            item27.debug(text16);
                            item.M();
                            return;
                        }
                        boolean flag11 = this.k;
                        if (flag11) {
                            C3.a item28 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder15 = new StringBuilder();
                            stringBuilder15.append("Filtering rule ");
                            stringBuilder15.append(text2);
                            stringBuilder15.append(" already not exists in all user rules, do nothing");
                            String text17 = stringBuilder15.toString();
                            item28.debug(text17);
                            item.M();
                            return;
                        }
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel14 = this.e;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e item29 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Add;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.G(browserViewModel14, text2, item29);
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel15 = this.e;
                        com.adguard.android.management.filtering.a item30 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel15);
                        item30.h0(text2);
                        C3.a item31 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                        StringBuilder stringBuilder16 = new StringBuilder();
                        stringBuilder16.append("Disable web filtering, filtering rule ");
                        stringBuilder16.append(text2);
                        stringBuilder16.append(" should be added to user rules");
                        String text18 = stringBuilder16.toString();
                        item31.debug(text18);
                        item.M();
                        return;
                    }
                    boolean flag12 = list2.contains((Object) text2);
                    if (!flag12) {
                        if (flag2) {
                            C3.a item32 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder17 = new StringBuilder();
                            stringBuilder17.append("Filtering rule ");
                            stringBuilder17.append(text2);
                            stringBuilder17.append(" already not exists in all user rules, do nothing");
                            String text19 = stringBuilder17.toString();
                            item32.debug(text19);
                            item.M();
                            return;
                        }
                        boolean flag13 = this.k;
                        if (flag13) {
                            C3.a item33 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                            StringBuilder stringBuilder18 = new StringBuilder();
                            stringBuilder18.append("Filtering rule ");
                            stringBuilder18.append(text2);
                            stringBuilder18.append(" already not exists in all user rules, do nothing");
                            String text20 = stringBuilder18.toString();
                            item33.debug(text20);
                            item.M();
                            return;
                        }
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel16 = this.e;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e item34 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Add;
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.G(browserViewModel16, text2, item34);
                        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel17 = this.e;
                        com.adguard.android.management.filtering.a item35 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel17);
                        item35.h0(text2);
                        C3.a item36 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                        StringBuilder stringBuilder19 = new StringBuilder();
                        stringBuilder19.append("Disable web filtering, filtering rule ");
                        stringBuilder19.append(text2);
                        stringBuilder19.append(" should be added to user rules");
                        String text21 = stringBuilder19.toString();
                        item36.debug(text21);
                        item.M();
                        return;
                    }
                    com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel18 = this.e;
                    com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e item37 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Add;
                    com.adguard.android.ui.viewmodel.browser.BrowserViewModel.G(browserViewModel18, text2, item37);
                    com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel19 = this.e;
                    com.adguard.android.management.filtering.a item38 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel19);
                    item38.E1(text2);
                    C3.a item39 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                    StringBuilder stringBuilder20 = new StringBuilder();
                    stringBuilder20.append("Disable web filtering, filtering rule ");
                    stringBuilder20.append(text2);
                    stringBuilder20.append(" already exists but disabled");
                    String text22 = stringBuilder20.toString();
                    item39.debug(text22);
                    item.M();
                    return;
                }
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel20 = this.e;
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e item40 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e.Remove;
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel.G(browserViewModel20, text2, item40);
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel21 = this.e;
                com.adguard.android.management.filtering.a item41 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.m(browserViewModel21);
                item41.g3(text2);
                C3.a item42 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                StringBuilder stringBuilder21 = new StringBuilder();
                stringBuilder21.append("Enable web filtering, filtering rule ");
                stringBuilder21.append(text2);
                stringBuilder21.append(" should be removed from user rules");
                String text23 = stringBuilder21.toString();
                item42.debug(text23);
                item.M();
                return;
            }
            item.M();
            C3.a item43 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            boolean flag14 = this.k;
            String text24 = this.i;
            StringBuilder stringBuilder22 = new StringBuilder();
            stringBuilder22.append("Failed to set filtering state enabled to ");
            stringBuilder22.append(flag14);
            stringBuilder22.append(" for sessionId ");
            stringBuilder22.append(text24);
            String text25 = stringBuilder22.toString();
            item43.debug(text25);
            return;
        }
        C3.a item44 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text26 = this.i;
        StringBuilder stringBuilder23 = new StringBuilder();
        stringBuilder23.append("Failed to get tab assistant for session=");
        stringBuilder23.append(text26);
        String text27 = stringBuilder23.toString();
        item44.debug(text27);
    }
}
