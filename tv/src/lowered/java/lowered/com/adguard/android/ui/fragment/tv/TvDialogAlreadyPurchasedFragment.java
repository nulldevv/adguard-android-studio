package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogAlreadyPurchasedFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogAlreadyPurchasedFragment) */
public final class TvDialogAlreadyPurchasedFragment {
    /** Landroid/view/View; */
    public Object login;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G3.TvDialogFragment) self).$init();
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogAlreadyPurchasedFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogAlreadyPurchasedFragment.t(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogAlreadyPurchasedFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogAlreadyPurchasedFragment.u(arg1, arg2);
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvDialogAlreadyPurchasedFragment;Landroid/view/View;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        iA1 = api.e.e.h;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "STRATEGY_KEY";
        o2 = api.P1.LoginStrategy.LicenseOnly;
        ((api.android.os.Bundle) o0).putSerializable(o1, o2);
        o1 = api.m6.Unit.a;
        ((api.W3.NavigationFragment) arg1).h(iA1, o0);
        return;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogAlreadyPurchasedFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        iA1 = api.e.e.g;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.W3.NavigationFragment.i(arg1, iA1, o0, i1, o0);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAlreadyPurchasedFragment) self).login;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.j;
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
                    iA2 = api.e.e.P0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAlreadyPurchasedFragment) self).login = savedInstanceState;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.G1.m.$allocate();
                    ((api.G1.m) o0).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                case 2:
                    iA2 = api.e.e.w0;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    if (view == null) { block = 4; continue; }
                case 3:
                    savedInstanceState = api.G1.n.$allocate();
                    ((api.G1.n) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 4:
                    return;
            }
        }
    }
}
