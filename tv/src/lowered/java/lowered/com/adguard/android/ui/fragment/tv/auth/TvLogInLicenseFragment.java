package lowered.com.adguard.android.ui.fragment.tv.auth;

/** com.adguard.android.ui.fragment.tv.auth.TvLogInLicenseFragment */
public final class TvLogInLicenseFragment {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.W3.e) self).$init();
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
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    o2 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    api.kotlin.jvm.internal.p.c(arg2);
                    api.G1.b.b(arg1, o0, o1, arg2);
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
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    o2 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    api.kotlin.jvm.internal.p.c(arg2);
                    api.G1.b.c(arg1, o0, o1, arg2);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.y0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.W;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.H1.a.$allocate();
                    ((api.H1.a) o0).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                case 2:
                    iA2 = api.e.e.Q0;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.H1.b.$allocate();
                    ((api.H1.b) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 4:
                    return;
            }
        }
    }
}
