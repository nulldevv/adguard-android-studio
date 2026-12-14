package com.adguard.android.ui.fragment.https_ca_installation;
import y3.c;
import t7.o;
import t7.a;
import e7.t;
import e7.n;
import e7.E;
import e.f;
import e.b;
import N4.e0$a;
import N4.P$b;

/** HttpsInstallCAFragment.kt */
public final class HttpsInstallCAFragment$e$a extends kotlin.jvm.internal.r implements o {
    public final int e;
    public final int i;
    public final a j;

    public HttpsInstallCAFragment$e$a(int value, int value2, a item) {
        super(3);
        this.e = value;
        this.i = value2;
        this.j = item;
    }

    public final void a(e0$a item, android.view.View view, P$b assistant) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) assistant, "assistant");
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = this.e;
        int value2 = this.i;
        Integer integer = Integer.valueOf(value2);
        int value3 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("action_");
        stringBuilder.append(value3);
        String text = stringBuilder.toString();
        Object[] array = new Object[] {integer, text};
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 2);
            String text2 = context.getString(value, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text2, 63);
            int value4 = f.t9;
            android.view.View view2 = view.findViewById(value4);
            int value5 = this.i;
            a item2 = this.j;
            android.widget.TextView textView = (android.widget.TextView) view2;
            textView.setText((CharSequence) spanned);
            kotlin.jvm.internal.p.d((Object) textView);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("action_");
            stringBuilder2.append(value5);
            String text3 = stringBuilder2.toString();
            n item3 = t.a((Object) text3, (Object) item2);
            n[] array3 = new n[] {item3};
            j5.b item4 = new j5.b((android.view.View) textView, array3);
            textView.setMovementMethod((android.text.method.MovementMethod) item4);
            android.content.Context context2 = view.getContext();
            kotlin.jvm.internal.p.f((Object) context2, "getContext(...)");
            int value6 = b.I;
            int value7 = c.a(context2, value6);
            textView.setLinkTextColor(value7);
            return;
        }
        int value8 = f.t9;
        android.view.View view3 = view.findViewById(value8);
        int value9 = this.i;
        a item5 = this.j;
        android.widget.TextView textView2 = (android.widget.TextView) view3;
        textView2.setText((CharSequence) null);
        kotlin.jvm.internal.p.d((Object) textView2);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("action_");
        stringBuilder3.append(value9);
        String text4 = stringBuilder3.toString();
        n item6 = t.a((Object) text4, (Object) item5);
        n[] array4 = new n[] {item6};
        j5.b item7 = new j5.b((android.view.View) textView2, array4);
        textView2.setMovementMethod((android.text.method.MovementMethod) item7);
        android.content.Context context3 = view.getContext();
        kotlin.jvm.internal.p.f((Object) context3, "getContext(...)");
        int value10 = b.I;
        int value11 = c.a(context3, value10);
        textView2.setLinkTextColor(value11);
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
