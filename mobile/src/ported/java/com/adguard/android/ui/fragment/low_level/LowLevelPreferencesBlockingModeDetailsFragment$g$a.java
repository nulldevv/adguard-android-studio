package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt */
public final class LowLevelPreferencesBlockingModeDetailsFragment$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment i;
    public final android.view.View j;

    public LowLevelPreferencesBlockingModeDetailsFragment$g$a(C5.b item, com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment, android.view.View view) {
        super(1);
        this.e = item;
        this.i = lowLevelPreferencesBlockingModeDetailsFragment;
        this.j = view;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "$this$entities");
        C5.b item = this.e;
        Object object = item.a();
        P2.a$b item2 = (P2.a$b) object;
        if (item2 != null) {
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment = this.i;
            com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = item2.a();
            int value = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.C(lowLevelPreferencesBlockingModeDetailsFragment, blockingModeType);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment2 = this.i;
            com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType2 = item2.a();
            int value2 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.B(lowLevelPreferencesBlockingModeDetailsFragment2, blockingModeType2);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$b item3 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$b(lowLevelPreferencesBlockingModeDetailsFragment, value, value2);
            list.add((Object) item3);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment3 = this.i;
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.REFUSED;
            android.view.View view = this.j;
            android.content.Context context = view.getContext();
            kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
            CharSequence charSequence = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment3, blockingMode, context);
            com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType3 = item2.a();
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode2 = item2.h();
            if (blockingMode2 != blockingMode) {
                X4.a item4 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item5 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment3, charSequence, blockingMode, blockingModeType3, false, item4);
                list.add((Object) item5);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment4 = this.i;
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode3 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.NXDOMAIN;
                android.view.View view2 = this.j;
                android.content.Context context2 = view2.getContext();
                kotlin.jvm.internal.p.f((Object) context2, "getContext(...)");
                CharSequence charSequence2 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment4, blockingMode3, context2);
                com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType4 = item2.a();
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode4 = item2.h();
                if (blockingMode4 != blockingMode3) {
                    X4.a item6 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item7 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment4, charSequence2, blockingMode3, blockingModeType4, false, item6);
                    list.add((Object) item7);
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment5 = this.i;
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode5 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.UNSPECIFIED_ADDRESS;
                    android.view.View view3 = this.j;
                    android.content.Context context3 = view3.getContext();
                    kotlin.jvm.internal.p.f((Object) context3, "getContext(...)");
                    CharSequence charSequence3 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment5, blockingMode5, context3);
                    com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType5 = item2.a();
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode6 = item2.h();
                    if (blockingMode6 != blockingMode5) {
                        X4.a item8 = item2.b();
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item9 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment5, charSequence3, blockingMode5, blockingModeType5, false, item8);
                        list.add((Object) item9);
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment6 = this.i;
                        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode7 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.ADDRESS;
                        android.view.View view4 = this.j;
                        android.content.Context context4 = view4.getContext();
                        kotlin.jvm.internal.p.f((Object) context4, "getContext(...)");
                        CharSequence charSequence4 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment6, blockingMode7, context4);
                        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType6 = item2.a();
                        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode8 = item2.h();
                        if (blockingMode8 != blockingMode7) {
                            X4.a item10 = item2.b();
                            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item11 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment6, charSequence4, blockingMode7, blockingModeType6, false, item10);
                            list.add((Object) item11);
                            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode9 = item2.h();
                            if (blockingMode9 != blockingMode7) {
                                return;
                            }
                            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment7 = this.i;
                            String text = item2.c();
                            String text2 = item2.d();
                            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item12 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment7, (CharSequence) text, (CharSequence) text2);
                            list.add((Object) item12);
                            return;
                        }
                        X4.a item13 = item2.b();
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item14 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment6, charSequence4, blockingMode7, blockingModeType6, true, item13);
                        list.add((Object) item14);
                        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode10 = item2.h();
                        if (blockingMode10 != blockingMode7) {
                            return;
                        }
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment8 = this.i;
                        String text3 = item2.c();
                        String text4 = item2.d();
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item15 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment8, (CharSequence) text3, (CharSequence) text4);
                        list.add((Object) item15);
                        return;
                    }
                    X4.a item16 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item17 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment5, charSequence3, blockingMode5, blockingModeType5, true, item16);
                    list.add((Object) item17);
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment9 = this.i;
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode11 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.ADDRESS;
                    android.view.View view5 = this.j;
                    android.content.Context context5 = view5.getContext();
                    kotlin.jvm.internal.p.f((Object) context5, "getContext(...)");
                    CharSequence charSequence5 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment9, blockingMode11, context5);
                    com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType7 = item2.a();
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode12 = item2.h();
                    if (blockingMode12 != blockingMode11) {
                        X4.a item18 = item2.b();
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item19 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment9, charSequence5, blockingMode11, blockingModeType7, false, item18);
                        list.add((Object) item19);
                        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode13 = item2.h();
                        if (blockingMode13 != blockingMode11) {
                            return;
                        }
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment10 = this.i;
                        String text5 = item2.c();
                        String text6 = item2.d();
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item20 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment10, (CharSequence) text5, (CharSequence) text6);
                        list.add((Object) item20);
                        return;
                    }
                    X4.a item21 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item22 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment9, charSequence5, blockingMode11, blockingModeType7, true, item21);
                    list.add((Object) item22);
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode14 = item2.h();
                    if (blockingMode14 != blockingMode11) {
                        return;
                    }
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment11 = this.i;
                    String text7 = item2.c();
                    String text8 = item2.d();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item23 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment11, (CharSequence) text7, (CharSequence) text8);
                    list.add((Object) item23);
                    return;
                }
                X4.a item24 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item25 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment4, charSequence2, blockingMode3, blockingModeType4, true, item24);
                list.add((Object) item25);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment12 = this.i;
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode15 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.UNSPECIFIED_ADDRESS;
                android.view.View view6 = this.j;
                android.content.Context context6 = view6.getContext();
                kotlin.jvm.internal.p.f((Object) context6, "getContext(...)");
                CharSequence charSequence6 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment12, blockingMode15, context6);
                com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType8 = item2.a();
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode16 = item2.h();
                if (blockingMode16 != blockingMode15) {
                    X4.a item26 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item27 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment12, charSequence6, blockingMode15, blockingModeType8, false, item26);
                    list.add((Object) item27);
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment13 = this.i;
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode17 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.ADDRESS;
                    android.view.View view7 = this.j;
                    android.content.Context context7 = view7.getContext();
                    kotlin.jvm.internal.p.f((Object) context7, "getContext(...)");
                    CharSequence charSequence7 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment13, blockingMode17, context7);
                    com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType9 = item2.a();
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode18 = item2.h();
                    if (blockingMode18 != blockingMode17) {
                        X4.a item28 = item2.b();
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item29 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment13, charSequence7, blockingMode17, blockingModeType9, false, item28);
                        list.add((Object) item29);
                        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode19 = item2.h();
                        if (blockingMode19 != blockingMode17) {
                            return;
                        }
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment14 = this.i;
                        String text9 = item2.c();
                        String text10 = item2.d();
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item30 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment14, (CharSequence) text9, (CharSequence) text10);
                        list.add((Object) item30);
                        return;
                    }
                    X4.a item31 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item32 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment13, charSequence7, blockingMode17, blockingModeType9, true, item31);
                    list.add((Object) item32);
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode20 = item2.h();
                    if (blockingMode20 != blockingMode17) {
                        return;
                    }
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment15 = this.i;
                    String text11 = item2.c();
                    String text12 = item2.d();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item33 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment15, (CharSequence) text11, (CharSequence) text12);
                    list.add((Object) item33);
                    return;
                }
                X4.a item34 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item35 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment12, charSequence6, blockingMode15, blockingModeType8, true, item34);
                list.add((Object) item35);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment16 = this.i;
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode21 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.ADDRESS;
                android.view.View view8 = this.j;
                android.content.Context context8 = view8.getContext();
                kotlin.jvm.internal.p.f((Object) context8, "getContext(...)");
                CharSequence charSequence8 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment16, blockingMode21, context8);
                com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType10 = item2.a();
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode22 = item2.h();
                if (blockingMode22 != blockingMode21) {
                    X4.a item36 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item37 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment16, charSequence8, blockingMode21, blockingModeType10, false, item36);
                    list.add((Object) item37);
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode23 = item2.h();
                    if (blockingMode23 != blockingMode21) {
                        return;
                    }
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment17 = this.i;
                    String text13 = item2.c();
                    String text14 = item2.d();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item38 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment17, (CharSequence) text13, (CharSequence) text14);
                    list.add((Object) item38);
                    return;
                }
                X4.a item39 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item40 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment16, charSequence8, blockingMode21, blockingModeType10, true, item39);
                list.add((Object) item40);
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode24 = item2.h();
                if (blockingMode24 != blockingMode21) {
                    return;
                }
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment18 = this.i;
                String text15 = item2.c();
                String text16 = item2.d();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item41 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment18, (CharSequence) text15, (CharSequence) text16);
                list.add((Object) item41);
                return;
            }
            X4.a item42 = item2.b();
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item43 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment3, charSequence, blockingMode, blockingModeType3, true, item42);
            list.add((Object) item43);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment19 = this.i;
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode25 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.NXDOMAIN;
            android.view.View view9 = this.j;
            android.content.Context context9 = view9.getContext();
            kotlin.jvm.internal.p.f((Object) context9, "getContext(...)");
            CharSequence charSequence9 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment19, blockingMode25, context9);
            com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType11 = item2.a();
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode26 = item2.h();
            if (blockingMode26 != blockingMode25) {
                X4.a item44 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item45 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment19, charSequence9, blockingMode25, blockingModeType11, false, item44);
                list.add((Object) item45);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment20 = this.i;
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode27 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.UNSPECIFIED_ADDRESS;
                android.view.View view10 = this.j;
                android.content.Context context10 = view10.getContext();
                kotlin.jvm.internal.p.f((Object) context10, "getContext(...)");
                CharSequence charSequence10 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment20, blockingMode27, context10);
                com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType12 = item2.a();
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode28 = item2.h();
                if (blockingMode28 != blockingMode27) {
                    X4.a item46 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item47 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment20, charSequence10, blockingMode27, blockingModeType12, false, item46);
                    list.add((Object) item47);
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment21 = this.i;
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode29 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.ADDRESS;
                    android.view.View view11 = this.j;
                    android.content.Context context11 = view11.getContext();
                    kotlin.jvm.internal.p.f((Object) context11, "getContext(...)");
                    CharSequence charSequence11 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment21, blockingMode29, context11);
                    com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType13 = item2.a();
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode30 = item2.h();
                    if (blockingMode30 != blockingMode29) {
                        X4.a item48 = item2.b();
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item49 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment21, charSequence11, blockingMode29, blockingModeType13, false, item48);
                        list.add((Object) item49);
                        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode31 = item2.h();
                        if (blockingMode31 != blockingMode29) {
                            return;
                        }
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment22 = this.i;
                        String text17 = item2.c();
                        String text18 = item2.d();
                        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item50 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment22, (CharSequence) text17, (CharSequence) text18);
                        list.add((Object) item50);
                        return;
                    }
                    X4.a item51 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item52 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment21, charSequence11, blockingMode29, blockingModeType13, true, item51);
                    list.add((Object) item52);
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode32 = item2.h();
                    if (blockingMode32 != blockingMode29) {
                        return;
                    }
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment23 = this.i;
                    String text19 = item2.c();
                    String text20 = item2.d();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item53 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment23, (CharSequence) text19, (CharSequence) text20);
                    list.add((Object) item53);
                    return;
                }
                X4.a item54 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item55 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment20, charSequence10, blockingMode27, blockingModeType12, true, item54);
                list.add((Object) item55);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment24 = this.i;
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode33 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.ADDRESS;
                android.view.View view12 = this.j;
                android.content.Context context12 = view12.getContext();
                kotlin.jvm.internal.p.f((Object) context12, "getContext(...)");
                CharSequence charSequence12 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment24, blockingMode33, context12);
                com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType14 = item2.a();
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode34 = item2.h();
                if (blockingMode34 != blockingMode33) {
                    X4.a item56 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item57 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment24, charSequence12, blockingMode33, blockingModeType14, false, item56);
                    list.add((Object) item57);
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode35 = item2.h();
                    if (blockingMode35 != blockingMode33) {
                        return;
                    }
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment25 = this.i;
                    String text21 = item2.c();
                    String text22 = item2.d();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item58 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment25, (CharSequence) text21, (CharSequence) text22);
                    list.add((Object) item58);
                    return;
                }
                X4.a item59 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item60 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment24, charSequence12, blockingMode33, blockingModeType14, true, item59);
                list.add((Object) item60);
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode36 = item2.h();
                if (blockingMode36 != blockingMode33) {
                    return;
                }
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment26 = this.i;
                String text23 = item2.c();
                String text24 = item2.d();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item61 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment26, (CharSequence) text23, (CharSequence) text24);
                list.add((Object) item61);
                return;
            }
            X4.a item62 = item2.b();
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item63 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment19, charSequence9, blockingMode25, blockingModeType11, true, item62);
            list.add((Object) item63);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment27 = this.i;
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode37 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.UNSPECIFIED_ADDRESS;
            android.view.View view13 = this.j;
            android.content.Context context13 = view13.getContext();
            kotlin.jvm.internal.p.f((Object) context13, "getContext(...)");
            CharSequence charSequence13 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment27, blockingMode37, context13);
            com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType15 = item2.a();
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode38 = item2.h();
            if (blockingMode38 != blockingMode37) {
                X4.a item64 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item65 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment27, charSequence13, blockingMode37, blockingModeType15, false, item64);
                list.add((Object) item65);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment28 = this.i;
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode39 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.ADDRESS;
                android.view.View view14 = this.j;
                android.content.Context context14 = view14.getContext();
                kotlin.jvm.internal.p.f((Object) context14, "getContext(...)");
                CharSequence charSequence14 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment28, blockingMode39, context14);
                com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType16 = item2.a();
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode40 = item2.h();
                if (blockingMode40 != blockingMode39) {
                    X4.a item66 = item2.b();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item67 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment28, charSequence14, blockingMode39, blockingModeType16, false, item66);
                    list.add((Object) item67);
                    com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode41 = item2.h();
                    if (blockingMode41 != blockingMode39) {
                        return;
                    }
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment29 = this.i;
                    String text25 = item2.c();
                    String text26 = item2.d();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item68 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment29, (CharSequence) text25, (CharSequence) text26);
                    list.add((Object) item68);
                    return;
                }
                X4.a item69 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item70 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment28, charSequence14, blockingMode39, blockingModeType16, true, item69);
                list.add((Object) item70);
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode42 = item2.h();
                if (blockingMode42 != blockingMode39) {
                    return;
                }
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment30 = this.i;
                String text27 = item2.c();
                String text28 = item2.d();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item71 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment30, (CharSequence) text27, (CharSequence) text28);
                list.add((Object) item71);
                return;
            }
            X4.a item72 = item2.b();
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item73 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment27, charSequence13, blockingMode37, blockingModeType15, true, item72);
            list.add((Object) item73);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment31 = this.i;
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode43 = com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode.ADDRESS;
            android.view.View view15 = this.j;
            android.content.Context context15 = view15.getContext();
            kotlin.jvm.internal.p.f((Object) context15, "getContext(...)");
            CharSequence charSequence15 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.G(lowLevelPreferencesBlockingModeDetailsFragment31, blockingMode43, context15);
            com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType17 = item2.a();
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode44 = item2.h();
            if (blockingMode44 != blockingMode43) {
                X4.a item74 = item2.b();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item75 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment31, charSequence15, blockingMode43, blockingModeType17, false, item74);
                list.add((Object) item75);
                com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode45 = item2.h();
                if (blockingMode45 != blockingMode43) {
                    return;
                }
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment32 = this.i;
                String text29 = item2.c();
                String text30 = item2.d();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item76 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment32, (CharSequence) text29, (CharSequence) text30);
                list.add((Object) item76);
                return;
            }
            X4.a item77 = item2.b();
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item78 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a(lowLevelPreferencesBlockingModeDetailsFragment31, charSequence15, blockingMode43, blockingModeType17, true, item77);
            list.add((Object) item78);
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode46 = item2.h();
            if (blockingMode46 != blockingMode43) {
                return;
            }
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment33 = this.i;
            String text31 = item2.c();
            String text32 = item2.d();
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item79 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c(lowLevelPreferencesBlockingModeDetailsFragment33, (CharSequence) text31, (CharSequence) text32);
            list.add((Object) item79);
            return;
        }
    }
}
