package lowered.com.adguard.android.ui.fragment;

/** XiaomiBackgroundPermissionFragment.kt (com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment) */
public final class XiaomiBackgroundPermissionFragment {
    /** Lcom/adguard/android/ui/fragment/XiaomiBackgroundPermissionFragment$a; */
    public static Object n;
    /** Le7/g; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment.n = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$d) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$e) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.XiaomiBackgroundPermissionViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/XiaomiBackgroundPermissionFragment;Landroid/view/View;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment.E(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/XiaomiBackgroundPermissionFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment.F(arg1, arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/XiaomiBackgroundPermissionFragment;Landroid/view/View;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment) arg1).G(arg2);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/XiaomiBackgroundPermissionFragment;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment) arg1).getVm();
        i0 = 0;
        o0 = null;
        ((api.I2.XiaomiBackgroundPermissionViewModel) arg2).a(i0);
        ((api.com.adguard.android.ui.fragment.BackButtonFragment) arg1).y();
        return;
    }

    /** D()LI2/e0; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.XiaomiBackgroundPermissionViewModel.class);
        return o0;
    }

    /** G(Landroid/view/View;)V */
    public static void G(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.content.Intent.$allocate();
                        ((api.android.content.Intent) o0).$init();
                        o1 = api.android.content.ComponentName.$allocate();
                        o2 = "com.android.settings";
                        o3 = "com.android.settings.SubSettings";
                        ((api.android.content.ComponentName) o1).$init$3(o2, o3);
                        ((api.android.content.Intent) o0).setComponent(o1);
                        o1 = ":settings:show_fragment";
                        o2 = "com.android.settings.applications.MiuiApplicationsSettings";
                        ((api.android.content.Intent) o0).putExtra$2(o1, o2);
                        ((api.androidx.fragment.app.Fragment) self).startActivity(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.g5.Navigation.a;
                    view = ((api.android.view.View) view).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o1);
                    o1 = api.com.adguard.android.ui.fragment.XiaomiBackgroundPermissionFragment$b.e;
                    ((api.g5.Navigation) o0).q(view, o1);
                case 3:
                    ((api.com.adguard.android.ui.fragment.BackButtonFragment) self).y();
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.t2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.y8;
                    o0 = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, savedInstanceState);
                    i7 = 30;
                    i8 = 0;
                    o8 = null;
                    i1 = 0;
                    o1 = null;
                    l2 = 0L;
                    l4 = 0L;
                    i6 = 0;
                    o6 = null;
                    api.h5.Animation.g(o0, i1, l2, l4, o6, i7, o8);
                    iA2 = api.e.f.j7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    o0 = ((api.android.view.View) view).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = api.e.l.DF;
                    i3 = 0;
                    o3 = null;
                    o4 = new api.java.lang.Object[i3];
                    i5 = 63;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    o0 = o6;
                    block = 3; continue;
                case 2:
                    o4 = api.java.util.Arrays.copyOf(o4, i3);
                    o0 = ((api.android.content.Context) o0).getString(i2, o4);
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i5);
                case 3:
                    ((api.android.widget.TextView) savedInstanceState).setText(o0);
                    iA2 = api.e.f.k7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    o0 = ((api.android.view.View) view).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.e.l.EF;
                    o2 = new api.java.lang.Object[i3];
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o2 = api.java.util.Arrays.copyOf(o2, i3);
                    o0 = ((api.android.content.Context) o0).getString(i1, o2);
                    o6 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i5);
                case 6:
                    ((api.android.widget.TextView) savedInstanceState).setText(o6);
                    iA2 = api.e.f.h7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
                    o0 = api.P1.f1.$allocate();
                    ((api.P1.f1) o0).$init(self, view);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                    iA2 = api.e.f.i3;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    savedInstanceState = api.P1.g1.$allocate();
                    ((api.P1.g1) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                    return;
            }
        }
    }
}
