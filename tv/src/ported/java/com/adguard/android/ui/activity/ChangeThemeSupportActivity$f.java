package com.adguard.android.ui.activity;

/** ChangeThemeSupportActivity.kt */
public final class ChangeThemeSupportActivity$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.activity.ChangeThemeSupportActivity e;
    public final kotlin.jvm.functions.Function1 i;
    public final android.view.View j;

    public ChangeThemeSupportActivity$f(com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity, kotlin.jvm.functions.Function1 function1, android.view.View view) {
        super(1);
        this.e = changeThemeSupportActivity;
        this.i = function1;
        this.j = view;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity = this.e;
        p2.M item = com.adguard.android.ui.activity.ChangeThemeSupportActivity.h(changeThemeSupportActivity);
        p2.O item2 = item.getBackground();
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity2 = this.e;
        kotlin.jvm.functions.Function1 function1 = this.i;
        android.view.View view = this.j;
        com.adguard.android.ui.activity.ChangeThemeSupportActivity$f$a item3 = new com.adguard.android.ui.activity.ChangeThemeSupportActivity$f$a(changeThemeSupportActivity2, function1, view);
        item2.a((B6.a) item3);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        m6.E item = m6.E.a;
        return item;
    }
}
