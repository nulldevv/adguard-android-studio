package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$e$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final C5.b i;

    public HttpsExclusionsFragment$e$a$b(C5.a item, C5.b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(boolean flag) {
        C5.a item = this.e;
        Boolean item2 = Boolean.valueOf(flag);
        item.b((Object) item2);
        C5.b item3 = this.i;
        Object object = item3.a();
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c item4 = (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c) object;
        if (item4 == null) {
            return;
        }
        item4.p(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
