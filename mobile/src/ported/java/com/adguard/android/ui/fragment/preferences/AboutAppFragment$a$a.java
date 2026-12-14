package com.adguard.android.ui.fragment.preferences;
import t7.o;
import e7.E;
import e.l;
import e.f;
import W1.b;
import W1.a;
import N4.e0$a;
import N4.P$b;

/** AboutAppFragment.kt */
public final class AboutAppFragment$a$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.preferences.AboutAppFragment e;
    public final String i;
    public final String j;

    public AboutAppFragment$a$a(com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment, String text, String text2) {
        super(3);
        this.e = aboutAppFragment;
        this.i = text;
        this.j = text2;
    }

    public static void a(android.view.View view, android.view.View view2) {
        com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$a.d(view, view2);
    }

    public static boolean b(com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment, String text, String text2, android.view.View view) {
        return com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$a.e(aboutAppFragment, text, text2, view);
    }

    public static final void d(android.view.View view, android.view.View view2) {
        kotlin.jvm.internal.p.g((Object) view, "$view");
        g5.a item = g5.a.a;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        kotlin.jvm.internal.p.d((Object) view2);
        android.widget.TextView textView = (android.widget.TextView) view2;
        CharSequence charSequence = textView.getText();
        g5.a.b(item, context, view2, charSequence, 0, 8, (Object) null);
    }

    public static final boolean e(com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment, String text, String text2, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) aboutAppFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) text, "$versionTitle");
        kotlin.jvm.internal.p.g((Object) text2, "$appVersionToUpdate");
        com.adguard.android.ui.fragment.preferences.AboutAppFragment.I(aboutAppFragment, text, text2);
        return true;
    }

    public final void c(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.m9;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView == null) {
            int value2 = f.y2;
            android.view.View view3 = view.findViewById(value2);
            android.widget.TextView textView2 = (android.widget.TextView) view3;
            if (textView2 != null) {
                com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment = this.e;
                android.content.Context context = ((androidx.fragment.app.Fragment) aboutAppFragment).getContext();
                if (context == null) {
                    textView2.setText((CharSequence) null);
                    return;
                }
                int value3 = l.Oy;
                java.util.Calendar calendar = java.util.Calendar.getInstance();
                int value4 = calendar.get(1);
                String text = String.valueOf(value4);
                Object[] array = new Object[] {text};
                if (value3 != 0) {
                    Object[] array2 = java.util.Arrays.copyOf(array, 1);
                    String text2 = context.getString(value3, array2);
                    android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text2, 63);
                    textView2.setText((CharSequence) spanned);
                    return;
                }
                textView2.setText((CharSequence) null);
                return;
            }
            return;
        }
        com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment2 = this.e;
        String text3 = this.i;
        String text4 = this.j;
        android.content.Context context2 = ((androidx.fragment.app.Fragment) aboutAppFragment2).getContext();
        if (context2 == null) {
            textView.setText((CharSequence) null);
            a item3 = new a(view);
            ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item3);
            b item4 = new b(aboutAppFragment2, text3, text4);
            ((android.view.View) textView).setOnLongClickListener((android.view.View.OnLongClickListener) item4);
            int value5 = f.y2;
            android.view.View view4 = view.findViewById(value5);
            android.widget.TextView textView3 = (android.widget.TextView) view4;
            if (textView3 != null) {
                com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment3 = this.e;
                android.content.Context context3 = ((androidx.fragment.app.Fragment) aboutAppFragment3).getContext();
                if (context3 == null) {
                    textView3.setText((CharSequence) null);
                    return;
                }
                int value6 = l.Oy;
                java.util.Calendar calendar2 = java.util.Calendar.getInstance();
                int value7 = calendar2.get(1);
                String text5 = String.valueOf(value7);
                Object[] array3 = new Object[] {text5};
                if (value6 != 0) {
                    Object[] array4 = java.util.Arrays.copyOf(array3, 1);
                    String text6 = context3.getString(value6, array4);
                    android.text.Spanned spanned2 = androidx.core.text.HtmlCompat.fromHtml(text6, 63);
                    textView3.setText((CharSequence) spanned2);
                    return;
                }
                textView3.setText((CharSequence) null);
                return;
            }
            return;
        }
        kotlin.jvm.internal.p.d((Object) context2);
        int value8 = l.Sy;
        String text7 = com.adguard.android.ui.fragment.preferences.AboutAppFragment.D(aboutAppFragment2);
        Object[] array5 = new Object[] {text7};
        if (value8 != 0) {
            Object[] array6 = java.util.Arrays.copyOf(array5, 1);
            String text8 = context2.getString(value8, array6);
            android.text.Spanned spanned3 = androidx.core.text.HtmlCompat.fromHtml(text8, 63);
            textView.setText((CharSequence) spanned3);
            a item5 = new a(view);
            ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item5);
            b item6 = new b(aboutAppFragment2, text3, text4);
            ((android.view.View) textView).setOnLongClickListener((android.view.View.OnLongClickListener) item6);
            int value9 = f.y2;
            android.view.View view5 = view.findViewById(value9);
            android.widget.TextView textView4 = (android.widget.TextView) view5;
            if (textView4 != null) {
                com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment4 = this.e;
                android.content.Context context4 = ((androidx.fragment.app.Fragment) aboutAppFragment4).getContext();
                if (context4 == null) {
                    textView4.setText((CharSequence) null);
                    return;
                }
                int value10 = l.Oy;
                java.util.Calendar calendar3 = java.util.Calendar.getInstance();
                int value11 = calendar3.get(1);
                String text9 = String.valueOf(value11);
                Object[] array7 = new Object[] {text9};
                if (value10 != 0) {
                    Object[] array8 = java.util.Arrays.copyOf(array7, 1);
                    String text10 = context4.getString(value10, array8);
                    android.text.Spanned spanned4 = androidx.core.text.HtmlCompat.fromHtml(text10, 63);
                    textView4.setText((CharSequence) spanned4);
                    return;
                }
                textView4.setText((CharSequence) null);
                return;
            }
            return;
        }
        textView.setText((CharSequence) null);
        a item7 = new a(view);
        ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item7);
        b item8 = new b(aboutAppFragment2, text3, text4);
        ((android.view.View) textView).setOnLongClickListener((android.view.View.OnLongClickListener) item8);
        int value12 = f.y2;
        android.view.View view6 = view.findViewById(value12);
        android.widget.TextView textView5 = (android.widget.TextView) view6;
        if (textView5 != null) {
            com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment5 = this.e;
            android.content.Context context5 = ((androidx.fragment.app.Fragment) aboutAppFragment5).getContext();
            if (context5 == null) {
                textView5.setText((CharSequence) null);
                return;
            }
            int value13 = l.Oy;
            java.util.Calendar calendar4 = java.util.Calendar.getInstance();
            int value14 = calendar4.get(1);
            String text11 = String.valueOf(value14);
            Object[] array9 = new Object[] {text11};
            if (value13 != 0) {
                Object[] array10 = java.util.Arrays.copyOf(array9, 1);
                String text12 = context5.getString(value13, array10);
                android.text.Spanned spanned5 = androidx.core.text.HtmlCompat.fromHtml(text12, 63);
                textView5.setText((CharSequence) spanned5);
                return;
            }
            textView5.setText((CharSequence) null);
            return;
        }
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.c(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
