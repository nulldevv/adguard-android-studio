package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$c$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment i;
    public final S2.a$a j;
    public final String k;
    public final C5.a l;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e m;

    public HttpsExclusionsFragment$c$a$c(C5.a item, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, S2.a$a item2, String text, C5.a item3, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item4) {
        super(1);
        this.e = item;
        this.i = httpsExclusionsFragment;
        this.j = item2;
        this.k = text;
        this.l = item3;
        this.m = item4;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int[] array = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$c$a.a;
        int value = ((Enum) it).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            C5.a item = this.e;
            Boolean item2 = Boolean.FALSE;
            item.b((Object) item2);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.i;
            S2.a item3 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
            S2.a$a item4 = this.j;
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = item4.c();
            String text = this.k;
            item3.r(httpsFilteringMode, text, false);
            C5.a item5 = this.l;
            item5.b((Object) item2);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item6 = this.m;
            C5.a item7 = item6.j();
            item7.b((Object) item2);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment2 = this.i;
            S2.a item8 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment2);
            S2.a$a item9 = this.j;
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode2 = item9.c();
            String text2 = this.k;
            item8.s(httpsFilteringMode2, text2, true);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item10 = this.m;
            int value3 = ((Enum) it).ordinal();
            int value4 = array[value3];
            if (value4 == 1) {
                item10.l(false);
                return;
            }
            if (value4 == 2) {
                item10.l(false);
                return;
            }
            if (value4 != 3) {
                e7.l item11 = new e7.l();
                throw item11;
            }
            item10.l(true);
            return;
        }
        if (value2 == 2) {
            C5.a item12 = this.e;
            Object object = item12.a();
            Boolean item13 = (Boolean) object;
            boolean flag = item13.booleanValue();
            if (flag) {
                C5.a item14 = this.l;
                Boolean item15 = Boolean.FALSE;
                item14.b((Object) item15);
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item16 = this.m;
                C5.a item17 = item16.j();
                item17.b((Object) item15);
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment3 = this.i;
                S2.a item18 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment3);
                S2.a$a item19 = this.j;
                com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode3 = item19.c();
                String text3 = this.k;
                item18.s(httpsFilteringMode3, text3, true);
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item20 = this.m;
                int value5 = ((Enum) it).ordinal();
                int value6 = array[value5];
                if (value6 == 1) {
                    item20.l(false);
                    return;
                }
                if (value6 == 2) {
                    item20.l(false);
                    return;
                }
                if (value6 != 3) {
                    e7.l item21 = new e7.l();
                    throw item21;
                }
                item20.l(true);
                return;
            }
            C5.a item22 = this.e;
            Boolean item23 = Boolean.TRUE;
            item22.b((Object) item23);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment4 = this.i;
            S2.a item24 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment4);
            S2.a$a item25 = this.j;
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode4 = item25.c();
            String text4 = this.k;
            item24.r(httpsFilteringMode4, text4, true);
            C5.a item26 = this.l;
            Boolean item27 = Boolean.FALSE;
            item26.b((Object) item27);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item28 = this.m;
            C5.a item29 = item28.j();
            item29.b((Object) item27);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment5 = this.i;
            S2.a item30 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment5);
            S2.a$a item31 = this.j;
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode5 = item31.c();
            String text5 = this.k;
            item30.s(httpsFilteringMode5, text5, true);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item32 = this.m;
            int value7 = ((Enum) it).ordinal();
            int value8 = array[value7];
            if (value8 == 1) {
                item32.l(false);
                return;
            }
            if (value8 == 2) {
                item32.l(false);
                return;
            }
            if (value8 != 3) {
                e7.l item33 = new e7.l();
                throw item33;
            }
            item32.l(true);
            return;
        }
        if (value2 == 3) {
            C5.a item34 = this.e;
            Boolean item35 = Boolean.TRUE;
            item34.b((Object) item35);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment6 = this.i;
            S2.a item36 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment6);
            S2.a$a item37 = this.j;
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode6 = item37.c();
            String text6 = this.k;
            item36.r(httpsFilteringMode6, text6, true);
            C5.a item38 = this.l;
            item38.b((Object) item35);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item39 = this.m;
            C5.a item40 = item39.j();
            item40.b((Object) item35);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment7 = this.i;
            S2.a item41 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment7);
            S2.a$a item42 = this.j;
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode7 = item42.c();
            String text7 = this.k;
            item41.s(httpsFilteringMode7, text7, false);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item43 = this.m;
            int value9 = ((Enum) it).ordinal();
            int value10 = array[value9];
            if (value10 == 1) {
                item43.l(false);
                return;
            }
            if (value10 == 2) {
                item43.l(false);
                return;
            }
            if (value10 != 3) {
                e7.l item44 = new e7.l();
                throw item44;
            }
            item43.l(true);
            return;
        }
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item45 = this.m;
        int value11 = ((Enum) it).ordinal();
        int value12 = array[value11];
        if (value12 == 1) {
            item45.l(false);
            return;
        }
        if (value12 == 2) {
            item45.l(false);
            return;
        }
        if (value12 != 3) {
            e7.l item46 = new e7.l();
            throw item46;
        }
        item45.l(true);
    }

    public Object invoke(Object object) {
        com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item = (com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
