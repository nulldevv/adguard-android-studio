package com.adguard.android.ui.fragment;
import e.l;

/** HomeFragment.kt */
public final class HomeFragment$E$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.HomeFragment$E$a$a e;

    static {
        com.adguard.android.ui.fragment.HomeFragment$E$a$a item = new com.adguard.android.ui.fragment.HomeFragment$E$a$a();
        e = item;
    }

    public HomeFragment$E$a$a() {
        super(1);
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = l.Nb;
        Object[] array = new Object[0];
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 0);
            String text = context.getString(value, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text, 63);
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
