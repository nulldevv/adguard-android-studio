package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment e;
    public final android.widget.ImageView i;

    public ExtensionsFragment$l$a(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = extensionsFragment;
        this.i = imageView;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.e;
        I2.w item = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(extensionsFragment);
        item.u(flag);
        android.widget.ImageView imageView = this.i;
        if (imageView == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment2 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment.S(extensionsFragment2, imageView, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
