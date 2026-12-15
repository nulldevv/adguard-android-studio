package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingPrivacyFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) */
public final class OnboardingPrivacyFragment {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment$a; */
    public static Object u;
    /** Lcom/adguard/android/ui/viewmodel/onboarding/a$c; */
    public Object selectedLevel;
    /** Landroid/widget/TextView; */
    public Object selectedPreview;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.u = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.e.g.f1;
        ((api.U1.AnimationOnboardingFragment) self).$init(i0);
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$c.None;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).selectedLevel = o0;
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;ZLandroid/view/View;)V */
    public static void L(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.e0(arg1, arg2, arg3);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.a0(arg1, arg2);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Landroid/view/View;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.b0(arg1, arg2);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$c;Z)Ljava/lang/CharSequence; */
    public static Object O(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).Y(arg2, arg3);
        return arg1;
    }

    /** P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;)Lcom/adguard/android/ui/viewmodel/onboarding/a$c; */
    public static Object P(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).selectedLevel;
        return arg1;
    }

    /** Q(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;ILandroid/os/Bundle;)V */
    public static void Q(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;)V */
    public static void R(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).Z();
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).selectedLevel = arg2;
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Z)V */
    public static void T(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).d0(arg2);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;)V */
    public static void U(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).f0();
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)I */
    public static int V(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).k0(arg2);
        return iA0;
    }

    /** W(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)I */
    public static int W(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).l0(arg2);
        return iA0;
    }

    /** a0(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Landroid/view/View;)V */
    public static void a0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.U1.AnimationOnboardingFragment) arg1).getSharedVm();
                    o2 = api.z.EventName.PrivacyProtectionLevelSelectorClick;
                    o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).X();
                    ((api.M5.TelemetryViewModel) o1).a(o2, o3);
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).h0(o0, arg2);
                case 2:
                    return;
            }
        }
    }

    /** b0(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Landroid/view/View;)V */
    public static void b0(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$c.None;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).c0(arg2);
        return;
    }

    /** e0(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;ZLandroid/view/View;)V */
    public static void e0(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = ((api.U1.AnimationOnboardingFragment) arg1).getSharedVm();
                    o0 = api.z.EventName.PrivacyProtectionLevelConfirm;
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).X();
                    ((api.M5.TelemetryViewModel) arg3).a(o0, o1);
                    if (arg2 != 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).selectedLevel;
                    arg3 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$c.None;
                    if (oA1 != arg3) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).Z();
                    block = 5; continue;
                case 4:
                    oA1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).selectedLevel;
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) arg1).c0(oA1);
                case 5:
                    return;
            }
        }
    }

    /** X()Lz/e; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.TuneAppPrivacyProtectionScreen;
        return o0;
    }

    /** Y(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;Z)Ljava/lang/CharSequence; */
    public static Object Y(Object self, Object level, int fullFunctionalityAvailable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = api.e.l.vg;
                    o3 = "showPromoActivity";
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    o0 = o1;
                    block = 5; continue;
                case 4:
                    i4 = 1;
                    o3 = api.java.util.Arrays.copyOf(o3, i4);
                    o0 = ((api.android.content.Context) o0).getString(i2, o3);
                    i2 = 63;
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i2);
                case 5:
                    o2 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$c.None;
                    if (level == o2) { block = 8; continue; }
                case 6:
                    if (fullFunctionalityAvailable != 0) { block = 8; continue; }
                case 7:
                    o1 = o0;
                case 8:
                    return o1;
            }
        }
    }

    /** Z()V */
    public static void Z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.g5.Navigation.a;
        o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).X();
        o3 = api.x3.BundleExtensions.i(o2, o3);
        i7 = 56;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.PromoActivity.class;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).X();
        return o0;
    }

    /** c0(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V */
    public static void c0(Object self, Object level) throws Throwable {
        Object o0 = null;
        o0 = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).setPrivacyLevel(level);
        level = api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$d) level).$init(self);
        ((api.U1.AnimationOnboardingFragment) self).I(level);
        return;
    }

    /** d0(Z)V */
    public static void d0(Object self, int functionalityAvailable) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U1.AnimationOnboardingFragment) self).getPositiveButton();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.U1.h.$allocate();
                    ((api.U1.h) o1).$init(self, functionalityAvailable);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    functionalityAvailable = api.e.l.qg;
                    ((api.android.widget.TextView) o0).setText(functionalityAvailable);
                case 2:
                    return;
            }
        }
    }

    /** f0()V */
    public static void f0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).selectedLevel;
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).j0(o1);
                    o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).X();
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).selectedLevel;
                    i0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).i0(o0);
                    ((api.U1.AnimationOnboardingFragment) self).J(i0);
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).selectedPreview;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "selectedPreview";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).selectedLevel;
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).g0(o0, o1);
                    o0 = ((api.U1.AnimationOnboardingFragment) self).getPositiveButton();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = api.e.l.qg;
                    ((api.android.widget.TextView) o0).setText(i1);
                case 4:
                    return;
            }
        }
    }

    /** g0(Landroid/widget/TextView;Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V */
    public static void g0(Object self, Object view, Object level) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).l0(level);
                    ((api.android.widget.TextView) view).setText(iA2);
                case 2:
                    return;
            }
        }
    }

    /** h0(Landroid/app/Activity;Landroid/view/View;)V */
    public static void h0(Object self, Object activity, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o4 = api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e) o4).$init(self);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "Choose a privacy level on Onboarding";
        i2 = 0;
        o2 = null;
        o0 = activity;
        o3 = sourceView;
        api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
        return;
    }

    /** i0(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)I */
    public static int i0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.k.g;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.k.i;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.k.h;
                case 7:
                    return iA1;
            }
        }
    }

    /** j0(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)Lz/d; */
    public static Object j0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = api.z.EventName.HighPrivacyProtectionLevelSelect;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.z.EventName.StandardPrivacyProtectionLevelSelect;
                    block = 7; continue;
                case 6:
                    arg1 = api.z.EventName.NonePrivacyProtectionLevelSelect;
                case 7:
                    return arg1;
            }
        }
    }

    /** k0(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)I */
    public static int k0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.sg;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.l.ug;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.l.tg;
                case 7:
                    return iA1;
            }
        }
    }

    /** l0(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)I */
    public static int l0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.wg;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.l.yg;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.l.xg;
                case 7:
                    return iA1;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).C();
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object savedState) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "savedState";
        api.kotlin.jvm.internal.Intrinsics.g(savedState, o0);
        o0 = "selected_level";
        o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).selectedLevel;
        ((api.android.os.Bundle) savedState).putSerializable(o0, o1);
        ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(savedState);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.U1.AnimationOnboardingFragment) self).onViewCreated(view, savedInstanceState);
                    i0 = api.e.f.T8;
                    view = ((api.android.view.View) view).findViewById(i0);
                    o0 = view;
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    o1 = api.U1.f.$allocate();
                    ((api.U1.f) o1).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    o1 = "apply(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o1);
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).selectedPreview = o0;
                    iA1 = 0;
                    view = null;
                    if (savedInstanceState == null) { block = 7; continue; }
                case 1:
                    o0 = "selected_level";
                    i1 = ((api.android.os.BaseBundle) savedInstanceState).containsKey(o0);
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    savedInstanceState = ((api.android.os.Bundle) savedInstanceState).getSerializable(o0);
                    i0 = (savedInstanceState instanceof api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$c.class);
                    block = 5; continue;
                case 4:
                    savedInstanceState = view;
                case 5:
                    if (savedInstanceState == null) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).selectedLevel = savedInstanceState;
                case 7:
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).f0();
                    savedInstanceState = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    iA2 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) savedInstanceState).getFunctionalityAvailable();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) self).d0(iA2);
                    savedInstanceState = ((api.U1.AnimationOnboardingFragment) self).getNegativeButton();
                    if (savedInstanceState == null) { block = 9; continue; }
                case 8:
                    o0 = api.U1.g.$allocate();
                    ((api.U1.g) o0).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                case 9:
                    savedInstanceState = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    savedInstanceState = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) savedInstanceState).getFunctionalityAvailableLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$c) o1).$init(self);
                    o2 = api.U1.OnboardingPrivacyFragment.$allocate();
                    ((api.U1.OnboardingPrivacyFragment) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, o2);
                    savedInstanceState = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    i0 = 1;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, savedInstanceState, view, i0, view);
                    return;
            }
        }
    }
}
