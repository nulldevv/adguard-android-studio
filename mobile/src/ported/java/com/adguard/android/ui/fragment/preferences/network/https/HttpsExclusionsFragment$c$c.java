package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final C5.a i;
    public final C5.a j;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e k;
    public final S2.a$a l;

    public HttpsExclusionsFragment$c$c(C5.a item, C5.a item2, C5.a item3, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item4, S2.a$a item5) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C5.a item = it.j();
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        C5.a item3 = this.e;
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag2 = item4.booleanValue();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        C5.a item5 = it.k();
        Object object3 = item5.a();
        Boolean item6 = (Boolean) object3;
        boolean flag3 = item6.booleanValue();
        C5.a item7 = this.i;
        Object object4 = item7.a();
        Boolean item8 = (Boolean) object4;
        boolean flag4 = item8.booleanValue();
        if (flag3 != flag4) {
            return Boolean.valueOf(false);
        }
        C5.a item9 = it.l();
        Object object5 = item9.a();
        Boolean item10 = (Boolean) object5;
        boolean flag5 = item10.booleanValue();
        C5.a item11 = this.j;
        Object object6 = item11.a();
        Boolean item12 = (Boolean) object6;
        boolean flag6 = item12.booleanValue();
        if (flag5 != flag6) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item13 = it.n();
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item14 = this.k;
        boolean flag7 = kotlin.jvm.internal.p.b((Object) item13, (Object) item14);
        if (!flag7) {
            return Boolean.valueOf(false);
        }
        S2.a$a item15 = it.i();
        X4.a item16 = item15.a();
        S2.a$a item17 = this.l;
        X4.a item18 = item17.a();
        if (item16 != item18) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c item = (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
