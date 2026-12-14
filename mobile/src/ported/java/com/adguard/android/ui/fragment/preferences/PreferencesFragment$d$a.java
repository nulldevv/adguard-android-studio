package com.adguard.android.ui.fragment.preferences;
import y3.c;
import t7.o;
import e7.E;
import e.f;
import e.b;
import W4.r;
import N4.e0$a;
import N4.P$b;

/** PreferencesFragment.kt */
public final class PreferencesFragment$d$a extends kotlin.jvm.internal.r implements o {
    public final String e;
    public final String i;

    public PreferencesFragment$d$a(String text, String text2) {
        super(3);
        this.e = text;
        this.i = text2;
    }

    public final void a(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.z9;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        String text = this.e;
        textView.setText((CharSequence) text);
        int value2 = f.m9;
        android.view.View view3 = view.findViewById(value2);
        String text2 = this.i;
        android.widget.TextView textView2 = (android.widget.TextView) view3;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value3 = b.E;
        int value4 = c.a(context, value3);
        textView2.setTextColor(value4);
        textView2.setText((CharSequence) text2);
        kotlin.jvm.internal.p.d((Object) textView2);
        if (text2 != null) {
            r.c((android.view.View) textView2);
            return;
        }
        r.b((android.view.View) textView2, false, 1, (Object) null);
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
