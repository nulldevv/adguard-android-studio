package lowered.com.adguard.android.ui.fragment.tv;

/** TvSupportFragment.kt (com.adguard.android.ui.fragment.tv.TvSupportFragment) */
public final class TvSupportFragment {
    /** Lm6/g; */
    public Object links;
    /** Landroid/widget/Button; */
    public Object shareLogsButton;
    /** Landroid/widget/ImageView; */
    public Object imageView;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G1.TvFocusableNavigationFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvSupportFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment$a) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).links = o0;
        return;
    }

    /** n(Landroid/content/Context;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvSupportFragment.q(arg1, arg2);
        return;
    }

    /** p()Ls1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).links;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.Links.class);
        return o0;
    }

    /** q(Landroid/content/Context;Landroid/view/View;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.c4.Navigation.a;
        i7 = 60;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.tv.TvShareLogsActivity.class;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = arg1;
        api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).o();
        return o0;
    }

    /** o()Landroid/widget/Button; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).shareLogsButton;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.i0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.android.view.View) view).getContext();
                    i0 = api.e.e.j1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).imageView = o2;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o1 = api.c4.QRCodeGenerator.a;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).getLinks();
                    o3 = ((api.s1.Links) o0).n();
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.c4.QRCodeGenerator.d(o1, o2, o3, i4, i5, o6);
                case 2:
                    i0 = api.e.e.s1;
                    view = ((api.android.view.View) view).findViewById(i0);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).shareLogsButton = view;
                    if (view == null) { block = 4; continue; }
                case 3:
                    o0 = api.G1.Q.$allocate();
                    ((api.G1.Q) o0).$init(savedInstanceState);
                    ((api.android.view.View) view).setOnClickListener(o0);
                case 4:
                    return;
            }
        }
    }
}
