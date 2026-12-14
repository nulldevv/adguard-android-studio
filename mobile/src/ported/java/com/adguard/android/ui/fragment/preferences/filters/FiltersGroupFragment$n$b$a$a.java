package com.adguard.android.ui.fragment.preferences.filters;
import e.l;
import D1.h;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$n$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;

    public FiltersGroupFragment$n$b$a$a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(1);
        this.e = filtersGroupFragment;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = l.f8;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        h item = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.y(filtersGroupFragment);
        String text = item.V("add_custom_filter_dialog");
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
