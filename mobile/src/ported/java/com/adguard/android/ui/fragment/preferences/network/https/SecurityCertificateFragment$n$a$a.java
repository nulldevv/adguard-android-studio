package com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$n$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final android.content.Context e;
    public final J.f i;

    public SecurityCertificateFragment$n$a$a(android.content.Context context, J.f item) {
        super(0);
        this.e = context;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.content.Context context = this.e;
        J.f item = this.i;
        String text = item.a();
        android.widget.Toast toast = android.widget.Toast.makeText(context, (CharSequence) text, 0);
        toast.show();
    }
}
