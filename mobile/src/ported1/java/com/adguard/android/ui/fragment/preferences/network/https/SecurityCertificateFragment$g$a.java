package com.adguard.android.ui.fragment.preferences.network.https;
import t7.o;
import e7.E;
import e.f;
import N4.e0$a;
import N4.P$b;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$g$a extends kotlin.jvm.internal.r implements o {
    public final int e;
    public final int i;

    public SecurityCertificateFragment$g$a(int value, int value2) {
        super(3);
        this.e = value;
        this.i = value2;
    }

    public final void a(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.z9;
        android.view.View view2 = item.b(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView != null) {
            android.content.Context context = view.getContext();
            int value2 = this.e;
            String text = context.getString(value2);
            textView.setText((CharSequence) text);
            int value3 = f.m9;
            android.view.View view3 = item.b(value3);
            android.widget.TextView textView2 = (android.widget.TextView) view3;
            if (textView2 != null) {
                android.content.Context context2 = view.getContext();
                int value4 = this.i;
                String text2 = context2.getString(value4);
                textView2.setText((CharSequence) text2);
                return;
            }
            return;
        }
        int value5 = f.m9;
        android.view.View view4 = item.b(value5);
        android.widget.TextView textView3 = (android.widget.TextView) view4;
        if (textView3 != null) {
            android.content.Context context3 = view.getContext();
            int value6 = this.i;
            String text3 = context3.getString(value6);
            textView3.setText((CharSequence) text3);
            return;
        }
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
