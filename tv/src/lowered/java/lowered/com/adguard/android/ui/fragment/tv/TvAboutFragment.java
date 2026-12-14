package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvAboutFragment */
public final class TvAboutFragment {
    /** Lm6/g; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G1.J) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvAboutFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment$b) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).j = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/TvAboutFragment;Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvAboutFragment.s(arg1, arg2, arg3);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/TvAboutFragment;Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$b;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvAboutFragment.u(arg1, arg2, arg3);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvAboutFragment;Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$strategy";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.p.e(o3, arg1);
                    i4 = api.e.g.c;
                    o6 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o6).$init();
                    arg1 = "show_strategy";
                    ((api.android.os.Bundle) o6).putSerializable(arg1, arg2);
                    arg1 = api.m6.E.a;
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    o1 = "TV about fragment";
                    i5 = 0;
                    o5 = null;
                    o7 = arg3;
                    api.G3.d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                    return;
            }
        }
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvAboutFragment;Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$b;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$strategy";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.p.e(o3, arg1);
                    i4 = api.e.g.d;
                    o6 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o6).$init();
                    arg1 = "show_strategy";
                    ((api.android.os.Bundle) o6).putSerializable(arg1, arg2);
                    arg1 = api.m6.E.a;
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    o1 = "TV about QR code fragment";
                    i5 = 0;
                    o5 = null;
                    o7 = arg3;
                    api.G3.d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).k;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.E;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.e.z1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).p();
        ((api.android.widget.TextView) arg2).setText(o0);
        iA2 = api.e.e.d1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        api.kotlin.jvm.internal.p.c(arg2);
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.PrivacyPolicy;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).r(arg2, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).k = arg2;
        iA2 = api.e.e.L0;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.p.e(arg2, o0);
        o1 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.Eula;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).r(arg2, o1);
        iA2 = api.e.e.c;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        api.kotlin.jvm.internal.p.e(arg2, o0);
        o1 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$b.Acknowledgments;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).t(arg2, o1);
        iA2 = api.e.e.a2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        api.kotlin.jvm.internal.p.e(arg2, o0);
        o1 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$b.VersionHistory;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).t(arg2, o1);
        iA2 = api.e.e.a1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        api.kotlin.jvm.internal.p.e(arg2, o0);
        o1 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$b.Website;
        ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).t(arg2, o1);
        iA2 = api.e.e.F1;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg2 = api.com.adguard.android.ui.fragment.tv.TvAboutFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment$a) arg2).$init(self);
        i0 = 1;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        api.g.l.c(arg1, i2, arg2, i0, o1);
        return;
    }

    /** p()Ljava/lang/String; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.com.adguard.corelibs.CoreLibs.getCoreLibsVersions();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).q();
        o2 = ((api.s1.a) o2).c();
        o3 = ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).q();
        o3 = ((api.s1.a) o3).b();
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        ((api.java.lang.StringBuilder) o4).append(o2);
        o2 = " (";
        ((api.java.lang.StringBuilder) o4).append(o2);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o2 = ")";
        ((api.java.lang.StringBuilder) o4).append(o2);
        o2 = ((api.java.lang.StringBuilder) o4).$toString();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "append(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        i3 = 10;
        ((api.java.lang.StringBuilder) o1).append$2(i3);
        api.kotlin.jvm.internal.p.e(o1, o2);
        o0 = ((api.com.adguard.corelibs.CoreLibs$Versions) o0).core;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "CoreLibs v";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        ((api.java.lang.StringBuilder) o1).append(o0);
        api.kotlin.jvm.internal.p.e(o1, o2);
        ((api.java.lang.StringBuilder) o1).append$2(i3);
        api.kotlin.jvm.internal.p.e(o1, o2);
        o0 = api.com.adguard.dnslibs.proxy.DnsProxy.version();
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "DnsLibs v";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        ((api.java.lang.StringBuilder) o1).append(o0);
        api.kotlin.jvm.internal.p.e(o1, o2);
        ((api.java.lang.StringBuilder) o1).append$2(i3);
        api.kotlin.jvm.internal.p.e(o1, o2);
        i5 = api.e.j.H2;
        o0 = api.java.util.Calendar.getInstance();
        i2 = 1;
        i0 = ((api.java.util.Calendar) o0).get(i2);
        o0 = api.java.lang.String.valueOf$2(i0);
        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        i8 = 4;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o4 = self;
        o0 = api.com.adguard.mobile.multikit.common.ui.extension.f.f(o4, i5, o6, o7, i8, o9);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        return o0;
    }

    /** q()Ls1/a; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAboutFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.a.class);
        return o0;
    }

    /** r(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.G1.d.$allocate();
        ((api.G1.d) o0).$init(self, arg2);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        return;
    }

    /** t(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$b;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.G1.c.$allocate();
        ((api.G1.c) o0).$init(self, arg2);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        return;
    }
}
