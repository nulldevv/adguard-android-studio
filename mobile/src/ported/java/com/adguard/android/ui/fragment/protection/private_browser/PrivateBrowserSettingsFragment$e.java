package com.adguard.android.ui.fragment.protection.private_browser;

/** FragmentViewModelLazy.kt */
public final class PrivateBrowserSettingsFragment$e extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;

    public PrivateBrowserSettingsFragment$e(t7.a item) {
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
