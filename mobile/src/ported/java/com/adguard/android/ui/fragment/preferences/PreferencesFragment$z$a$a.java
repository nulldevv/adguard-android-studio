package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import i5.d;
import f7.V;
import e7.E;
import e.l;
import a5.h;
import a5.b;
import a1.a;
import W1.S0;
import W1.R0;
import I2.P$a;
import I2.P;
import D4.j;
import D4.e;
import C2.c;

/** PreferencesFragment.kt */
public final class PreferencesFragment$z$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;
    public final P$a i;
    public final androidx.fragment.app.FragmentActivity j;

    public PreferencesFragment$z$a$a(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, P$a item, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = preferencesFragment;
        this.i = item;
        this.j = fragmentActivity;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, P$a item, androidx.fragment.app.FragmentActivity fragmentActivity) {
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$z$a$a.e(preferencesFragment, item, fragmentActivity);
    }

    public static void b(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, P$a item, androidx.fragment.app.FragmentActivity fragmentActivity, y4.b item2, j item3) {
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$z$a$a.d(preferencesFragment, item, fragmentActivity, item2, item3);
    }

    public static final void d(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, P$a item, androidx.fragment.app.FragmentActivity fragmentActivity, y4.b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) preferencesFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$configuration");
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        c item3 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.z(preferencesFragment);
        item3.f((String) null);
        P item4 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.E(preferencesFragment);
        item4.M();
        android.view.View view = ((androidx.fragment.app.Fragment) preferencesFragment).getView();
        if (view == null) {
            ((y4.d) dialog).dismiss();
            android.view.View view2 = ((androidx.fragment.app.Fragment) preferencesFragment).getView();
            if (view2 == null) {
                return;
            }
            h item5 = new h(view2);
            int value = l.sr;
            b item6 = ((b) item5).r(value);
            h item7 = (h) item6;
            ((b) item7).y();
            return;
        }
        S0 item8 = new S0(preferencesFragment, item, fragmentActivity);
        view.postDelayed((Runnable) item8, 300L);
        ((y4.d) dialog).dismiss();
        android.view.View view3 = ((androidx.fragment.app.Fragment) preferencesFragment).getView();
        if (view3 == null) {
            return;
        }
        h item9 = new h(view3);
        int value2 = l.sr;
        b item10 = ((b) item9).r(value2);
        h item11 = (h) item10;
        ((b) item11).y();
    }

    public static final void e(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, P$a item, androidx.fragment.app.FragmentActivity fragmentActivity) {
        kotlin.jvm.internal.p.g((Object) preferencesFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$configuration");
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        boolean flag = ((androidx.fragment.app.Fragment) preferencesFragment).isAdded();
        if (flag) {
            a item2 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.D(preferencesFragment);
            com.adguard.android.storage.Theme theme = item2.e();
            a item3 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.D(preferencesFragment);
            boolean flag2 = item3.J3();
            com.adguard.android.storage.Theme theme2 = item.b();
            if (theme2 != theme) {
                a item4 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.D(preferencesFragment);
                com.adguard.android.storage.Theme theme3 = item4.e();
                com.adguard.android.storage.Theme theme4 = item.b();
                boolean flag3 = item.a();
                N1.e item5 = N1.e.SlideWithLine;
                N1.e[] array = new N1.e[] {item5};
                java.util.HashSet hashSet = V.e((Object[]) array);
                m3.e item6 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.y(preferencesFragment);
                D2.c.c((android.app.Activity) fragmentActivity, theme3, flag2, theme4, flag3, item6, hashSet, (t7.a) null, 64, (Object) null);
                return;
            }
            boolean flag4 = item.a();
            if (flag4 == flag2) {
                return;
            }
            a item7 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.D(preferencesFragment);
            com.adguard.android.storage.Theme theme5 = item7.e();
            com.adguard.android.storage.Theme theme6 = item.b();
            boolean flag5 = item.a();
            N1.e item8 = N1.e.SlideWithLine;
            N1.e[] array2 = new N1.e[] {item8};
            java.util.HashSet hashSet2 = V.e((Object[]) array2);
            m3.e item9 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.y(preferencesFragment);
            D2.c.c((android.app.Activity) fragmentActivity, theme5, flag2, theme6, flag5, item9, hashSet2, (t7.a) null, 64, (Object) null);
            return;
        }
    }

    public final void c(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.qr;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        P$a item3 = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
        R0 item4 = new R0(preferencesFragment, item3, fragmentActivity);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.c(item);
        E item2 = E.a;
        return item2;
    }
}
