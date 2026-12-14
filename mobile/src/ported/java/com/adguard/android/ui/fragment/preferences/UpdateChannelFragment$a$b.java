package com.adguard.android.ui.fragment.preferences;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.UpdateChannel e;

    public UpdateChannelFragment$a$b(com.adguard.android.storage.UpdateChannel updateChannel) {
        super(1);
        this.e = updateChannel;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.storage.UpdateChannel updateChannel = this.e;
        com.adguard.android.storage.UpdateChannel updateChannel2 = it.i();
        if (updateChannel != updateChannel2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a item = (com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
