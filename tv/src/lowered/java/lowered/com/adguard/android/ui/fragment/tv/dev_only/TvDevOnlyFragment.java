package lowered.com.adguard.android.ui.fragment.tv.dev_only;

/** TvDevOnlyFragment.kt (com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) */
public final class TvDevOnlyFragment {
    /** Lm6/g; */
    public Object devSettingsManager;
    /** Lm6/g; */
    public Object settingsManager;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object developerNameView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object customTelemetryUrlView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object crashAppView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS; */
    public Object showSettingsView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object applicationIdView;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G1.TvFocusableNavigationFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment$b) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).devSettingsManager = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment$c) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).settingsManager = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment.w(arg1, arg2);
        return;
    }

    /** o(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment.x(arg1, arg2, arg3);
        return;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;Landroid/view/View;)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment.u(arg1, arg2);
        return;
    }

    /** q(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;Landroid/view/View;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment.v(arg1, arg2);
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;)Lt/a; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) arg1).getDevSettingsManager();
        return arg1;
    }

    /** t()LU0/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).settingsManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U0.SettingsManager.class);
        return o0;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, arg1);
                    i4 = api.e.g.l;
                    i8 = 48;
                    i9 = 0;
                    o9 = null;
                    o1 = "TV dev name fragment";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o7 = arg2;
                    api.G3.TvDialog$d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                case 2:
                    return;
            }
        }
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, arg1);
                    i4 = api.e.g.k;
                    i8 = 48;
                    i9 = 0;
                    o9 = null;
                    o1 = "TV custom telemetry url";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o7 = arg2;
                    api.G3.TvDialog$d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                case 2:
                    return;
            }
        }
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    arg1 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, arg1);
                    i4 = api.e.g.j;
                    i8 = 48;
                    i9 = 0;
                    o9 = null;
                    o1 = "TV crash app fragment";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o7 = arg2;
                    api.G3.TvDialog$d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                case 2:
                    return;
            }
        }
    }

    /** x(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "$view";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o1 = api.c4.Clipboard.a;
        arg1 = ((api.android.view.View) arg1).getContext();
        o2 = ((api.android.content.Context) arg1).getApplicationContext();
        arg1 = "getApplicationContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, arg1);
        api.kotlin.jvm.internal.Intrinsics.c(arg3);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) arg2).getSettingsManager();
        o4 = ((api.U0.SettingsManager) arg1).A0();
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o3 = arg3;
        api.c4.Clipboard.b(o1, o2, o3, o4, i5, i6, o7);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).developerNameView;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.Q;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.l0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).developerNameView = savedInstanceState;
                    iA2 = api.e.e.g0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).customTelemetryUrlView = savedInstanceState;
                    iA2 = api.e.e.c0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).crashAppView = savedInstanceState;
                    iA2 = api.e.e.t1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).showSettingsView = savedInstanceState;
                    iA2 = api.e.e.G;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).applicationIdView = savedInstanceState;
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).developerNameView;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.I1.c.$allocate();
                    ((api.I1.c) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
                case 2:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).customTelemetryUrlView;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    o0 = api.I1.d.$allocate();
                    ((api.I1.d) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
                case 4:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).crashAppView;
                    if (savedInstanceState == null) { block = 6; continue; }
                case 5:
                    o0 = api.I1.e.$allocate();
                    ((api.I1.e) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
                case 6:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).showSettingsView;
                    if (savedInstanceState == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).getDevSettingsManager();
                    i0 = ((api.t.DevSettingsManager) o0).c();
                    o1 = api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment$a) o1).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) savedInstanceState).k(i0, o1);
                case 8:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).applicationIdView;
                    if (savedInstanceState == null) { block = 10; continue; }
                case 9:
                    o0 = api.I1.f.$allocate();
                    ((api.I1.f) o0).$init(view, self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
                case 10:
                    return;
            }
        }
    }

    /** s()Lt/a; */
    public static Object getDevSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment) self).devSettingsManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.t.DevSettingsManager.class);
        return o0;
    }
}
