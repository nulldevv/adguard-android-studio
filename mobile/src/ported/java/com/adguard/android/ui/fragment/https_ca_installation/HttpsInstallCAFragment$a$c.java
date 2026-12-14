package com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt */
public final class HttpsInstallCAFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.I$a e;
    public final boolean i;

    public HttpsInstallCAFragment$a$c(I2.I$a item, boolean flag) {
        super(1);
        this.e = item;
        this.i = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a other) {
        kotlin.jvm.internal.p.g((Object) other, "other");
        I2.I$a item = com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a.j(other);
        I2.I$a item2 = this.e;
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        boolean flag = this.i;
        boolean flag2 = com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a.i(other);
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a item = (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
