package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$d$a extends kotlin.jvm.internal.r implements t7.o {
    public final int e;
    public final boolean i;
    public final kotlin.jvm.functions.Function2 j;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment k;
    public final t7.a l;

    public DeveloperToolsFragment$d$a(int value, boolean flag, kotlin.jvm.functions.Function2 function2, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment, t7.a item) {
        super(3);
        this.e = value;
        this.i = flag;
        this.j = function2;
        this.k = developerToolsFragment;
        this.l = item;
    }

    public static void a(t7.a item, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d$a.c(item, view);
    }

    private static final void c(t7.a item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) item, "$payload");
        item.invoke();
    }

    public final void b(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        view.setMiddleTitle(value);
        boolean flag = this.i;
        kotlin.jvm.functions.Function2 function2 = this.j;
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.k;
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d$a$a item3 = new com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d$a$a(function2, view, developerToolsFragment);
        view.u(flag, (kotlin.jvm.functions.Function1) item3);
        int value2 = this.e;
        view.setSwitchTalkback(value2);
        t7.a item4 = this.l;
        W1.l0 item5 = new W1.l0(item4);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item5);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.b(item, constructITDS, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
