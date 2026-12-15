package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogLicenseKeyFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) */
public final class TvDialogLicenseKeyFragment {
    /** Lm6/g; */
    public Object j;
    /** Lf4/e; */
    public Object softInputAssistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object keyInput;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton; */
    public Object continueButton;
    /** LF4/a; */
    public Object stateBox;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$h) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$i) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$j) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvLogInLicenseKeyViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$k) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$l) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).j = o0;
        o0 = api.f4.TvSoftInputModeAssistant.$allocate();
        ((api.f4.TvSoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).softInputAssistant = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).keyInput;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).getTrimmedText();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).x(arg2);
                    return;
            }
        }
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment.B(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)V */
    public static void s(Object arg1) throws Throwable {
        ((api.G3.TvDialogFragment) arg1).dismiss();
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).continueButton;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).keyInput;
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;)LF4/a; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).stateBox;
        return arg1;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V */
    public static void w(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) arg1).D(arg2, arg3);
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).getVm();
        o0 = ((api.b2.TvLogInLicenseKeyViewModel) o0).c();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$b) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$e) o3).$init(o2);
        ((api.c4.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** C()LF4/a; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.F4.StateBoxBuilder.$allocate();
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.F4.StateBoxBuilder) o0).$init(o1);
        o1 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.Ready;
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$f) o2).$init(self);
        o0 = ((api.F4.StateBoxBuilder) o0).a(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.InProgress;
        o3 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$g) o3).$init(self);
        o0 = ((api.F4.StateBoxBuilder) o0).a(o2, o3);
        o0 = ((api.F4.StateBoxBuilder) o0).c(o1);
        return o0;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V */
    public static void D(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).o(arg2, i0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getEditTextView();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).requestFocus();
                case 2:
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).keyInput;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.y;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).softInputAssistant;
                    i0 = api.e.e.q1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    ((api.f4.TvSoftInputModeAssistant) savedInstanceState).g(o0);
                    iA2 = api.e.e.K0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) savedInstanceState).getEditTextView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.android.text.InputFilter$AllCaps.$allocate();
                    ((api.android.text.InputFilter$AllCaps) o1).$init();
                    i2 = 1;
                    o2 = new api.android.text.InputFilter[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = o1;
                    ((api.android.widget.TextView) o0).setFilters(o2);
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$c) o0).$init(savedInstanceState);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) savedInstanceState).setEndIconClickListener(o0);
                    api.kotlin.jvm.internal.Intrinsics.c(savedInstanceState);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$d) o0).$init(self);
                    api.T3.ConstructLEITExtensions.a(savedInstanceState, o0);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).keyInput = savedInstanceState;
                    iA2 = api.e.e.a0;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton.class);
                    savedInstanceState = api.G1.x.$allocate();
                    ((api.G1.x) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).continueButton = view;
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).C();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).stateBox = view;
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).A();
                    return;
            }
        }
    }

    /** x(Ljava/lang/String;)V */
    public static void x(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (key == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).y(key);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).stateBox;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a.InProgress;
                    ((api.F4.StateBox) o0).a(o1);
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).getVm();
                    ((api.b2.TvLogInLicenseKeyViewModel) o0).b(key);
                    key = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).continueButton;
                    if (key == null) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton) key).k();
                case 7:
                    return;
                case 8:
                    key = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).keyInput;
                    if (key == null) { block = 10; continue; }
                case 9:
                    i0 = api.e.j.S0;
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).D(key, i0);
                case 10:
                    return;
            }
        }
    }

    /** y(Ljava/lang/String;)Z */
    public static int y(Object self, Object value) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.V7.o.y(value);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = " ";
                    iA1 = api.V7.o.P(value, o4, i2, i0, o3);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    return i1;
            }
        }
    }

    /** z()Lb2/x; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvLogInLicenseKeyViewModel.class);
        return o0;
    }
}
