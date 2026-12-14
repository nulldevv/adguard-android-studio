package com.adguard.android.ui.fragment.preferences.network.https;
import t7.o;
import e7.E;
import e.f;
import Z1.y;
import W4.r;
import N4.e0$a;
import N4.P$b;

/** SecurityCertificateFragment.kt */
public final class SecurityCertificateFragment$e$a extends kotlin.jvm.internal.r implements o {
    public final int e;
    public final int i;
    public final int j;
    public final kotlin.jvm.functions.Function1 k;

    public SecurityCertificateFragment$e$a(int value, int value2, int value3, kotlin.jvm.functions.Function1 function1) {
        super(3);
        this.e = value;
        this.i = value2;
        this.j = value3;
        this.k = function1;
    }

    public static void a(kotlin.jvm.functions.Function1 function1, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$a.c(function1, view);
    }

    public static final void c(kotlin.jvm.functions.Function1 function1, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) function1, "$onButtonClick");
        kotlin.jvm.internal.p.d((Object) view);
        function1.invoke((Object) view);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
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
                kotlin.jvm.internal.p.f((Object) context2, "getContext(...)");
                int value4 = this.i;
                Object[] array = new Object[0];
                if (value4 != 0) {
                    Object[] array2 = java.util.Arrays.copyOf(array, 0);
                    String text2 = context2.getString(value4, array2);
                    android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text2, 63);
                    textView2.setText((CharSequence) spanned);
                    int value5 = f.l7;
                    android.view.View view4 = item.b(value5);
                    android.widget.Button button = (android.widget.Button) view4;
                    if (button == null) {
                        return;
                    }
                    int value6 = this.j;
                    kotlin.jvm.functions.Function1 function1 = this.k;
                    android.content.Context context3 = ((android.view.View) button).getContext();
                    String text3 = context3.getString(value6);
                    ((android.widget.TextView) button).setText((CharSequence) text3);
                    y item3 = new y(function1);
                    ((android.view.View) button).setOnClickListener((android.view.View.OnClickListener) item3);
                    r.c((android.view.View) button);
                    return;
                }
                textView2.setText((CharSequence) null);
                int value7 = f.l7;
                android.view.View view5 = item.b(value7);
                android.widget.Button button2 = (android.widget.Button) view5;
                if (button2 == null) {
                    return;
                }
                int value8 = this.j;
                kotlin.jvm.functions.Function1 function12 = this.k;
                android.content.Context context4 = ((android.view.View) button2).getContext();
                String text4 = context4.getString(value8);
                ((android.widget.TextView) button2).setText((CharSequence) text4);
                y item4 = new y(function12);
                ((android.view.View) button2).setOnClickListener((android.view.View.OnClickListener) item4);
                r.c((android.view.View) button2);
                return;
            }
            int value9 = f.l7;
            android.view.View view6 = item.b(value9);
            android.widget.Button button3 = (android.widget.Button) view6;
            if (button3 == null) {
                return;
            }
            int value10 = this.j;
            kotlin.jvm.functions.Function1 function13 = this.k;
            android.content.Context context5 = ((android.view.View) button3).getContext();
            String text5 = context5.getString(value10);
            ((android.widget.TextView) button3).setText((CharSequence) text5);
            y item5 = new y(function13);
            ((android.view.View) button3).setOnClickListener((android.view.View.OnClickListener) item5);
            r.c((android.view.View) button3);
            return;
        }
        int value11 = f.m9;
        android.view.View view7 = item.b(value11);
        android.widget.TextView textView3 = (android.widget.TextView) view7;
        if (textView3 != null) {
            android.content.Context context6 = view.getContext();
            kotlin.jvm.internal.p.f((Object) context6, "getContext(...)");
            int value12 = this.i;
            Object[] array3 = new Object[0];
            if (value12 != 0) {
                Object[] array4 = java.util.Arrays.copyOf(array3, 0);
                String text6 = context6.getString(value12, array4);
                android.text.Spanned spanned2 = androidx.core.text.HtmlCompat.fromHtml(text6, 63);
                textView3.setText((CharSequence) spanned2);
                int value13 = f.l7;
                android.view.View view8 = item.b(value13);
                android.widget.Button button4 = (android.widget.Button) view8;
                if (button4 == null) {
                    return;
                }
                int value14 = this.j;
                kotlin.jvm.functions.Function1 function14 = this.k;
                android.content.Context context7 = ((android.view.View) button4).getContext();
                String text7 = context7.getString(value14);
                ((android.widget.TextView) button4).setText((CharSequence) text7);
                y item6 = new y(function14);
                ((android.view.View) button4).setOnClickListener((android.view.View.OnClickListener) item6);
                r.c((android.view.View) button4);
                return;
            }
            textView3.setText((CharSequence) null);
            int value15 = f.l7;
            android.view.View view9 = item.b(value15);
            android.widget.Button button5 = (android.widget.Button) view9;
            if (button5 == null) {
                return;
            }
            int value16 = this.j;
            kotlin.jvm.functions.Function1 function15 = this.k;
            android.content.Context context8 = ((android.view.View) button5).getContext();
            String text8 = context8.getString(value16);
            ((android.widget.TextView) button5).setText((CharSequence) text8);
            y item7 = new y(function15);
            ((android.view.View) button5).setOnClickListener((android.view.View.OnClickListener) item7);
            r.c((android.view.View) button5);
            return;
        }
        int value17 = f.l7;
        android.view.View view10 = item.b(value17);
        android.widget.Button button6 = (android.widget.Button) view10;
        if (button6 == null) {
            return;
        }
        int value18 = this.j;
        kotlin.jvm.functions.Function1 function16 = this.k;
        android.content.Context context9 = ((android.view.View) button6).getContext();
        String text9 = context9.getString(value18);
        ((android.widget.TextView) button6).setText((CharSequence) text9);
        y item8 = new y(function16);
        ((android.view.View) button6).setOnClickListener((android.view.View.OnClickListener) item8);
        r.c((android.view.View) button6);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.b(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
