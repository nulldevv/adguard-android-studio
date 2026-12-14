package lowered.U1;

/** U1.a */
public final class a {
    public int m;
    /** Le7/g; */
    public Object n;
    /** Landroid/widget/Button; */
    public Object o;
    /** Landroid/widget/Button; */
    public Object p;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object q;
    /** Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView; */
    public Object r;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        ((api.P1.j) self).$init();
        ((api.U1.a) self).m = arg1;
        oA1 = api.U1.a$c.$allocate();
        i0 = 0;
        o0 = null;
        ((api.U1.a$c) oA1).$init(o0);
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o2 = api.U1.a$d.$allocate();
        ((api.U1.a$d) o2).$init(self);
        o3 = api.U1.a$e.$allocate();
        ((api.U1.a$e) o3).$init(o0, self);
        oA1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o1, o2, o3, oA1);
        ((api.U1.a) self).n = oA1;
        return;
    }

    /** B(LU1/a;)Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.U1.a) arg1).r;
        return arg1;
    }

    /** C(LU1/a;Z)V */
    public static void C(Object arg1, int arg2) throws Throwable {
        ((api.U1.a) arg1).K(arg2);
        return;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.U1.a) self).H();
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) o1).A(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.U1.a) self).H();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.a) o1).I();
                    o2 = api.g5.k.a;
                    o3 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    o5 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o5).$init();
                    o1 = "start_protection";
                    ((api.android.os.BaseBundle) o5).putBoolean(o1, i0);
                    o0 = api.e7.E.a;
                    i9 = 56;
                    i10 = 0;
                    o10 = null;
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    api.g5.k.x(o2, o3, o4, o5, o6, o7, i8, i9, o10);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.app.Activity) o0).finish();
                case 5:
                    return;
            }
        }
    }

    /** E()Landroid/widget/Button; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U1.a) self).o;
        return o0;
    }

    /** F()Landroid/widget/Button; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U1.a) self).p;
        return o0;
    }

    /** G()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U1.a) self).q;
        return o0;
    }

    /** H()Lcom/adguard/android/ui/viewmodel/onboarding/a; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U1.a) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.onboarding.a.class);
        return o0;
    }

    /** I(Lt7/a;)V */
    public static void I(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "payload";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.U1.a) self).K(i0);
                    o0 = api.U1.a$b.$allocate();
                    ((api.U1.a$b) o0).$init(self, arg1);
                    arg1 = ((api.U1.a) self).r;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg1).getAnimationCase();
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    i1 = (o1 instanceof api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.t7.a) o0).invoke();
                    block = 8; continue;
                case 6:
                    o1 = api.U1.a$a.$allocate();
                    ((api.U1.a$a) o1).$init(self, o0);
                    ((api.com.airbnb.lottie.LottieAnimationView) arg1).g(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg1).O();
                    block = 8; continue;
                case 7:
                    ((api.t7.a) o0).invoke();
                case 8:
                    return;
            }
        }
    }

    /** J(I)V */
    public static void J(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U1.a) self).r;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o0).setAnimation(arg1);
                case 4:
                    oA1 = ((api.U1.a) self).r;
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) oA1).H();
                case 6:
                    return;
            }
        }
    }

    /** K(Z)V */
    public static void K(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U1.a) self).p;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setClickable(arg1);
                case 3:
                    o0 = ((api.U1.a) self).o;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.android.view.View) o0).setClickable(arg1);
                case 6:
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = ((api.U1.a) self).m;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.F1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
        ((api.U1.a) self).p = arg2;
        iA2 = api.e.f.D1;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
        ((api.U1.a) self).o = arg2;
        iA2 = api.e.f.v7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.U1.a) self).q = arg2;
        iA2 = api.e.f.b7;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.class);
        ((api.U1.a) self).r = arg1;
        return;
    }
}
