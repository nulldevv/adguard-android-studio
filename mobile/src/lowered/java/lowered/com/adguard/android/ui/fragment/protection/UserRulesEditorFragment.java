package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesEditorFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) */
public final class UserRulesEditorFragment {
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment$a; */
    public static Object t;
    /** Le7/g; */
    public Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object input;
    /** Landroid/widget/Button; */
    public Object saveButton;
    /** Landroid/widget/TextView; */
    public Object collapsedTitle;
    /** Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView; */
    public Object scrollView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object collapsingView;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.t = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$f) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$g) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$h) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.X2.UserRulesEditorViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$i) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$j) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).m = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILandroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object B(Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        arg1 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.K(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroid/widget/EditText;I)V */
    public static void C(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) arg1).G(arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;)Landroid/widget/TextView; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) arg1).collapsedTitle;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) arg1).input;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;)Landroid/widget/Button; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) arg1).saveButton;
        return arg1;
    }

    /** G(Landroid/widget/EditText;I)V */
    public static void G(Object self, Object editText, int keyboardHeight) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) editText).isFocused();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.widget.TextView) editText).getLayout();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = ((api.android.widget.TextView) editText).getSelectionStart();
                    if (i1 >= 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i1 = ((api.android.text.Layout) o0).getLineForOffset(i1);
                    i2 = ((api.android.text.Layout) o0).getLineTop(i1);
                    i0 = ((api.android.text.Layout) o0).getLineBottom(i1);
                    o1 = api.android.graphics.Rect.$allocate();
                    i3 = ((api.android.view.View) editText).getWidth();
                    i0 = i0 + keyboardHeight;
                    keyboardHeight = 0;
                    oA2 = null;
                    ((api.android.graphics.Rect) o1).$init(keyboardHeight, i2, i3, i0);
                    ((api.android.view.View) editText).requestRectangleOnScreen(o1);
                    return;
            }
        }
    }

    /** J(Landroid/view/View;)V */
    public static void J(Object self, Object rootView) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).saveButton;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).input;
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.android.view.View) o3).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                case 6:
                    o1 = o0;
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                    o6 = api.d2.s.$allocate();
                    o0 = o6;
                    o5 = self;
                    ((api.d2.s) o0).$init(o1, i2, o3, o4, o5);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(rootView, o6);
                    return;
            }
        }
    }

    /** K(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILandroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object K(Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$saveButtonLp";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$saveButton";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    arg6 = "windowInsets";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, arg6);
                    iA5 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    arg6 = ((api.androidx.core.view.WindowInsetsCompat) arg7).getInsets(iA5);
                    o0 = "getInsets(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg6, o0);
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.systemBars();
                    o1 = ((api.androidx.core.view.WindowInsetsCompat) arg7).getInsets(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
                    i2 = api.androidx.core.view.WindowInsetsCompat$Type.navigationBars();
                    o2 = ((api.androidx.core.view.WindowInsetsCompat) arg7).getInsets(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    i0 = ((api.androidx.core.graphics.Insets) arg6).bottom;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.core.graphics.Insets) o2).bottom;
                    i0 = i0 - arg2;
                    arg2 = ((api.androidx.core.graphics.Insets) o1).bottom;
                    i0 = i0 - arg2;
                    arg2 = 0;
                    oA1 = null;
                    arg2 = api.java.lang.Math.max(i0, arg2);
                case 2:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin = arg2;
                    ((api.android.view.View) arg3).setLayoutParams(arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg4).getEditTextView();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    oA1 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$e) oA1).$init(arg5, arg6, o2);
                    api.W4.ListenerExtensions.b(arg1, oA1);
                case 4:
                    return arg7;
            }
        }
    }

    /** H(LX2/a;)I */
    public static int H(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.g.i3;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.g.H3;
                case 5:
                    return iA1;
            }
        }
    }

    /** I()LX2/b; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.X2.UserRulesEditorViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.r2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(self);
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).softInputModeAssistant;
        ((api.g5.SoftInputModeAssistant) o0).p();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).softInputModeAssistant;
        ((api.g5.SoftInputModeAssistant) o0).k();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o1 = "user_filter_mode";
                    savedInstanceState = ((api.android.os.Bundle) savedInstanceState).getSerializable(o1);
                    block = 3; continue;
                case 2:
                    savedInstanceState = o0;
                case 3:
                    i1 = (savedInstanceState instanceof api.X2.UserFilterType ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.X2.UserFilterType.class);
                    block = 6; continue;
                case 5:
                    savedInstanceState = o0;
                case 6:
                    if (savedInstanceState != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, iA1, o0, iA2, o0);
                    return;
                case 8:
                    i1 = api.e.f.I5;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.LinearLayout.class);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getLayoutInflater();
                    i3 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).H(savedInstanceState);
                    o2 = ((api.android.view.LayoutInflater) o2).inflate(i3, o0);
                    ((api.android.view.ViewGroup) o1).addView(o2);
                    i1 = api.e.f.z9;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    i1 = api.e.f.m9;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.android.widget.TextView.class);
                    i1 = api.e.f.E3;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o7 = o1;
                    o7 = bridge.Runtime.cast(o7, api.android.widget.ImageView.class);
                    i1 = api.e.f.V5;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.android.widget.ImageView.class);
                    i1 = api.e.f.u8;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).saveButton = o1;
                    i1 = api.e.f.l2;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).collapsedTitle = o1;
                    i1 = api.e.f.y8;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView.class);
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).scrollView = o1;
                    i1 = api.e.f.m2;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).collapsingView = o1;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).scrollView;
                    i2 = 1;
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) o1).setIsFastScrollEnabled(i2);
                case 11:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).softInputModeAssistant;
                    api.g5.SoftInputModeAssistant.r(o1, o0, i2, o0);
                    i1 = api.e.f.d6;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o1 == null) { block = 16; continue; }
                case 12:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).getEditTextView();
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = 6;
                    ((api.android.widget.TextView) o0).setMinLines(i2);
                case 15:
                    o0 = o1;
                case 16:
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).input = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).getVm();
                    o0 = ((api.X2.UserRulesEditorViewModel) o0).getConfigurationLiveData();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o9 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$c.$allocate();
                    o2 = o9;
                    o4 = self;
                    o8 = view;
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$c) o2).$init(o3, o4, o5, o6, o7, o8);
                    o2 = api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$d) o2).$init(o9);
                    ((api.g5.RealTimeLiveData) o0).observe(o1, o2);
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).J(view);
                    view = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).collapsingView;
                    if (view == null) { block = 18; continue; }
                case 17:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
                    o1 = api.f7.L.e(o1);
                    i2 = api.e.f.I5;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.m9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o2 = api.f7.q.p(o2);
                    o0 = api.e7.Tuples$t.a(o0, o2);
                    o0 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) view).i(o1, o0);
                case 18:
                    view = ((api.com.adguard.android.ui.fragment.protection.UserRulesEditorFragment) self).getVm();
                    ((api.X2.UserRulesEditorViewModel) view).j(savedInstanceState);
                    return;
            }
        }
    }
}
