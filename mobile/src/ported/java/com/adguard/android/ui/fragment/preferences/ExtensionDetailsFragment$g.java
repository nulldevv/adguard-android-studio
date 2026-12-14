package com.adguard.android.ui.fragment.preferences;

/** ExtensionDetailsFragment.kt */
public final class ExtensionDetailsFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment e;
    public final I2.u$a i;

    public ExtensionDetailsFragment$g(com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment, I2.u$a item) {
        super(1);
        this.e = extensionDetailsFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment = this.e;
        I2.u item = com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.G(extensionDetailsFragment);
        I2.u$a item2 = this.i;
        C.a item3 = item2.b();
        item.k(item3, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
