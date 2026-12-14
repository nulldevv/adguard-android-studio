package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$k extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ExtensionsFragment$k(Object object) {
        super(1, object, com.adguard.android.ui.fragment.preferences.ExtensionsFragment.class, "onExtensionRemovedEvent", "onExtensionRemovedEvent(Lcom/adguard/android/ui/viewmodel/ExtensionDetailsViewModel$ExtensionRemovedEvent;)V", 0);
    }

    public final void b(I2.u$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = (com.adguard.android.ui.fragment.preferences.ExtensionsFragment) object;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment.Q(extensionsFragment, p0);
    }

    public Object invoke(Object object) {
        I2.u$b item = (I2.u$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
