package lowered.f2;

/** CreateShortcutsFragment.kt (f2.t) */
public final class CreateShortcutsFragment {
    /** Le7/g; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Z4.NavigationFragment) self).$init();
        o0 = api.f2.FragmentExtensions$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.FragmentExtensions$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.f2.FragmentViewModelLazy$d.$allocate();
        ((api.f2.FragmentViewModelLazy$d) o3).$init(self);
        o4 = api.f2.FragmentViewModelLazy$e.$allocate();
        ((api.f2.FragmentViewModelLazy$e) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.f2.CreateShortcutsFragment) self).j = o0;
        return;
    }

    /** A(Lf2/t;Landroid/view/View;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg1 = ((api.f2.CreateShortcutsFragment) arg1).getVm();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).M0();
        return;
    }

    /** B(Lf2/t;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg1 = ((api.f2.CreateShortcutsFragment) arg1).getVm();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).M0();
        return;
    }

    /** w(Lf2/t;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        api.f2.CreateShortcutsFragment.A(arg1, arg2);
        return;
    }

    /** x(Lf2/t;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.f2.CreateShortcutsFragment.B(arg1, arg2);
        return;
    }

    /** y(Lf2/t;)Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.f2.CreateShortcutsFragment) arg1).getVm();
        return arg1;
    }

    /** z()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.CreateShortcutsFragment) self).j;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.x0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.u2;
                    o2 = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, savedInstanceState);
                    i0 = api.e.f.x7;
                    o1 = ((api.android.view.View) view).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, savedInstanceState);
                    i0 = api.e.f.m9;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, savedInstanceState);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    i3 = api.e.f.i2;
                    o3 = ((api.android.view.View) view).findViewById(i3);
                    api.kotlin.jvm.internal.Intrinsics.f(o3, savedInstanceState);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.ImageView.class);
                    iA2 = api.e.f.H5;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    view = ((api.android.view.View) view).getContext();
                    o4 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o4);
                    i4 = api.e.l.f5;
                    i5 = 0;
                    o5 = null;
                    o6 = new api.java.lang.Object[i5];
                    if (i4 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    view = null;
                    block = 3; continue;
                case 2:
                    o5 = api.java.util.Arrays.copyOf(o6, i5);
                    view = ((api.android.content.Context) view).getString(i4, o5);
                    i4 = 63;
                    view = api.androidx.core.text.HtmlCompat.fromHtml(view, i4);
                case 3:
                    ((api.android.widget.TextView) o0).setText(view);
                    view = api.f2.q.$allocate();
                    ((api.f2.q) view).$init(self);
                    ((api.android.view.View) o3).setOnClickListener(view);
                    view = api.k3.DeviceName.Companion;
                    iA1 = ((api.k3.DeviceName$a) view).c();
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    view = api.f2.r.$allocate();
                    ((api.f2.r) view).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(view);
                    o0 = api.h5.Animation.a;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.h5.Animation.p(o0, o1, o2, o3, i4, o5);
                    return;
                case 5:
                    view = ((api.f2.CreateShortcutsFragment) self).getVm();
                    view = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) view).getHomeFragmentConfigurationLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o3 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    o3 = api.f2.CreateShortcutsFragment$a.$allocate();
                    ((api.f2.CreateShortcutsFragment$a) o3).$init(savedInstanceState, o1, o2, self);
                    savedInstanceState = api.f2.CreateShortcutsFragment$b.$allocate();
                    ((api.f2.CreateShortcutsFragment$b) savedInstanceState).$init(o3);
                    ((api.g5.RealTimeLiveData) view).observe(o0, savedInstanceState);
                    view = ((api.f2.CreateShortcutsFragment) self).getVm();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) view).T0();
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.f2.CreateShortcutsFragment) self).getVm();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).M0();
        i0 = 1;
        return i0;
    }
}
