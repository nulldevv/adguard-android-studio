package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final String i;
    public final boolean j;

    public SecurityCertificateFragment$a$c(int value, String text, boolean flag) {
        super(1);
        this.e = value;
        this.i = text;
        this.j = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        int value2 = it.k();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        String text = this.i;
        String text2 = it.j();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = this.j;
        boolean flag3 = it.i();
        if (flag2 != flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a item = (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
