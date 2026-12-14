package lowered.com.adguard.android.ui.fragment.tv.dev_only;

/** com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment */
public final class TvCrashAppFragment {
    /** Landroid/widget/Button; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G3.b) self).$init();
        return;
    }

    /** r(Landroid/view/View;)V */
    public static void r(Object arg1) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment.s(arg1);
        return;
    }

    /** s(Landroid/view/View;)V */
    public static void s(Object arg1) throws Throwable {
        arg1 = api.com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment$a) arg1).$init();
        throw (Throwable) arg1;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment) self).j;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.N;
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
                    iA2 = api.e.e.N;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment) self).j = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.I1.a.$allocate();
                    ((api.I1.a) arg2).$init();
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 2:
                    return;
            }
        }
    }
}
