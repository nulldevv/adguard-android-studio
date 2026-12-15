package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogAddCustomServerFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) */
public final class TvDialogAddCustomServerFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$a; */
    public static Object s;
    /** Lm6/g; */
    public Object j;
    /** Lf4/e; */
    public Object softInputAssistant;
    /** Landroid/widget/TextView; */
    public Object title;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object screenContent;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object editName;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object editAddress;
    /** Landroid/widget/Button; */
    public Object submitButton;
    /** Landroid/widget/Button; */
    public Object providersButton;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$h) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$i) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$j) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvDialogAddCustomServerViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$k) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$l) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).j = o0;
        o0 = api.f4.TvSoftInputModeAssistant.$allocate();
        ((api.f4.TvSoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).softInputAssistant = o0;
        return;
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).preloader;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).screenContent;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).title;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i3 = api.e.j.Y2;
                    ((api.android.widget.TextView) o0).setText(i3);
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editName;
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).getVm();
                    o3 = ((api.b2.TvDialogAddCustomServerViewModel) o3).g();
                    if (o3 != null) { block = 10; continue; }
                case 8:
                    o4 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextView();
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    i8 = 3;
                    i9 = 0;
                    o9 = null;
                    l5 = 0L;
                    i7 = 0;
                    o7 = null;
                    api.T3.RequestFocusExtensions.e(o4, l5, i7, i8, o9);
                    o3 = api.m6.Unit.a;
                case 10:
                    o3 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$d) o3).$init(self);
                    api.T3.ConstructLEITExtensions.a(o0, o3);
                    o3 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$e) o3).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEndIconClickListener(o3);
                case 11:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editAddress;
                    if (o0 == null) { block = 25; continue; }
                case 12:
                    o3 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$f) o3).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEndIconClickListener(o3);
                    i3 = api.e.e.v0;
                    o3 = ((api.android.view.View) o0).findViewById(i3);
                    o4 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextView();
                    if (o4 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i5 = ((api.android.view.View) o3).getId();
                    ((api.android.view.View) o4).setNextFocusRightId(i5);
                case 15:
                    if (o3 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i4 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextViewId();
                    ((api.android.view.View) o3).setNextFocusLeftId(i4);
                case 18:
                    o4 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).submitButton;
                    if (o4 == null) { block = 25; continue; }
                case 19:
                    i4 = ((api.android.view.View) o4).getId();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextView();
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    ((api.android.view.View) o0).setNextFocusDownId(i4);
                case 22:
                    if (o3 != null) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    ((api.android.view.View) o3).setNextFocusDownId(i4);
                case 25:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).providersButton;
                    if (o0 == null) { block = 27; continue; }
                case 26:
                    o3 = api.G1.i.$allocate();
                    ((api.G1.i) o3).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o3);
                    o3 = api.G1.j.$allocate();
                    ((api.G1.j) o3).$init(self);
                    ((api.android.view.View) o0).setOnFocusChangeListener(o3);
                case 27:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).submitButton;
                    if (o0 == null) { block = 29; continue; }
                case 28:
                    o3 = api.G1.k.$allocate();
                    ((api.G1.k) o3).$init(self, o2, o1);
                    ((api.android.view.View) o0).setOnClickListener(o3);
                    o3 = api.G1.l.$allocate();
                    ((api.G1.l) o3).$init(self);
                    ((api.android.view.View) o0).setOnFocusChangeListener(o3);
                case 29:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).getVm();
                    o0 = ((api.b2.TvDialogAddCustomServerViewModel) o0).g();
                    if (o0 == null) { block = 32; continue; }
                case 30:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).H(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).providersButton;
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    ((api.android.view.View) o0).requestFocus();
                case 32:
                    o0 = api.d4.Animation.a;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.d4.Animation.o(o0, o1, o2, o3, i4, o5);
                    return;
            }
        }
    }

    /** K(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Landroid/view/View;Z)V */
    public static void K(Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.g(arg1);
                case 2:
                    return;
            }
        }
    }

    /** L(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg4);
                    arg4 = "$screenContent";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg4);
                    arg4 = "$preloader";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg4);
                    arg4 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).editName;
                    if (arg4 == null) { block = 10; continue; }
                case 1:
                    arg4 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).A(arg4);
                    if (arg4 != null) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).editAddress;
                    if (o0 == null) { block = 10; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).B(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).editAddress;
                    if (o1 == null) { block = 10; continue; }
                case 7:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).z(o0, o1);
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = api.d4.Animation.a;
                    o3 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$g) o3).$init(arg1, arg4, o0, o1);
                    ((api.d4.Animation) o2).m(arg2, arg3, o3);
                case 10:
                    return;
            }
        }
    }

    /** M(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).G();
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Landroid/view/View;Z)V */
    public static void N(Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.g(arg1);
                case 2:
                    return;
            }
        }
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Landroid/view/View;Z)V */
    public static void r(Object arg1, Object arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment.K(arg1, arg2, arg3);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment.M(arg1, arg2);
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V */
    public static void t(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment.L(arg1, arg2, arg3, arg4);
        return;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Landroid/view/View;Z)V */
    public static void u(Object arg1, Object arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment.N(arg1, arg2, arg3);
        return;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).editAddress;
        return arg1;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).editName;
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;)Lb2/h; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).getVm();
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Lb2/h$a;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) arg1).D(arg2);
        return;
    }

    /** A(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;)Ljava/lang/String; */
    public static Object A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getTrimmedText();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i2 = api.V7.o.y(o0);
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    i0 = api.e.j.c3;
                    i2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).o(i0, i2);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editName;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) arg1).requestFocus();
                case 4:
                    o0 = o1;
                case 5:
                    o1 = o0;
                case 6:
                    return o1;
            }
        }
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;)Ljava/util/List; */
    public static Object B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getTrimmedText();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    o4 = "\n";
                    o0 = api.A2.CharSequenceExtensions.e(o0, o4, i2, i3, o1);
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = "://";
                    o3 = api.A2.StringExtensions.c(o3, o4);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 3; continue;
                case 5:
                    o0 = api.A2.CollectionExtensions.b(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = o0;
                    block = 9; continue;
                case 7:
                    i0 = api.e.j.c3;
                    i2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).o(i0, i2);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editAddress;
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    ((api.android.view.View) arg1).requestFocus();
                case 9:
                    return o1;
            }
        }
    }

    /** C()Lb2/h; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogAddCustomServerViewModel.class);
        return o0;
    }

    /** D(Lb2/h$a;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.b2.TvDialogAddCustomServerViewModel$a$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.b2.TvDialogAddCustomServerViewModel$a$a.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).E(arg1);
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.b2.TvDialogAddCustomServerViewModel$a$b ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).F();
                case 4:
                    return;
            }
        }
    }

    /** E(Lb2/h$a$a;)V */
    public static void E(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).preloader;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).screenContent;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = (configuration instanceof api.b2.TvDialogAddCustomServerViewModel$a$a$b ? 1 : 0);
                    i3 = 1;
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    configuration = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editAddress;
                    if (configuration == null) { block = 7; continue; }
                case 6:
                    i0 = api.e.j.d3;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) configuration).o(i0, i3);
                case 7:
                    configuration = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editAddress;
                    if (configuration == null) { block = 14; continue; }
                case 8:
                    ((api.android.view.View) configuration).requestFocus();
                    block = 14; continue;
                case 9:
                    iA1 = (configuration instanceof api.b2.TvDialogAddCustomServerViewModel$a$a$a ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 10:
                    configuration = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editName;
                    if (configuration == null) { block = 12; continue; }
                case 11:
                    i0 = api.e.j.b3;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) configuration).o(i0, i3);
                case 12:
                    configuration = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editName;
                    if (configuration == null) { block = 14; continue; }
                case 13:
                    ((api.android.view.View) configuration).requestFocus();
                case 14:
                    o0 = api.d4.Animation.a;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.d4.Animation.o(o0, o1, o2, o3, i4, o5);
                    return;
            }
        }
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        ((api.G3.TvDialogFragment) self).n();
        return;
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).I();
        i0 = api.e.e.e;
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.W3.NavigationFragment.i(self, i0, o1, i2, o1);
        return;
    }

    /** H(Landroid/os/Bundle;)V */
    public static void H(Object self, Object bundle) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server_name";
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.android.os.BaseBundle) bundle).getString(o0, o1);
                    o2 = "server_address";
                    bundle = ((api.android.os.BaseBundle) bundle).getString(o2, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editName;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).setText(o0);
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editAddress;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.c(bundle);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(bundle);
                case 4:
                    bundle = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).getVm();
                    ((api.b2.TvDialogAddCustomServerViewModel) bundle).e();
                    return;
            }
        }
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).getVm();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editName;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).getTrimmedText();
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    o3 = "server_name";
                    o1 = api.m6.Tuples$t.a(o3, o1);
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editAddress;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).getTrimmedText();
                case 5:
                    o3 = "server_address";
                    o2 = api.m6.Tuples$t.a(o3, o2);
                    o1 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o1, (api.m6.Tuples$n) o2};
                    o1 = api.androidx.core.os.BundleKt.bundleOf(o1);
                    ((api.b2.TvDialogAddCustomServerViewModel) o0).h(o1);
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
        iA3 = api.e.f.i;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).softInputAssistant;
                    i0 = api.e.e.q1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    ((api.f4.TvSoftInputModeAssistant) savedInstanceState).g(o0);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o1 = "tv-add-dns-server-name";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o1);
                    block = 3; continue;
                case 2:
                    savedInstanceState = o0;
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o0 = "tv-add-server-address";
                    o0 = ((api.android.os.BaseBundle) o1).getString(o0);
                case 5:
                    i1 = api.e.e.F1;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).title = o1;
                    i1 = api.e.e.W0;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editName = o1;
                    i1 = api.e.e.y;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editAddress = o1;
                    i1 = api.e.e.x1;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).submitButton = o1;
                    i1 = api.e.e.g1;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).providersButton = o1;
                    i1 = api.e.e.c1;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).preloader = o1;
                    i1 = api.e.e.Z;
                    view = ((api.android.view.View) view).findViewById(i1);
                    view = bridge.Runtime.cast(view, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).screenContent = view;
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).getVm();
                    view = ((api.b2.TvDialogAddCustomServerViewModel) view).f();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$b) o2).$init(self);
                    o3 = api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$c) o3).$init(o2);
                    ((api.c4.RealTimeLiveData) view).observe(o1, o3);
                    if (savedInstanceState == null) { block = 8; continue; }
                case 6:
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editName;
                    if (view == null) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view).setText(savedInstanceState);
                case 8:
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editAddress;
                    if (view == null) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view).setText(o0);
                case 11:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).J();
                    return;
            }
        }
    }

    /** z(Ljava/util/List;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LL2/c; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.g.DnsUpstreamExtensions.a(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    iA1 = api.e.j.e3;
                    i0 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).o(iA1, i0);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment) self).editAddress;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) arg1).requestFocus();
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }
}
