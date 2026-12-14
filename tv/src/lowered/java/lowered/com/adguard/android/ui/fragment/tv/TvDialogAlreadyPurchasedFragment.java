package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogAlreadyPurchasedFragment */
public final class TvDialogAlreadyPurchasedFragment {
    /** Landroid/view/View; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G3.b) self).$init();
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
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        iA1 = api.e.e.h;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "STRATEGY_KEY";
        o2 = api.P1.b.LicenseOnly;
        ((api.android.os.Bundle) o0).putSerializable(o1, o2);
        o1 = api.m6.E.a;
        ((api.W3.e) arg1).h(iA1, o0);
        return;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogAlreadyPurchasedFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        iA1 = api.e.e.g;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.W3.e.i(arg1, iA1, o0, i1, o0);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAlreadyPurchasedFragment) self).j;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.j;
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
                    iA2 = api.e.e.P0;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAlreadyPurchasedFragment) self).j = arg2;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.G1.m.$allocate();
                    ((api.G1.m) o0).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                case 2:
                    iA2 = api.e.e.w0;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.G1.n.$allocate();
                    ((api.G1.n) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 4:
                    return;
            }
        }
    }
}
