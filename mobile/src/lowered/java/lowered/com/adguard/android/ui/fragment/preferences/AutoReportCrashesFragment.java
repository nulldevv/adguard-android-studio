package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment */
public final class AutoReportCrashesFragment {
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$b) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).m = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$c) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;)La1/a; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) arg1).F();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Z)V */
    public static void C(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) arg1).G(arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;Landroid/widget/ImageView;Z)V */
    public static void D(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) arg1).H(arg2, arg3);
        return;
    }

    /** E()LD1/h; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.h.class);
        return o0;
    }

    /** F()La1/a; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.a.class);
        return o0;
    }

    /** G(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Z)V */
    public static void G(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.e.e.q0;
                    api.p5.l$a.a(arg1, arg2, i2, i1, o0);
                    block = 3; continue;
                case 2:
                    arg2 = api.e.e.r0;
                    api.p5.l$a.a(arg1, arg2, i2, i1, o0);
                case 3:
                    return;
            }
        }
    }

    /** H(Landroid/widget/ImageView;Z)V */
    public static void H(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.e.e.s0;
                    ((api.android.widget.ImageView) arg1).setImageResource(arg2);
                    block = 3; continue;
                case 2:
                    arg2 = api.e.e.t0;
                    ((api.android.widget.ImageView) arg1).setImageResource(arg2);
                case 3:
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.u1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.f.V5;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    i0 = api.e.f.A6;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).F();
                    i1 = ((api.a1.a) o1).f();
                    api.kotlin.jvm.internal.p.d(arg2);
                    ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).H(arg2, i1);
                    api.kotlin.jvm.internal.p.d(o0);
                    ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).G(o0, i1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$a) o2).$init(self, arg2, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).w(i1, o2);
                    iA2 = api.e.f.D6;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.d(arg2);
                    i1 = api.e.l.lj;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment) self).E();
                    o3 = "auto_report_crashes";
                    o2 = ((api.D1.h) o2).m(o3);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    arg2 = o0;
                    block = 4; continue;
                case 3:
                    i3 = 1;
                    o2 = api.java.util.Arrays.copyOf(o2, i3);
                    arg2 = ((api.android.content.Context) arg2).getString(i1, o2);
                    i1 = 63;
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i1);
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    o0 = api.com.adguard.android.extension.CharSequenceExtensionsKt.a(arg2);
                case 6:
                    ((api.android.widget.TextView) arg1).setText(o0);
                    arg2 = api.android.text.method.LinkMovementMethod.getInstance();
                    ((api.android.widget.TextView) arg1).setMovementMethod(arg2);
                    return;
            }
        }
    }
}
