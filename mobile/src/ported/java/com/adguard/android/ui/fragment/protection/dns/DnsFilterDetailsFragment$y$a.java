package com.adguard.android.ui.fragment.protection.dns;
import p1.a;
import o1.b;
import e.l;

/** DnsFilterDetailsFragment.kt */
public final class DnsFilterDetailsFragment$y$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;

    public DnsFilterDetailsFragment$y$a(b item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = l.Gt;
        b item = this.e;
        a item2 = item.a();
        String text = item2.h();
        Object[] array = new Object[] {text};
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 1);
            String text2 = context.getString(value, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text2, 63);
            if (spanned != null) {
                return spanned;
            }
            return "";
        }
        if (0 != 0) {
            return null;
        }
        return "";
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
