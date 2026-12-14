package com.adguard.android.ui.fragment.preferences;

/** AppLanguageFragment.kt */
public final class AppLanguageFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppLanguageFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final android.view.View j;

    public AppLanguageFragment$d(com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment, androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view) {
        super(1);
        this.e = appLanguageFragment;
        this.i = recyclerView;
        this.j = view;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment, J2.a$a item) {
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment$d.c(appLanguageFragment, item);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment, J2.a$a item) {
        kotlin.jvm.internal.p.g((Object) appLanguageFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$configuration");
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) appLanguageFragment).getActivity();
        if (fragmentActivity != null) {
            com.adguard.android.storage.Theme theme = item.e();
            boolean flag = item.b();
            boolean flag2 = (flag ^ true);
            m3.e item2 = com.adguard.android.ui.fragment.preferences.AppLanguageFragment.C(appLanguageFragment);
            N1.e item3 = N1.e.SlideWithLine;
            N1.e[] array = new N1.e[] {item3};
            java.util.HashSet hashSet = f7.V.e((Object[]) array);
            com.adguard.android.ui.fragment.preferences.AppLanguageFragment$d$a item4 = new com.adguard.android.ui.fragment.preferences.AppLanguageFragment$d$a(appLanguageFragment);
            D2.c.b((android.app.Activity) fragmentActivity, theme, flag, theme, flag2, item2, hashSet, (t7.a) item4);
            return;
        }
    }

    public final void b(J2.a$a configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.preferences.AppLanguageFragment.B(appLanguageFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment2 = this.e;
            String text = configuration.c();
            com.adguard.android.ui.fragment.preferences.AppLanguageFragment.J(appLanguageFragment2, text);
            com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment3 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
            kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
            N4.Q item2 = com.adguard.android.ui.fragment.preferences.AppLanguageFragment.K(appLanguageFragment3, recyclerView, configuration);
            com.adguard.android.ui.fragment.preferences.AppLanguageFragment.I(appLanguageFragment3, item2);
            return;
        }
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment4 = this.e;
        android.view.View view = this.j;
        item.a();
        String text2 = com.adguard.android.ui.fragment.preferences.AppLanguageFragment.D(appLanguageFragment4);
        if (text2 == null) {
            String text3 = configuration.c();
            com.adguard.android.ui.fragment.preferences.AppLanguageFragment.J(appLanguageFragment4, text3);
            return;
        }
        String text4 = configuration.c();
        String text5 = com.adguard.android.ui.fragment.preferences.AppLanguageFragment.D(appLanguageFragment4);
        boolean flag = kotlin.jvm.internal.p.b((Object) text4, (Object) text5);
        if (flag) {
            String text6 = configuration.c();
            com.adguard.android.ui.fragment.preferences.AppLanguageFragment.J(appLanguageFragment4, text6);
            return;
        }
        W1.A item3 = new W1.A(appLanguageFragment4, configuration);
        view.postDelayed((Runnable) item3, 300L);
        String text7 = configuration.c();
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment.J(appLanguageFragment4, text7);
    }

    public Object invoke(Object object) {
        J2.a$a item = (J2.a$a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
