package com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt */
public final class HttpsInstallCAFragment$a$a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public HttpsInstallCAFragment$a$a$b$a(String text) {
        super(1);
        this.e = text;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C3.a item = com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.C();
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to get system settings label (");
        stringBuilder.append(text);
        stringBuilder.append(")");
        String text2 = stringBuilder.toString();
        item.warn(text2, it);
    }
}
