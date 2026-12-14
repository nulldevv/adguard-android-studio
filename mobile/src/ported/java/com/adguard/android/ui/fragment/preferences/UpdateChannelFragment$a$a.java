package com.adguard.android.ui.fragment.preferences;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$a$a extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.storage.UpdateChannel e;
    public final boolean i;
    public final com.adguard.android.ui.fragment.preferences.UpdateChannelFragment j;

    public UpdateChannelFragment$a$a(com.adguard.android.storage.UpdateChannel updateChannel, boolean flag, com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment) {
        super(3);
        this.e = updateChannel;
        this.i = flag;
        this.j = updateChannelFragment;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.storage.UpdateChannel updateChannel = this.e;
        int value = o2.P0.c(updateChannel);
        view.setMiddleTitle(value);
        com.adguard.android.storage.UpdateChannel updateChannel2 = this.e;
        int value2 = o2.P0.b(updateChannel2);
        view.setMiddleSummary(value2);
        view.setCompoundButtonTalkback(value);
        boolean flag = this.i;
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment = this.j;
        com.adguard.android.storage.UpdateChannel updateChannel3 = this.e;
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a$a$a item3 = new com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a$a$a(updateChannelFragment, updateChannel3);
        view.v(flag, (kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructRTI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
