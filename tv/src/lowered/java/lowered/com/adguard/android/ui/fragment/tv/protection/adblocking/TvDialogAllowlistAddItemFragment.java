package lowered.com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistAddItemFragment.kt (com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) */
public final class TvDialogAllowlistAddItemFragment {
    /** Lm6/g; */
    public Object threading;
    /** Lm6/g; */
    public Object k;
    /** Lf4/e; */
    public Object softInputAssistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object input;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) self).threading = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$f) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$g) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$h) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogAllowlistAddItemViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$i) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$j) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) self).k = o0;
        o0 = api.f4.TvSoftInputModeAssistant.$allocate();
        ((api.f4.TvSoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) self).softInputAssistant = o0;
        return;
    }

    /** A(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;II)V */
    public static void A(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "$it";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).o(arg2, arg3);
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistAddItemFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment.y(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;II)V */
    public static void s(Object arg1, int arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment.A(arg1, arg2, arg3);
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistAddItemFragment;)V */
    public static void t(Object arg1) throws Throwable {
        ((api.G3.TvDialogFragment) arg1).n();
        return;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistAddItemFragment;)Lb2/j; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) arg1).getVm();
        return arg1;
    }

    /** w()Lp2/M; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) self).threading;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.Threading.class);
        return o0;
    }

    /** y(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistAddItemFragment;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) arg1).input;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$d) o0).$init(arg1);
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) arg1).v(arg2, o0);
                case 2:
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.l;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) self).softInputAssistant;
                    i0 = api.e.e.q1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    ((api.f4.TvSoftInputModeAssistant) savedInstanceState).g(o0);
                    iA2 = api.e.e.F0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) self).input = savedInstanceState;
                    iA2 = api.e.e.x;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) self).input;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) savedInstanceState).getEditTextView();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i4 = 3;
                    i5 = 0;
                    o5 = null;
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    api.T3.RequestFocusExtensions.e(o0, l1, i3, i4, o5);
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$b) o0).$init(self, view);
                    api.T3.ConstructLEITExtensions.a(savedInstanceState, o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$c) o0).$init(savedInstanceState);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) savedInstanceState).setEndIconClickListener(o0);
                case 4:
                    savedInstanceState = api.L1.c.$allocate();
                    ((api.L1.c) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                    return;
            }
        }
    }

    /** v(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;LB6/a;)V */
    public static void v(Object self, Object inputView, Object doOnExit) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) self).getThreading();
        o0 = ((api.p2.Threading) o0).getBackground();
        o1 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a) o1).$init(inputView, self, doOnExit);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** x()Lb2/j; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment) self).k;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogAllowlistAddItemViewModel.class);
        return o0;
    }

    /** z(Ljava/lang/ref/WeakReference;II)V */
    public static void z(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.L1.d.$allocate();
                    ((api.L1.d) o0).$init(arg1, arg2, arg3);
                    ((api.android.view.View) arg1).post(o0);
                case 2:
                    return;
            }
        }
    }
}
