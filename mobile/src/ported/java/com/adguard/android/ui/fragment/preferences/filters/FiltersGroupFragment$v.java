package com.adguard.android.ui.fragment.preferences.filters;

/** FragmentViewModelLazy.kt */
public final class FiltersGroupFragment$v extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;

    public FiltersGroupFragment$v(t7.a item) {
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
