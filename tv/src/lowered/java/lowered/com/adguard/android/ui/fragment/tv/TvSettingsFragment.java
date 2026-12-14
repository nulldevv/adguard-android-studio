package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvSettingsFragment */
public final class TvSettingsFragment {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G1.J) self).$init();
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/TvSettingsFragment;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvSettingsFragment.o(arg1, arg2);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/TvSettingsFragment;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.p.e(o3, arg1);
                    i4 = api.e.g.s;
                    i8 = 48;
                    i9 = 0;
                    o9 = null;
                    o1 = "Quit app";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o7 = arg2;
                    api.G3.d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvSettingsFragment) self).j;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.g0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        i2 = api.e.e.z0;
        i3 = api.e.e.t;
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o0 = api.W3.e.f(o0, o1, i2, i3, o4, o5, i6, o7);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.com.adguard.android.ui.fragment.tv.TvSettingsFragment) self).j = o0;
        i2 = api.e.e.b;
        i3 = api.e.e.u;
        o0 = self;
        api.W3.e.f(o0, o1, i2, i3, o4, o5, i6, o7);
        i2 = api.e.e.A1;
        i3 = api.e.e.r;
        api.W3.e.f(o0, o1, i2, i3, o4, o5, i6, o7);
        i2 = api.e.e.a;
        i3 = api.e.e.s;
        api.W3.e.f(o0, o1, i2, i3, o4, o5, i6, o7);
        i0 = api.e.e.F;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o1 = api.G1.N.$allocate();
        ((api.G1.N) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o0).setOnClickListener(o1);
        return;
    }
}
