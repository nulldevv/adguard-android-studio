package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI e;

    public HttpsExclusionsFragment$e$a$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI) {
        super(1);
        this.e = constructCTI;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI = this.e;
        if (constructCTI == null) {
            return;
        }
        constructCTI.setCheckedQuietly(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
