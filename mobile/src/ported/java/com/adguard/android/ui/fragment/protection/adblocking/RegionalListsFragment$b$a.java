package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$b$a extends kotlin.jvm.internal.r implements t7.o {
    public final String e;
    public final C5.a i;
    public final X4.a j;
    public final kotlin.jvm.functions.Function1 k;

    public RegionalListsFragment$b$a(String text, C5.a item, X4.a item2, kotlin.jvm.functions.Function1 function1) {
        super(3);
        this.e = text;
        this.i = item;
        this.j = item2;
        this.k = function1;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        C5.a item3 = this.i;
        Object object = item3.a();
        Boolean item4 = (Boolean) object;
        boolean flag = item4.booleanValue();
        C5.a item5 = this.i;
        kotlin.jvm.functions.Function1 function1 = this.k;
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$a$a item6 = new com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$a$a(item5, function1);
        view.w(flag, (kotlin.jvm.functions.Function1) item6);
        String text2 = this.e;
        view.setSwitchTalkback(text2);
        X4.a item7 = this.j;
        X4.b.h((p5.m) view, item7);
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
