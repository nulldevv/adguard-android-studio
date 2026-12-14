package com.adguard.android.ui.activity;

/** ChangeThemeSupportActivity.kt */
public final class ChangeThemeSupportActivity$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.activity.ChangeThemeSupportActivity i;

    public ChangeThemeSupportActivity$c(android.widget.ImageView imageView, com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity) {
        super(1);
        this.e = imageView;
        this.i = changeThemeSupportActivity;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        android.widget.ImageView imageView = this.e;
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity = this.i;
        com.adguard.android.ui.activity.ChangeThemeSupportActivity$c$a item = new com.adguard.android.ui.activity.ChangeThemeSupportActivity$c$a(changeThemeSupportActivity);
        h5.a.k((android.view.View) imageView, false, 600L, 0L, (t7.a) item, 10, (Object) null);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
