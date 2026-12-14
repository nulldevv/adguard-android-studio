package lowered.com.adguard.android.ui.fragment.tv.protection;

/** com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment */
public final class TvProtectionFragment {
    /** Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$a; */
    public static Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView; */
    public Object j;
    /** Lm6/g; */
    public Object k;
    /** Ljava/util/ArrayList; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment.m = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G1.J) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$c) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).k = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).l = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;LF1/a;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) arg1).p(arg2);
        return;
    }

    /** o()Lp2/e; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.e.class);
        return o0;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).j;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.d0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).o();
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).l;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.e$a.b(o0, o1, i4, i2, o3);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.f1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    i0 = 3;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    api.com.adguard.mobile.multikit.common.ui.extension.f.c(self, i1, o2, i0, o2);
                    return;
                case 2:
                    arg2 = api.T3.g.a(arg2);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    api.com.adguard.mobile.multikit.common.ui.extension.f.c(self, i1, o2, i0, o2);
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).l;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).o();
                    o6 = api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$b) o6).$init(self);
                    o2 = api.F1.a.class;
                    o2 = api.kotlin.jvm.internal.G.b(o2);
                    i3 = 1;
                    i4 = 1;
                    i5 = 1;
                    o1 = ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
                    ((api.java.util.ArrayList) o0).add(o1);
                    i0 = api.e.e.C1;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView.class);
                    ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).j = arg1;
                    iA1 = api.e.g.C;
                    ((api.androidx.navigation.NavController) arg2).setGraph(iA1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).j;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).x(arg2);
                case 6:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    arg2 = "tv-add-dns-server";
                    iA1 = ((api.android.os.BaseBundle) arg1).getBoolean(arg2);
                    iA2 = 1;
                    if (iA1 != iA2) { block = 10; continue; }
                case 8:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).j;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    iA2 = api.e.e.O1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).A(iA2);
                case 10:
                    return;
            }
        }
    }

    /** p(LF1/a;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment) self).j;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = api.e.e.O1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).A(i0);
                case 2:
                    return;
            }
        }
    }
}
