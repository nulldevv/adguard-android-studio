package lowered.com.adguard.android.ui.fragment.tv.dev_only;

/** TvCrashAppFragment.kt (com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment) */
public final class TvCrashAppFragment {
    /** Landroid/widget/Button; */
    public Object button;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G3.TvDialogFragment) self).$init();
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
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment) self).button;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.N;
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
                    iA2 = api.e.e.N;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment) self).button = view;
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = api.I1.a.$allocate();
                    ((api.I1.a) savedInstanceState).$init();
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
                    return;
            }
        }
    }
}
