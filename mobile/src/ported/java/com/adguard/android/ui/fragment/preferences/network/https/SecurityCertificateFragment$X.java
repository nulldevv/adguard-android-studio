package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$X extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment e;
    public final boolean i;
    public final kotlin.jvm.internal.D j;
    public final kotlin.jvm.internal.D k;
    public final androidx.fragment.app.FragmentActivity l;

    public SecurityCertificateFragment$X(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment, boolean flag, kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = securityCertificateFragment;
        this.i = flag;
        this.j = item;
        this.k = item2;
        this.l = fragmentActivity;
    }

    public final void a(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        int value3 = item.e();
        int value4 = item.e();
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment = this.e;
        boolean flag = this.i;
        kotlin.jvm.internal.D item2 = this.j;
        kotlin.jvm.internal.D item3 = this.k;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a item4 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a(securityCertificateFragment, value2, value3, flag, value4, item2, item3);
        item.a(value, "Remove CA from legacy root initial dialog", (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$b item5 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$b.e;
        item.a(value2, "Failed to remove CA", (kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$c item6 = com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$c.e;
        item.a(value4, "CA successfully removed", (kotlin.jvm.functions.Function1) item6);
        androidx.fragment.app.FragmentActivity fragmentActivity = this.l;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment securityCertificateFragment2 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d item7 = new com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d(fragmentActivity, securityCertificateFragment2);
        item.a(value3, "remove CA from user store", (kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
