package com.adguard.android.ui.fragment.statistics;

/** FragmentViewModelLazy.kt */
public final class AllApplicationsStatisticsFragment$l extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;

    public AllApplicationsStatisticsFragment$l(t7.a item) {
        super(0);
        this.e = item;
    }

    public final androidx.lifecycle.ViewModelStoreOwner invokeTyped() {
        t7.a item = this.e;
        Object object = item.invoke();
        return (androidx.lifecycle.ViewModelStoreOwner) object;
    }

    public Object invoke() {
        androidx.lifecycle.ViewModelStoreOwner viewModelStoreOwner = this.invokeTyped();
        return viewModelStoreOwner;
    }
}
