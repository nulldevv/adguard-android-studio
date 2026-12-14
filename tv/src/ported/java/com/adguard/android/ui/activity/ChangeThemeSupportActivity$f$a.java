package com.adguard.android.ui.activity;

/** ChangeThemeSupportActivity.kt */
public final class ChangeThemeSupportActivity$f$a extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.ui.activity.ChangeThemeSupportActivity e;
    public final kotlin.jvm.functions.Function1 i;
    public final android.view.View j;

    public ChangeThemeSupportActivity$f$a(com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity, kotlin.jvm.functions.Function1 function1, android.view.View view) {
        super(0);
        this.e = changeThemeSupportActivity;
        this.i = function1;
        this.j = view;
    }

    public static void a(kotlin.jvm.functions.Function1 function1, android.view.View view) {
        com.adguard.android.ui.activity.ChangeThemeSupportActivity$f$a.b(function1, view);
    }

    public static final void b(kotlin.jvm.functions.Function1 function1, android.view.View view) {
        kotlin.jvm.internal.p.f((Object) function1, "$block");
        kotlin.jvm.internal.p.f((Object) view, "$this_doWhenViewDrawn");
        function1.invoke((Object) view);
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity = this.e;
        p2.e item = com.adguard.android.ui.activity.ChangeThemeSupportActivity.g(changeThemeSupportActivity);
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity2 = this.e;
        p2.M item2 = com.adguard.android.ui.activity.ChangeThemeSupportActivity.h(changeThemeSupportActivity2);
        p2.O item3 = item2.getBackground();
        Class type = S1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[1];
        array[0] = kClass;
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity3 = this.e;
        com.adguard.android.ui.activity.ChangeThemeSupportActivity$f$a$a item4 = new com.adguard.android.ui.activity.ChangeThemeSupportActivity$f$a$a(changeThemeSupportActivity3);
        p2.g.b(item, item3, 1000L, array, (String) null, false, false, (kotlin.jvm.functions.Function1) null, (B6.a) item4, 240, (Object) null);
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity4 = this.e;
        kotlin.jvm.functions.Function1 function1 = this.i;
        android.view.View view = this.j;
        C1.f item5 = new C1.f(function1, view);
        ((android.app.Activity) changeThemeSupportActivity4).runOnUiThread((Runnable) item5);
    }
}
