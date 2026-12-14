package com.adguard.android.ui.fragment.protection.adblocking;
import y3.k;
import e.l;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment e;
    public final android.content.Context i;

    public RegionalListsFragment$d(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment, android.content.Context context) {
        super(1);
        this.e = regionalListsFragment;
        this.i = context;
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment = this.e;
        android.content.Context context = this.i;
        int value = l.k0;
        int value2 = k.f(context, "ad_blocking_regional_lists_locale", it, value);
        Object[] array = new Object[0];
        String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) regionalListsFragment, value2, array, (String) null, 4, (Object) null);
        return text;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        CharSequence charSequence = this.a(text);
        return charSequence;
    }
}
