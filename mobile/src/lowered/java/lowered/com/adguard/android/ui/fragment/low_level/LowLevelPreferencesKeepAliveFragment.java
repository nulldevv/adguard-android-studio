package lowered.com.adguard.android.ui.fragment.low_level;

/** com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment */
public final class LowLevelPreferencesKeepAliveFragment {
    /** Le7/g; */
    public Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object n;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesKeepAliveFragment;)LY0/c; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) arg1).C();
        return arg1;
    }

    /** C()LY0/c; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Y0.c.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.G1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).n;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = api.N8.o.m(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).C();
                    ((api.Y0.c) o1).q7(i0);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).o;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = api.N8.o.m(o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).C();
                    ((api.Y0.c) o1).c7(i0);
                case 8:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.z9;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
        i0 = api.e.l.Ep;
        ((api.android.widget.TextView) arg2).setText(i0);
        iA2 = api.e.f.m9;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
        i0 = api.e.l.Cp;
        ((api.android.widget.TextView) arg2).setText(i0);
        iA2 = api.e.f.A6;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        i0 = api.e.l.Ep;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleTitle(i0);
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).C();
        i0 = ((api.Y0.c) o0).O();
        o1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$a) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).w(i0, o1);
        arg2 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$d.e;
        i0 = api.e.f.W5;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).C();
        i1 = ((api.Y0.c) o1).K0();
        o1 = api.java.lang.String.valueOf(i1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(o1);
        api.kotlin.jvm.internal.p.d(o0);
        o1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$b) o1).$init(arg2, o0);
        ((api.p5.c) o0).k(o1);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).n = o0;
        i0 = api.e.f.y9;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).C();
        i0 = ((api.Y0.c) o0).V();
        o0 = api.java.lang.String.valueOf(i0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setText(o0);
        api.kotlin.jvm.internal.p.d(arg1);
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$c) o0).$init(arg2, arg1);
        ((api.p5.c) arg1).k(o0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment) self).o = arg1;
        return;
    }
}
