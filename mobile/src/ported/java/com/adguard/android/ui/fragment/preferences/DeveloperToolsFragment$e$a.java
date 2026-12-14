package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$e$a extends kotlin.jvm.internal.r implements t7.o {
    public final int e;
    public final boolean i;
    public final kotlin.jvm.functions.Function1 j;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment k;

    public DeveloperToolsFragment$e$a(int value, boolean flag, kotlin.jvm.functions.Function1 function1, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(3);
        this.e = value;
        this.i = flag;
        this.j = function1;
        this.k = developerToolsFragment;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        view.setMiddleTitle(value);
        boolean flag = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.k;
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e$a$a item3 = new com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e$a$a(function1, developerToolsFragment);
        view.w(flag, (kotlin.jvm.functions.Function1) item3);
        int value2 = this.e;
        view.setSwitchTalkback(value2);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructITS, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
