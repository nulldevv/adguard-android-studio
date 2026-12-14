package com.adguard.android.ui.fragment;
import y4.d$b;
import y4.b;
import i5.d;
import g5.k;
import e7.E;
import e.l;
import P1.u0;
import I2.G$j;
import I2.G;
import D4.j;
import D4.e;
import D1.h;

/** HomeFragment.kt */
public final class HomeFragment$I$a$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final androidx.fragment.app.FragmentActivity i;

    public HomeFragment$I$a$b$b(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = homeFragment;
        this.i = fragmentActivity;
    }

    public static void a(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.fragment.app.FragmentActivity fragmentActivity, b item, j item2) {
        com.adguard.android.ui.fragment.HomeFragment$I$a$b$b.c(homeFragment, fragmentActivity, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.fragment.app.FragmentActivity fragmentActivity, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) homeFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        G item2 = com.adguard.android.ui.fragment.HomeFragment.K(homeFragment);
        G$j item3 = item2.a0();
        item3.j();
        k item4 = k.a;
        h item5 = com.adguard.android.ui.fragment.HomeFragment.D(homeFragment);
        String text = item5.a();
        k.F(item4, (android.content.Context) fragmentActivity, text, (android.view.View) null, false, 12, (Object) null);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        int value = l.OE;
        item2.h(value);
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        u0 item3 = new u0(homeFragment, fragmentActivity);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
