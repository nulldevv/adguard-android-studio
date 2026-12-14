package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$L extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment e;
    public final android.view.View i;

    public SecurityCertificateFragment$L(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, android.view.View view) {
        super(1);
        this.e = securityCertificateFragment;
        this.i = view;
    }

    public final void a(C5.b holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        Object object = holder.a();
        S2.i$d item = (S2.i$d) object;
        if (item != null) {
            com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.e;
            android.view.View view = this.i;
            com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.m0(securityCertificateFragment, view, item);
            h5.a item2 = h5.a.a;
            com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment2 = this.e;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.U(securityCertificateFragment2);
            if (animationView != null) {
                com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment3 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.W(securityCertificateFragment3);
                if (recyclerView != null) {
                    h5.a.p(item2, (android.view.View) animationView, (android.view.View) recyclerView, (t7.a) null, 4, (Object) null);
                    com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment4 = this.e;
                    N4.Q item3 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.V(securityCertificateFragment4);
                    if (item3 == null) {
                        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment5 = this.e;
                        N4.Q item4 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.k0(securityCertificateFragment5, holder);
                        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.i0(securityCertificateFragment5, item4);
                        return;
                    }
                    item3.a();
                    return;
                }
                kotlin.jvm.internal.p.x("recyclerView");
                h5.a.p(item2, (android.view.View) animationView, (android.view.View) null, (t7.a) null, 4, (Object) null);
                com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment6 = this.e;
                N4.Q item5 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.V(securityCertificateFragment6);
                if (item5 == null) {
                    com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment7 = this.e;
                    N4.Q item6 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.k0(securityCertificateFragment7, holder);
                    com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.i0(securityCertificateFragment7, item6);
                    return;
                }
                item5.a();
                return;
            }
            kotlin.jvm.internal.p.x("preloader");
            com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment8 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.W(securityCertificateFragment8);
            if (recyclerView2 != null) {
                h5.a.p(item2, (android.view.View) null, (android.view.View) recyclerView2, (t7.a) null, 4, (Object) null);
                com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment9 = this.e;
                N4.Q item7 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.V(securityCertificateFragment9);
                if (item7 == null) {
                    com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment10 = this.e;
                    N4.Q item8 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.k0(securityCertificateFragment10, holder);
                    com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.i0(securityCertificateFragment10, item8);
                    return;
                }
                item7.a();
                return;
            }
            kotlin.jvm.internal.p.x("recyclerView");
            h5.a.p(item2, (android.view.View) null, (android.view.View) null, (t7.a) null, 4, (Object) null);
            com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment11 = this.e;
            N4.Q item9 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.V(securityCertificateFragment11);
            if (item9 == null) {
                com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment12 = this.e;
                N4.Q item10 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.k0(securityCertificateFragment12, holder);
                com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.i0(securityCertificateFragment12, item10);
                return;
            }
            item9.a();
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
