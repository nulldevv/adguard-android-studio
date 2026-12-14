package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$c extends N4.p {
    public final S2.a$a g;
    public final C5.a h;
    public final String i;
    public final C5.a j;
    public final C5.a k;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e l;
    public final C5.b m;
    public final C5.b n;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment o;

    public HttpsExclusionsFragment$c(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, S2.a$a item, C5.a item2, String text, C5.a item3, C5.a item4, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item5) {
        this(httpsExclusionsFragment, item, item2, text, item3, item4, item5, new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null), new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null));
        kotlin.jvm.internal.p.g((Object) item, "configuration");
        kotlin.jvm.internal.p.g((Object) item2, "enabled");
        kotlin.jvm.internal.p.g((Object) text, "rule");
        kotlin.jvm.internal.p.g((Object) item3, "includedSubdomains");
        kotlin.jvm.internal.p.g((Object) item4, "openedHolder");
        kotlin.jvm.internal.p.g((Object) item5, "subentity");
    }

    public HttpsExclusionsFragment$c(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, S2.a$a item, C5.a item2, String text, C5.a item3, C5.a item4, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item5, C5.b item6, C5.b item7) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a(item6, item7, item2, item3, item4, text, item, httpsExclusionsFragment, item5), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$b(text), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$c(item2, item3, item4, item5, item), false, 18, (kotlin.jvm.internal.h) null);
        this.o = httpsExclusionsFragment;
        this.g = item;
        this.h = item2;
        this.i = text;
        this.j = item3;
        this.k = item4;
        this.l = item5;
        this.m = item6;
        this.n = item7;
    }

    public final S2.a$a i() {
        return this.g;
    }

    public final C5.a j() {
        return this.h;
    }

    public final C5.a k() {
        return this.j;
    }

    public final C5.a l() {
        return this.k;
    }

    public final String m() {
        return this.i;
    }

    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e n() {
        return this.l;
    }

    public final void o() {
        C5.a item = this.k;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        if (flag) {
            C5.a item3 = this.k;
            Boolean item4 = Boolean.FALSE;
            item3.b((Object) item4);
            C5.b item5 = this.m;
            Object object2 = item5.a();
            t7.a item6 = (t7.a) object2;
            if (item6 == null) {
                return;
            }
            item6.invoke();
            return;
        }
    }

    public final void p(boolean flag) {
        C5.b item = this.n;
        Object object = item.a();
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        if (function1 == null) {
            return;
        }
        Boolean item2 = Boolean.valueOf(flag);
        function1.invoke((Object) item2);
    }
}
