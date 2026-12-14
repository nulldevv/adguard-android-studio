package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment e;
    public final android.content.Context i;

    public RegionalListsFragment$e(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment, android.content.Context context) {
        super(1);
        this.e = regionalListsFragment;
        this.i = context;
    }

    public final String a(java.util.List filtersLocales) {
        kotlin.jvm.internal.p.g((Object) filtersLocales, "filtersLocales");
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment = this.e;
        android.content.Context context = this.i;
        kotlin.jvm.internal.p.f((Object) context, "$it");
        return com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.C(regionalListsFragment, context, filtersLocales);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
