package com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$b$a$b extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI e;
    public final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment i;

    public FilterRequestsFragment$b$a$b(com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI, com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment) {
        super(0);
        this.e = constructHTI;
        this.i = filterRequestsFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI constructHTI = this.e;
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment filterRequestsFragment = this.i;
        V2.k item = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.L(filterRequestsFragment);
        V2.o item2 = item.o();
        com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c item3 = com.adguard.android.ui.fragment.statistics.FilterRequestsFragment.Q(filterRequestsFragment, item2);
        constructHTI.setStateQuietly(item3);
    }
}
