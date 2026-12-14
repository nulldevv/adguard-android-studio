package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.AboutAppFragment */
public final class AboutAppFragment {
    /** Lo2/u; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object o;
    /** Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.P1.j) self).$init();
        o7 = api.o2.u.$allocate();
        o4 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$c) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o7;
        o1 = self;
        ((api.o2.u) o0).$init(o1, o2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).m = o7;
        o0 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$g) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$h) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$i) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.a.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$j) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$k) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;)LN4/Q; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) arg1).o;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;)Lo2/u; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) arg1).m;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;)Ljava/lang/String; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) arg1).K();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;)Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) arg1).p;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;ILandroid/os/Bundle;)V */
    public static void F(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;LN4/Q;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) arg1).o = arg2;
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) arg1).p = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;Ljava/lang/String;Ljava/lang/String;)V */
    public static void I(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) arg1).M(arg2, arg3);
        return;
    }

    /** J()Lz/e; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.AboutScreen;
        return o0;
    }

    /** K()Ljava/lang/String; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).p;
                    i1 = (o0 instanceof api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a ? 1 : 0);
                    o2 = "<b>";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a.class);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a) o0).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "</b>";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.com.adguard.corelibs.CoreLibs.getCoreLibsVersions();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b.class);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b) o0).b();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b) o0).a();
                    o4 = ((api.com.adguard.corelibs.CoreLibs$Versions) o1).core;
                    o5 = ((api.com.adguard.corelibs.CoreLibs$Versions) o1).contentScript;
                    o6 = ((api.com.adguard.corelibs.CoreLibs$Versions) o1).scriptletsLibrary;
                    o7 = ((api.com.adguard.corelibs.CoreLibs$Versions) o1).stealthScript;
                    o1 = ((api.com.adguard.corelibs.CoreLibs$Versions) o1).userScriptWrapper;
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o2);
                    ((api.java.lang.StringBuilder) o8).append(o3);
                    o2 = " (";
                    ((api.java.lang.StringBuilder) o8).append(o2);
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    o0 = ")</b><br><br>MultiKit v4.0.24<br>CoreLibs v";
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    ((api.java.lang.StringBuilder) o8).append(o4);
                    o0 = "<br>CoreLibs.ContentScript v";
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    o0 = "<br>CoreLibs.ScriptletsLibrary v";
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    ((api.java.lang.StringBuilder) o8).append(o6);
                    o0 = "<br>CoreLibs.StealthScript v";
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o0 = "<br>CoreLibs.UserScriptWrapper v";
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    ((api.java.lang.StringBuilder) o8).append(o1);
                    o0 = "<br>DnsLibs v2.10.2";
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o8).$toString();
                    block = 6; continue;
                case 4:
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return o0;
                case 7:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** L()LI2/a; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.a.class);
        return o0;
    }

    /** M(Ljava/lang/String;Ljava/lang/String;)V */
    public static void M(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).p;
                    i1 = (o0 instanceof api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b) o0).$init(arg1, arg2);
                    block = 4; continue;
                case 2:
                    iA2 = (o0 instanceof api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b ? 1 : 0);
                    if (iA2 == 0) { block = 12; continue; }
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a) o0).$init(arg1);
                case 4:
                    ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).p = o0;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    iA2 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    api.androidx.transition.TransitionManager.beginDelayedTransition(arg1);
                case 9:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).o;
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    ((api.N4.Q) arg1).a();
                case 11:
                    return;
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).J();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.Y;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).o = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.z9;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$d) o0).$init(self);
        i1 = 0;
        o1 = null;
        i2 = 1;
        i3 = 0;
        o3 = null;
        api.g.t.c(arg2, i1, o0, i2, o3);
        iA2 = api.e.f.m2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i1 = api.e.f.l2;
        o1 = api.java.lang.Integer.valueOf(i1);
        o1 = api.f7.q.e(o1);
        o1 = api.e7.t.a(o0, o1);
        o1 = api.f7.L.e(o1);
        i4 = api.e.f.V5;
        o4 = api.java.lang.Integer.valueOf(i4);
        i5 = api.e.f.z9;
        o5 = api.java.lang.Integer.valueOf(i5);
        o4 = new api.java.lang.Integer[] {(api.java.lang.Integer) o4, (api.java.lang.Integer) o5};
        o4 = api.f7.q.p(o4);
        o0 = api.e7.t.a(o0, o4);
        o0 = api.f7.L.e(o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg2).i(o1, o0);
        i0 = api.e.f.u7;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i1 = api.e.f.U7;
        arg1 = ((api.android.view.View) arg1).findViewById(i1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).L();
        o1 = ((api.I2.a) o1).g();
        o4 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o5 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o4, o5);
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$e) o5).$init(self, arg1, o0, arg2);
        arg1 = api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment$f) arg1).$init(o5);
        ((api.g5.l) o1).observe(o4, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).L();
        ((api.I2.p) arg1).f();
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutAppFragment) self).L();
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, o3, i2, o3);
        return;
    }
}
