package com.adguard.android.ui.fragment.preferences.filters;
import e.l;
import C5.b;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$m$d$a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment i;

    public FiltersGroupFragment$m$d$a$d(b item, com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(1);
        this.e = item;
        this.i = filtersGroupFragment;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$set");
        b item = this.e;
        Object object = item.a();
        CharSequence charSequence = (CharSequence) object;
        if (charSequence != null) {
            return charSequence;
        }
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.i;
        int value = l.b7;
        Object[] array = new Object[0];
        String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) filtersGroupFragment, value, array, (String) null, 4, (Object) null);
        return text;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
