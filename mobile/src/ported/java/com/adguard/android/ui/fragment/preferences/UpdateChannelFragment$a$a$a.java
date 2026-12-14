package com.adguard.android.ui.fragment.preferences;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.UpdateChannelFragment e;
    public final com.adguard.android.storage.UpdateChannel i;

    public UpdateChannelFragment$a$a$a(com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment, com.adguard.android.storage.UpdateChannel updateChannel) {
        super(1);
        this.e = updateChannelFragment;
        this.i = updateChannel;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment = this.e;
        com.adguard.android.storage.UpdateChannel updateChannel = this.i;
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.D(updateChannelFragment, updateChannel);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
