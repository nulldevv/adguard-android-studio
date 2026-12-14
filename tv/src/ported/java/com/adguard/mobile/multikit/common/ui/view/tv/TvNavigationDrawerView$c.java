package com.adguard.mobile.multikit.common.ui.view.tv;

/** TvNavigationDrawerView.kt */
public final class TvNavigationDrawerView$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final s4.f e;
    public final androidx.drawerlayout.widget.DrawerLayout i;

    public TvNavigationDrawerView$c(s4.f item, androidx.drawerlayout.widget.DrawerLayout drawerLayout) {
        super(1);
        this.e = item;
        this.i = drawerLayout;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        s4.f item = this.e;
        kotlin.jvm.functions.Function1 function1 = item.c();
        function1.invoke((Object) it);
        androidx.drawerlayout.widget.DrawerLayout drawerLayout = this.i;
        if (drawerLayout == null) {
            return;
        }
        drawerLayout.closeDrawer(0x800003);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        m6.E item = m6.E.a;
        return item;
    }
}
