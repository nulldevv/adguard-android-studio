package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$f$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment e;
    public final android.view.View i;

    public RegionalListsFragment$f$a$a(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment, android.view.View view) {
        super(1);
        this.e = regionalListsFragment;
        this.i = view;
    }

    public final String a(java.util.List filtersLocales) {
        kotlin.jvm.internal.p.g((Object) filtersLocales, "filtersLocales");
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment = this.e;
        android.view.View view = this.i;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        return com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.C(regionalListsFragment, context, filtersLocales);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
