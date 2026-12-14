package com.adguard.android.ui.fragment;

/** UpdatesFragment.kt */
public final class UpdatesFragment$Y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.UpdatesFragment e;
    public final android.view.View i;

    public UpdatesFragment$Y(com.adguard.android.ui.fragment.UpdatesFragment updatesFragment, android.view.View view) {
        super(1);
        this.e = updatesFragment;
        this.i = view;
    }

    public final void a(i.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof i.a$b;
        if (!flag) {
            boolean flag2 = it instanceof i.a$c;
            if (!flag2) {
                boolean flag3 = it instanceof i.a$a;
                if (!flag3) {
                    return;
                }
                android.view.View view = this.i;
                boolean flag4 = view.isAttachedToWindow();
                if (!flag4) {
                    return;
                }
                com.adguard.android.ui.fragment.UpdatesFragment updatesFragment = this.e;
                b5.b item = com.adguard.android.ui.fragment.UpdatesFragment.L(updatesFragment);
                if (item == null) {
                    com.adguard.android.ui.fragment.UpdatesFragment updatesFragment2 = this.e;
                    com.adguard.android.ui.fragment.UpdatesFragment.Y(updatesFragment2, (b5.b) null);
                    com.adguard.android.ui.fragment.UpdatesFragment updatesFragment3 = this.e;
                    androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) updatesFragment3).getActivity();
                    if (fragmentActivity != null) {
                        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment4 = this.e;
                        I2.d0 item2 = com.adguard.android.ui.fragment.UpdatesFragment.U(updatesFragment4);
                        i.a$a item3 = (i.a$a) it;
                        android.net.Uri uri = item3.a();
                        item2.E((android.app.Activity) fragmentActivity, uri);
                        return;
                    }
                    return;
                }
                ((b5.c) item).a();
                com.adguard.android.ui.fragment.UpdatesFragment updatesFragment5 = this.e;
                com.adguard.android.ui.fragment.UpdatesFragment.Y(updatesFragment5, (b5.b) null);
                com.adguard.android.ui.fragment.UpdatesFragment updatesFragment6 = this.e;
                androidx.fragment.app.FragmentActivity fragmentActivity2 = ((androidx.fragment.app.Fragment) updatesFragment6).getActivity();
                if (fragmentActivity2 != null) {
                    com.adguard.android.ui.fragment.UpdatesFragment updatesFragment7 = this.e;
                    I2.d0 item4 = com.adguard.android.ui.fragment.UpdatesFragment.U(updatesFragment7);
                    i.a$a item5 = (i.a$a) it;
                    android.net.Uri uri2 = item5.a();
                    item4.E((android.app.Activity) fragmentActivity2, uri2);
                    return;
                }
                return;
            }
            com.adguard.android.ui.fragment.UpdatesFragment updatesFragment8 = this.e;
            b5.b item6 = com.adguard.android.ui.fragment.UpdatesFragment.L(updatesFragment8);
            if (item6 == null) {
                if (0 != 0) {
                    return;
                }
                com.adguard.android.ui.fragment.UpdatesFragment updatesFragment9 = this.e;
                i.a$c item7 = (i.a$c) it;
                int value = item7.a();
                android.view.View view2 = this.i;
                com.adguard.android.ui.fragment.UpdatesFragment.V(updatesFragment9, value, view2);
                return;
            }
            i.a$c item8 = (i.a$c) it;
            int value2 = item8.a();
            item6.f(value2);
            e7.E item9 = e7.E.a;
            if (item9 != null) {
                return;
            }
            com.adguard.android.ui.fragment.UpdatesFragment updatesFragment10 = this.e;
            i.a$c item10 = (i.a$c) it;
            int value3 = item10.a();
            android.view.View view3 = this.i;
            com.adguard.android.ui.fragment.UpdatesFragment.V(updatesFragment10, value3, view3);
            return;
        }
        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment11 = this.e;
        b5.b item11 = com.adguard.android.ui.fragment.UpdatesFragment.L(updatesFragment11);
        if (item11 == null) {
            com.adguard.android.ui.fragment.UpdatesFragment updatesFragment12 = this.e;
            com.adguard.android.ui.fragment.UpdatesFragment.Y(updatesFragment12, (b5.b) null);
            com.adguard.android.ui.fragment.UpdatesFragment updatesFragment13 = this.e;
            android.view.View view4 = this.i;
            i.a$b item12 = (i.a$b) it;
            i.a$b$a item13 = item12.a();
            com.adguard.android.ui.fragment.UpdatesFragment.f0(updatesFragment13, view4, item13);
            return;
        }
        ((b5.c) item11).a();
        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment14 = this.e;
        com.adguard.android.ui.fragment.UpdatesFragment.Y(updatesFragment14, (b5.b) null);
        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment15 = this.e;
        android.view.View view5 = this.i;
        i.a$b item14 = (i.a$b) it;
        i.a$b$a item15 = item14.a();
        com.adguard.android.ui.fragment.UpdatesFragment.f0(updatesFragment15, view5, item15);
    }

    public Object invoke(Object object) {
        i.a item = (i.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
