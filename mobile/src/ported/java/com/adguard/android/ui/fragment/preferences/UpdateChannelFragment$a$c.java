package com.adguard.android.ui.fragment.preferences;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public UpdateChannelFragment$a$c(boolean flag) {
        super(1);
        this.e = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        boolean flag2 = it.j();
        if (flag != flag2) {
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
