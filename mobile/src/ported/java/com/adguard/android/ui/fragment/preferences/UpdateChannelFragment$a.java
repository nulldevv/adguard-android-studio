package com.adguard.android.ui.fragment.preferences;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$a extends N4.y {
    public final com.adguard.android.storage.UpdateChannel g;
    public final boolean h;
    public final com.adguard.android.ui.fragment.preferences.UpdateChannelFragment i;

    public UpdateChannelFragment$a(com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment, com.adguard.android.storage.UpdateChannel channel, boolean flag) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a$a(channel, flag, updateChannelFragment), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a$b(channel), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a$c(flag), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) channel, "channel");
        this.i = updateChannelFragment;
        this.g = channel;
        this.h = flag;
    }

    public final com.adguard.android.storage.UpdateChannel i() {
        return this.g;
    }

    public final boolean j() {
        return this.h;
    }
}
