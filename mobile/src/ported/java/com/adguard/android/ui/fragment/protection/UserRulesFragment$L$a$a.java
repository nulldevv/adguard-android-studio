package com.adguard.android.ui.fragment.protection;
import e.l;

/** UserRulesFragment.kt */
public final class UserRulesFragment$L$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public UserRulesFragment$L$a$a(String text) {
        super(1);
        this.e = text;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = l.Q0;
        String text = this.e;
        Object[] array = new Object[] {text};
        if (value != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 1);
            String text2 = context.getString(value, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text2, 63);
            if (spanned == null) {
                return "";
            }
            android.text.SpannableString spannableString = com.adguard.android.extension.CharSequenceExtensionsKt.a((CharSequence) spanned);
            if (spannableString == null) {
                return "";
            }
            return spannableString;
        }
        if (0 == 0) {
            return "";
        }
        android.text.SpannableString spannableString2 = com.adguard.android.extension.CharSequenceExtensionsKt.a((CharSequence) null);
        if (spannableString2 == null) {
            return "";
        }
        return spannableString2;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
