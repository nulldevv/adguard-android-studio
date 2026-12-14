package com.adguard.android.ui.fragment.https_ca_installation;
import t7.o;
import e7.E;
import e.f;
import N4.e0$a;
import N4.P$b;

/** HttpsInstallCAFragment.kt */
public final class HttpsInstallCAFragment$d$a extends kotlin.jvm.internal.r implements o {
    public final CharSequence e;

    public HttpsInstallCAFragment$d$a(CharSequence charSequence) {
        super(3);
        this.e = charSequence;
    }

    public final void a(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.t9;
        android.view.View view2 = view.findViewById(value);
        CharSequence charSequence = this.e;
        android.widget.TextView textView = (android.widget.TextView) view2;
        textView.setText(charSequence);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.a(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
