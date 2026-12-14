package com.adguard.android.ui.fragment.preferences;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$h extends kotlin.jvm.internal.a implements kotlin.jvm.functions.Function1 {
    public UpdateChannelFragment$h(Object object) {
        super(1, object, com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
    }

    public final void a(int value) {
        Object object = this.e;
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment = (com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) object;
        Z4.k.p((Z4.k) updateChannelFragment, value, (android.os.Bundle) null, 2, (Object) null);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        e7.E item = e7.E.a;
        return item;
    }
}
