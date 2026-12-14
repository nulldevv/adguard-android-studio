package com.adguard.android.ui.fragment;
import e7.E;
import e.l;

/** HomeFragment.kt */
public final class HomeFragment$i$t$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment$i e;
    public final android.view.View i;
    public final String j;

    public HomeFragment$i$t$a(com.adguard.android.ui.fragment.HomeFragment$i item, android.view.View view, String text) {
        super(1);
        this.e = item;
        this.i = view;
        this.j = text;
    }

    public final void a(String remaining) {
        kotlin.jvm.internal.p.g((Object) remaining, "remaining");
        com.adguard.android.ui.fragment.HomeFragment$i item = this.e;
        android.widget.TextView textView = com.adguard.android.ui.fragment.HomeFragment$i.g(item);
        android.view.View view = this.i;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = l.tc;
        String text = this.j;
        Object[] array = new Object[] {text, remaining};
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 2);
            String text2 = context.getString(value, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text2, 63);
            textView.setText((CharSequence) spanned);
            return;
        }
        textView.setText((CharSequence) null);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        E item = E.a;
        return item;
    }
}
