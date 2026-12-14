package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment */
public final class RegionalListsFragment {
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$a; */
    public static Object r;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object m;
    /** LN4/Q; */
    public Object n;
    /** Le7/g; */
    public Object o;
    /** LA2/b; */
    public Object p;
    /** Lg5/q; */
    public Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.r = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$n.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$n) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$o) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$p) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.X.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$q) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$r) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).o = o0;
        o0 = api.g5.q.$allocate();
        ((api.g5.q) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).q = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.Q(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/content/Context;Ljava/util/List;)Ljava/lang/String; */
    public static Object C(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) arg1).N(arg2, arg3);
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) arg1).n;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) arg1).m;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)LA2/b; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) arg1).p;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)LI2/X; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) arg1).O();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;ILandroid/os/Bundle;)V */
    public static void H(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;LN4/Q;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) arg1).n = arg2;
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object J(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) arg1).R(arg2, arg3);
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;LC5/b;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) arg1).S(arg2, arg3);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) arg1).T(arg2);
        return;
    }

    /** P(Landroid/widget/ImageView;)V */
    public static void P(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.r;
        o1 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$h) o1).$init(self, arg1);
        o0 = api.L4.f.a(arg1, i0, o1);
        o1 = api.e2.o.$allocate();
        ((api.e2.o) o1).$init(o0);
        ((api.android.view.View) arg1).setOnClickListener(o1);
        return;
    }

    /** Q(LL4/b;Landroid/view/View;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.L4.b) arg1).show();
        return;
    }

    /** R(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i) o0).$init(self, arg2);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** S(Landroid/view/View;LC5/b;)V */
    public static void S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o15 = null;
        int i3 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) o0).p;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = api.A2.a.$allocate();
                    o3 = ((api.android.view.View) arg1).getContext();
                    o4 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    i4 = api.e.l.g0;
                    i5 = 0;
                    o5 = null;
                    o6 = new api.java.lang.Object[i5];
                    if (i4 != 0) { block = 5; continue; }
                case 3:
                    i3 = 0;
                    o3 = null;
                case 4:
                    o4 = o3;
                    block = 6; continue;
                case 5:
                    o5 = api.java.util.Arrays.copyOf(o6, i5);
                    o3 = ((api.android.content.Context) o3).getString(i4, o5);
                    i4 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(o3, i4);
                    block = 4; continue;
                case 6:
                    o3 = ((api.android.view.View) arg1).getContext();
                    i5 = api.e.l.f0;
                    o5 = ((api.android.content.Context) o3).getText(i5);
                    o6 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$j) o6).$init(o0, o1);
                    o7 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$k) o7).$init(o0);
                    o8 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$l.$allocate();
                    o3 = arg2;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$l) o8).$init(o3);
                    i14 = 736;
                    i15 = 0;
                    o15 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 1;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    ((api.A2.a) o3).$init(o4, o5, o6, o7, o8, o9, o10, i11, i12, i13, i14, o15);
                    o2 = api.f7.q.e(o2);
                    o3 = api.A2.b.$allocate();
                    ((api.A2.b) o3).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) o0).p = o3;
                    return;
            }
        }
    }

    /** M()Lz/e; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.LanguageSpecificAdBlockingScreen;
        return o0;
    }

    /** N(Landroid/content/Context;Ljava/util/List;)Ljava/lang/String; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i2 = api.e.l.Mf;
                        o3 = new api.java.lang.Object[i0];
                        i5 = 4;
                        i6 = 0;
                        o6 = null;
                        i4 = 0;
                        o4 = null;
                        o1 = self;
                        o8 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o1, i2, o3, o4, i5, o6);
                        o13 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$d.$allocate();
                        o6 = self;
                        o1 = arg1;
                        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$d) o13).$init(o6, o1);
                        i14 = 30;
                        i15 = 0;
                        o15 = null;
                        i9 = 0;
                        o9 = null;
                        i10 = 0;
                        o10 = null;
                        i11 = 0;
                        o11 = null;
                        i12 = 0;
                        o12 = null;
                        o7 = arg2;
                        o7 = api.f7.q.u0(o7, o8, o9, o10, i11, o12, o13, i14, o15);
                        i2 = api.e.l.k0;
                        o3 = new api.java.lang.Object[i0];
                        i5 = 4;
                        i8 = 0;
                        o8 = null;
                        i4 = 0;
                        o4 = null;
                        o1 = self;
                        o6 = o8;
                        o1 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o1, i2, o3, o4, i5, o6);
                        i2 = 2;
                        i3 = 0;
                        o3 = null;
                        i0 = api.N8.o.P(o7, o1, i0, i2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o7 = o1;
                    block = 5; continue;
                case 4:
                    i2 = api.e.l.k0;
                    o3 = new api.java.lang.Object[i0];
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o7 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o1, i2, o3, o4, i5, o6);
                case 5:
                    return o7;
            }
        }
    }

    /** O()LI2/X; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.X.class);
        return o0;
    }

    /** T(Landroid/view/View;)V */
    public static void T(Object self, Object arg1) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$m) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "RegionalLists Disable all dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = arg1;
                    api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).M();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.b0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).n = o0;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).p;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.b) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).p = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).O();
                    o2 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$e) o2).$init(self, o0);
                    ((api.I2.X) o1).i(o2);
                case 2:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).q;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.q) arg2).A(o0);
                    iA2 = api.e.f.u7;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o6 = arg2;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    iA2 = api.e.f.U7;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o5 = arg2;
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.RecyclerView.class);
                    iA2 = api.e.f.k2;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o8 = arg2;
                    o8 = bridge.Runtime.cast(o8, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    iA2 = api.e.f.z8;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).m = arg2;
                    iA2 = api.e.f.m2;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o7 = arg2;
                    o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    iA2 = api.e.f.V5;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    iA2 = api.e.f.A6;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    iA2 = api.e.l.v0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o2).setSwitchTalkback(iA2);
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).O();
                    arg2 = ((api.I2.X) arg2).g();
                    o9 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o9, o0);
                    o10 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f.$allocate();
                    o0 = o10;
                    o3 = self;
                    o4 = arg1;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    o0 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$g) o0).$init(o10);
                    ((api.g5.l) arg2).observe(o9, o0);
                    iA2 = api.e.f.i7;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).P(arg1);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).O();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, o0, iA2, o0);
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment) self).m;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = ((api.Z4.k) self).$parent$v();
                case 4:
                    return i0;
            }
        }
    }
}
