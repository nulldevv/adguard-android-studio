package lowered.com.adguard.android.ui.fragment.tv.auth;

/** TvLogInLicenseFragment.kt (com.adguard.android.ui.fragment.tv.auth.TvLogInLicenseFragment) */
public final class TvLogInLicenseFragment {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.W3.NavigationFragment) self).$init();
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/auth/TvLogInLicenseFragment;Landroid/view/View;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.auth.TvLogInLicenseFragment.p(arg1, arg2);
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/auth/TvLogInLicenseFragment;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.auth.TvLogInLicenseFragment.o(arg1, arg2);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/auth/TvLogInLicenseFragment;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    o2 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    api.G1.RelatedToTvLicenseExtensions.b(arg1, o0, o1, arg2);
                    return;
            }
        }
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/auth/TvLogInLicenseFragment;Landroid/view/View;)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    o2 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    api.G1.RelatedToTvLicenseExtensions.c(arg1, o0, o1, arg2);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.y0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.W;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.H1.a.$allocate();
                    ((api.H1.a) o0).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                case 2:
                    iA2 = api.e.e.Q0;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    if (view == null) { block = 4; continue; }
                case 3:
                    savedInstanceState = api.H1.b.$allocate();
                    ((api.H1.b) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 4:
                    return;
            }
        }
    }
}
