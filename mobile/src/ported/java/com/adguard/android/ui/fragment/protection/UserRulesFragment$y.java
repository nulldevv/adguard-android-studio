package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public UserRulesFragment$y(int value) {
        super(1);
        this.e = value;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = this.e;
        Object[] array = new Object[] {"showSupportScreen"};
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 1);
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
