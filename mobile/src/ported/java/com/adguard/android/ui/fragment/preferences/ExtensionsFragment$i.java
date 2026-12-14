package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment e;
    public final I2.u$b i;

    public ExtensionsFragment$i(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, I2.u$b item) {
        super(1);
        this.e = extensionsFragment;
        this.i = item;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.e;
        I2.w item = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(extensionsFragment);
        I2.u$b item2 = this.i;
        C.a item3 = item2.a();
        I2.u$b item4 = this.i;
        int value = item4.b();
        item.t(item3, value);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment2 = this.e;
        I2.w item5 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(extensionsFragment2);
        ((I2.p) item5).f();
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
