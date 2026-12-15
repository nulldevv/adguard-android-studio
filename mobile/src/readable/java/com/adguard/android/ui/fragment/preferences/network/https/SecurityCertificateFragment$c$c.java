package com.adguard.android.ui.fragment.preferences.network.https;

import S2.i$d;
import S2.i$d$b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** SecurityCertificateFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"},
    d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$c;)Ljava/lang/Boolean;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class SecurityCertificateFragment$c$c extends r implements Function1 {
    public final i$d e;

    public SecurityCertificateFragment$c$c(i$d value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(SecurityCertificateFragment$c it) {
        p.g(it, "it");
        i$d value = this.e;
        boolean flag = value instanceof i$d$b;
        Boolean value2 = null;
        i$d$b value3;
        if (flag) {
            value3 = (i$d$b)value;
        } else {
            value3 = null;
        }

        Boolean value4;
        if (value3 != null) {
            value4 = value3.e();
        } else {
            value4 = null;
        }

        i$d value5 = it.i();
        i$d$b value6;
        if (value5 instanceof i$d$b) {
            value6 = (i$d$b)value5;
        } else {
            value6 = null;
        }

        if (value6 != null) {
            value2 = value6.e();
        }

        return p.b(value4, value2);
    }

    public Object invoke(Object value) {
        return this.a((SecurityCertificateFragment$c)value);
    }
}
