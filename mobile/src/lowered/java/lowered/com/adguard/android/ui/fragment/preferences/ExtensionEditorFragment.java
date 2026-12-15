package lowered.com.adguard.android.ui.fragment.preferences;

/** ExtensionEditorFragment.kt (com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) */
public final class ExtensionEditorFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$a; */
    public static Object v;
    /** Le7/g; */
    public Object m;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object editorInput;
    /** Landroid/widget/Button; */
    public Object saveButton;
    /** Landroid/widget/TextView; */
    public Object titleTextView;
    /** Landroid/widget/TextView; */
    public Object collapsedTitleTextView;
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
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.v = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$j) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$k) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$l) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.ExtensionEditorViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$m) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$n) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).m = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Landroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object B(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        arg1 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.V(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.O(arg1, arg2);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;Landroid/widget/EditText;I)V */
    public static void D(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) arg1).K(arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;)Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) arg1).collapsingView;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) arg1).preloader;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;)LI2/v; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) arg1).getVm();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;)V */
    public static void H(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) arg1).N();
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;)V */
    public static void I(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) arg1).R();
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;LI2/v$b;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) arg1).T(arg2);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;Landroid/view/View;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) arg1).R();
        return;
    }

    /** V(Landroid/widget/Button;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;ILcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object V(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$saveButton";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$editorInput";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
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
                    i3 = 0;
                    o3 = null;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i4 = 1;
                    block = 3; continue;
                case 2:
                    i4 = i3;
                case 3:
                    if (arg3 == null) { block = 7; continue; }
                case 4:
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.androidx.core.graphics.Insets) o2).bottom;
                    i0 = i0 - arg4;
                    arg4 = ((api.androidx.core.graphics.Insets) o1).bottom;
                    i0 = i0 - arg4;
                    arg4 = api.java.lang.Math.max(i0, i3);
                case 6:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg3).bottomMargin = arg4;
                    ((api.android.view.View) arg1).setLayoutParams(arg3);
                case 7:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).getEditTextView();
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    arg2 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$f) arg2).$init(arg5, arg6, o2);
                    api.W4.ListenerExtensions.b(arg1, arg2);
                case 9:
                    return arg7;
            }
        }
    }

    /** K(Landroid/widget/EditText;I)V */
    public static void K(Object self, Object editText, int keyboardHeight) throws Throwable {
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

    /** L()LI2/v; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.ExtensionEditorViewModel.class);
        return o0;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).editorInput;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).getVm();
                    ((api.I2.ExtensionEditorViewModel) o1).A(o0);
                    return;
                case 4:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).N();
                    return;
            }
        }
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        i2 = 0;
        o2 = null;
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i2, o0, i1, o0);
        return;
    }

    /** P(LI2/v$f;)V */
    public static void P(Object self, Object notifyAction) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).saveButton;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (notifyAction instanceof api.I2.ExtensionEditorViewModel$f$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    notifyAction = bridge.Runtime.cast(notifyAction, api.I2.ExtensionEditorViewModel$f$a.class);
                    notifyAction = ((api.I2.ExtensionEditorViewModel$f$a) notifyAction).a();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).W(notifyAction, o0);
                    block = 10; continue;
                case 4:
                    o1 = api.I2.ExtensionEditorViewModel$f$b.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(notifyAction, o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).N();
                    block = 10; continue;
                case 6:
                    o1 = api.I2.ExtensionEditorViewModel$f$c.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(notifyAction, o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).X(o0);
                    block = 10; continue;
                case 8:
                    o0 = api.I2.ExtensionEditorViewModel$f$d.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(notifyAction, o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).Z();
                case 10:
                    notifyAction = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).getVm();
                    ((api.I2.ExtensionEditorViewModel) notifyAction).x();
                    return;
            }
        }
    }

    /** Q(LI2/v$b;)Ljava/lang/String; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.I2.ExtensionEditorViewModel$b) arg1).a();
                    i0 = (arg1 instanceof api.I2.ExtensionEditorViewModel$d$b ? 1 : 0);
                    o1 = "getString(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.s6;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 4; continue;
                case 2:
                    o0 = api.I2.ExtensionEditorViewModel$d$a.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.r6;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** R()V */
    public static void R(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).editorInput;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    i2 = api.N8.o.y(o1);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).getVm();
                    ((api.I2.ExtensionEditorViewModel) o0).F(o1);
                    return;
                case 6:
                    i1 = api.e.l.A6;
                    i2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).y(i1, i2);
                    return;
            }
        }
    }

    /** S()V */
    public static void S(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).scrollView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$e) o1).$init(self);
                    api.W4.ListenerExtensions.b(o0, o1);
                case 2:
                    return;
            }
        }
    }

    /** T(LI2/v$b;)V */
    public static void T(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).b0(configuration);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).titleTextView;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o1).setText(o0);
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).collapsedTitleTextView;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.android.widget.TextView) o1).setText(o0);
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).saveButton;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).Q(configuration);
                    ((api.android.widget.TextView) o0).setText(o1);
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).editorInput;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                case 12:
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    i0 = api.N8.o.y(o0);
                    if (i0 == 0) { block = 16; continue; }
                case 14:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).editorInput;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = ((api.I2.ExtensionEditorViewModel$b) configuration).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(o1);
                case 16:
                    o0 = ((api.I2.ExtensionEditorViewModel$b) configuration).d();
                    o1 = api.I2.ExtensionEditorViewModel$g$a.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 19; continue; }
                case 17:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).editorInput;
                    if (o0 == null) { block = 30; continue; }
                case 18:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).v();
                    block = 30; continue;
                case 19:
                    i1 = (o0 instanceof api.I2.ExtensionEditorViewModel$g$b ? 1 : 0);
                    if (i1 == 0) { block = 23; continue; }
                case 20:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).editorInput;
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    o0 = bridge.Runtime.cast(o0, api.I2.ExtensionEditorViewModel$g$b.class);
                    o0 = ((api.I2.ExtensionEditorViewModel$g$b) o0).a();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).a0(o0);
                    i2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).z(o0, i2);
                case 22:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).S();
                    block = 30; continue;
                case 23:
                    i1 = (o0 instanceof api.I2.ExtensionEditorViewModel$g$c ? 1 : 0);
                    if (i1 == 0) { block = 30; continue; }
                case 24:
                    o0 = bridge.Runtime.cast(o0, api.I2.ExtensionEditorViewModel$g$c.class);
                    o1 = ((api.I2.ExtensionEditorViewModel$g$c) o0).a();
                    if (o1 == null) { block = 29; continue; }
                case 25:
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o2 == null) { block = 29; continue; }
                case 26:
                    o2 = ((api.androidx.navigation.NavController) o2).getPreviousBackStackEntry();
                    if (o2 == null) { block = 29; continue; }
                case 27:
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getSavedStateHandle();
                    if (o2 == null) { block = 29; continue; }
                case 28:
                    o3 = "extension_result_name";
                    ((api.androidx.lifecycle.SavedStateHandle) o2).set(o3, o1);
                case 29:
                    o1 = ((api.I2.ExtensionEditorViewModel$b) configuration).a();
                    o0 = ((api.I2.ExtensionEditorViewModel$g$c) o0).b();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).Y(o1, o0);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).N();
                case 30:
                    configuration = ((api.I2.ExtensionEditorViewModel$b) configuration).b();
                    if (configuration == null) { block = 32; continue; }
                case 31:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).P(configuration);
                case 32:
                    return;
            }
        }
    }

    /** U(Landroid/view/View;)V */
    public static void U(Object self, Object rootView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).saveButton;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).editorInput;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.android.view.View) o1).getLayoutParams();
                    i3 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                case 6:
                    o3 = o0;
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 8:
                    if (o3 == null) { block = 11; continue; }
                case 9:
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).bottomMargin;
                case 10:
                    i4 = i0;
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                    block = 10; continue;
                case 12:
                    o6 = api.W1.t0.$allocate();
                    o0 = o6;
                    o5 = self;
                    ((api.W1.t0) o0).$init(o1, o2, o3, i4, o5);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(rootView, o6);
                    return;
            }
        }
    }

    /** W(LC/a;Landroid/view/View;)V */
    public static void W(Object self, Object arg1, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$g) o4).$init(self, arg1);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Duplicate extension dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** X(Landroid/view/View;)V */
    public static void X(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$h) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Failed to save extension dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** Y(LI2/v$d;LI2/v$h;)V */
    public static void Y(Object self, Object mode, Object successKind) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$b.a;
                    iA2 = ((api.java.lang.Enum) successKind).ordinal();
                    iA2 = ((int[]) o1)[iA2];
                    i1 = 2;
                    i2 = 1;
                    if (iA2 == i2) { block = 10; continue; }
                case 3:
                    if (iA2 != i1) { block = 9; continue; }
                case 4:
                    successKind = api.I2.ExtensionEditorViewModel$d$a.a;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(mode, successKind);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    iA1 = api.e.l.E6;
                    block = 11; continue;
                case 6:
                    iA1 = (mode instanceof api.I2.ExtensionEditorViewModel$d$b ? 1 : 0);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    iA1 = api.e.l.G6;
                    block = 11; continue;
                case 8:
                    mode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) mode).$init();
                    throw (Throwable) mode;
                case 9:
                    mode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) mode).$init();
                    throw (Throwable) mode;
                case 10:
                    iA1 = api.e.l.F6;
                case 11:
                    successKind = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) successKind).$init(o0);
                    mode = ((api.a5.AbstractSnackBuilder) successKind).r(iA1);
                    mode = bridge.Runtime.cast(mode, api.a5.SnackMessageBuilder.class);
                    iA2 = 0;
                    successKind = null;
                    mode = api.a5.SnackMessageBuilder$a.a(mode, i2, successKind, i1, successKind);
                    mode = bridge.Runtime.cast(mode, api.a5.Snack$h.class);
                    mode = ((api.a5.AbstractSnackBuilder) mode).j();
                    mode = bridge.Runtime.cast(mode, api.b5.DefaultSnackbarWrapper.class);
                    if (mode == null) { block = 13; continue; }
                case 12:
                    ((api.b5.SnackbarWrapper) mode).d();
                case 13:
                    return;
            }
        }
    }

    /** Z()V */
    public static void Z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$i) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Unsaved extension dialog";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** a0(LI2/v$c;)Ljava/lang/String; */
    public static Object a0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$b.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    o1 = "getString(...)";
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.wi;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.l.B6;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 7; continue;
                case 6:
                    iA1 = api.e.l.Ai;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                case 7:
                    return arg1;
            }
        }
    }

    /** b0(LI2/v$b;)Ljava/lang/String; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ExtensionEditorViewModel$b) arg1).e();
                    o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$b.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    i0 = api.e.l.k6;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getString(i0);
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    i0 = api.e.l.j6;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getString(i0);
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    arg1 = ((api.I2.ExtensionEditorViewModel$b) arg1).a();
                    i1 = (arg1 instanceof api.I2.ExtensionEditorViewModel$d$b ? 1 : 0);
                    o2 = "getString(...)";
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = api.e.l.D6;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1, o0);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    block = 9; continue;
                case 7:
                    o1 = api.I2.ExtensionEditorViewModel$d$a.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o1);
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    iA1 = api.e.l.C6;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getString(iA1, o0);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                case 9:
                    return arg1;
                case 10:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.I0;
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
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).softInputModeAssistant;
                    ((api.g5.SoftInputModeAssistant) o0).p();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).editorInput;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).getVm();
                    ((api.I2.ExtensionEditorViewModel) o1).H(o0);
                case 4:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).softInputModeAssistant;
        ((api.g5.SoftInputModeAssistant) o0).k();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).getVm();
        ((api.I2.ExtensionEditorViewModel) o0).G();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o1);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.u7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).preloader = savedInstanceState;
                    iA2 = api.e.f.z9;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).titleTextView = savedInstanceState;
                    iA2 = api.e.f.l2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).collapsedTitleTextView = savedInstanceState;
                    iA2 = api.e.f.y8;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).scrollView = savedInstanceState;
                    iA2 = api.e.f.m2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).collapsingView = savedInstanceState;
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).scrollView;
                    i1 = 1;
                    if (savedInstanceState != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.com.adguard.android.ui.view.ThumbDraggableVerticalScrollBarScrollView) savedInstanceState).setIsFastScrollEnabled(i1);
                case 3:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).softInputModeAssistant;
                    i2 = 0;
                    o2 = null;
                    api.g5.SoftInputModeAssistant.r(savedInstanceState, o2, i1, o2);
                    iA2 = api.e.f.m3;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (savedInstanceState == null) { block = 11; continue; }
                case 4:
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) savedInstanceState).getEditTextView();
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.android.view.View) o3).setSaveEnabled(i0);
                case 7:
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) savedInstanceState).getEditTextView();
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i4 = 8;
                    ((api.android.widget.TextView) o3).setMinLines(i4);
                case 10:
                    o3 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$d) o3).$init(savedInstanceState);
                    ((api.p5.Edit) savedInstanceState).k(o3);
                    block = 12; continue;
                case 11:
                    savedInstanceState = o2;
                case 12:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).editorInput = savedInstanceState;
                    iA2 = api.e.f.v8;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
                    if (savedInstanceState == null) { block = 16; continue; }
                case 13:
                    o3 = api.W1.s0.$allocate();
                    ((api.W1.s0) o3).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o3);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).scrollView;
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    o1 = new api.android.view.View[i1];
                    ((Object[]) o1)[i0] = savedInstanceState;
                    i0 = 2;
                    api.W4.ShadowExtensions$o.j(o3, o1, o2, i0, o2);
                case 15:
                    ((api.android.view.View) savedInstanceState).requestLayout();
                    block = 17; continue;
                case 16:
                    savedInstanceState = o2;
                case 17:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).saveButton = savedInstanceState;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).U(view);
                    iA2 = api.e.f.m2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
                    o1 = api.f7.L.e(o1);
                    i3 = api.e.f.z9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = api.f7.q.e(o3);
                    o0 = api.e7.Tuples$t.a(o0, o3);
                    o0 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) savedInstanceState).i(o1, o0);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).getVm();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.LifecycleOwnerExtensions.a(o0);
                    o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$c) o1).$init(self, view);
                    ((api.M5.UiStateViewModel) savedInstanceState).i(o0, o1);
                    view = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (view == null) { block = 19; continue; }
                case 18:
                    savedInstanceState = "extension_key";
                    view = ((api.android.os.BaseBundle) view).getString(savedInstanceState);
                    block = 20; continue;
                case 19:
                    view = o2;
                case 20:
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 22; continue; }
                case 21:
                    o0 = "extension_type";
                    savedInstanceState = ((api.android.os.Bundle) savedInstanceState).getSerializable(o0);
                    block = 23; continue;
                case 22:
                    savedInstanceState = o2;
                case 23:
                    i0 = (savedInstanceState instanceof api.I2.ExtensionEditorViewModel$e ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    o2 = savedInstanceState;
                    o2 = bridge.Runtime.cast(o2, api.I2.ExtensionEditorViewModel$e.class);
                case 25:
                    if (o2 != null) { block = 27; continue; }
                case 26:
                    o2 = api.I2.ExtensionEditorViewModel$e.Userscript;
                case 27:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).getVm();
                    ((api.I2.ExtensionEditorViewModel) savedInstanceState).D(view, o2);
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        int i0 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment) self).M();
        i0 = 1;
        return i0;
    }
}
