package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$b extends N4.v {
    public final X4.a g;

    public FilterDetailsFragment$b(String homepageUrl, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b$a(homepageUrl, colorStrategy), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b$c(colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) homepageUrl, "homepageUrl");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.g = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b item) {
        return item.g;
    }
}
