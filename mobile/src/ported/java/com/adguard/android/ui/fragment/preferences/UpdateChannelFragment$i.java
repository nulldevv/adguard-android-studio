package com.adguard.android.ui.fragment.preferences;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.UpdateChannelFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;

    public UpdateChannelFragment$i(com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = updateChannelFragment;
        this.i = recyclerView;
    }

    public final void a(C5.b config) {
        kotlin.jvm.internal.p.g((Object) config, "config");
        Object object = config.a();
        I2.c0$a item = (I2.c0$a) object;
        if (item != null) {
            com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment = this.e;
            com.adguard.android.storage.UpdateChannel updateChannel = item.a();
            int value = o2.P0.c(updateChannel);
            Object[] array = new Object[0];
            String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) updateChannelFragment, value, array, (String) null, 4, (Object) null);
            boolean flag = item.b();
            if (!flag) {
                com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment2 = this.e;
                N4.Q item2 = com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.B(updateChannelFragment2);
                if (item2 == null) {
                    com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment3 = this.e;
                    androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
                    kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
                    N4.Q item3 = com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.F(updateChannelFragment3, recyclerView, config);
                    com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.E(updateChannelFragment3, item3);
                    return;
                }
                item2.a();
                return;
            }
            com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment4 = this.e;
            com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.G(updateChannelFragment4, text);
            com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment5 = this.e;
            I2.c0 item4 = com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.C(updateChannelFragment5);
            item4.h();
            com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment6 = this.e;
            N4.Q item5 = com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.B(updateChannelFragment6);
            if (item5 == null) {
                com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment7 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
                kotlin.jvm.internal.p.f((Object) recyclerView2, "$recyclerView");
                N4.Q item6 = com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.F(updateChannelFragment7, recyclerView2, config);
                com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.E(updateChannelFragment7, item6);
                return;
            }
            item5.a();
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
