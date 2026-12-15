package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsCustomServerDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) */
public final class DnsCustomServerDetailsFragment {
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$a; */
    public static Object z;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object screenContent;
    /** Landroid/widget/TextView; */
    public Object title;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object editTextNameInput;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object editTextUpstreamsInput;
    /** Landroid/widget/Button; */
    public Object saveButton;
    /** Landroid/widget/Button; */
    public Object cancelButton;
    /** Landroid/widget/Button; */
    public Object removeButton;
    /** Landroid/widget/TextView; */
    public Object knownDnsProviders;
    /** Le7/g; */
    public Object v;
    /** Le7/g; */
    public Object links;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment.z = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$u.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$u) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$v) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$w) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.L2.DnsCustomServerDetailsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$x) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$y) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).v = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$t) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).links = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment.W(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;ILandroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V */
    public static void C(Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment.T(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment.X(arg1, arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment.U(arg1, arg2);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;)LL2/b; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) arg1).getVm();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;I)V */
    public static void G(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) arg1).P(arg2);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Landroid/view/View;LC5/b;)V */
    public static void H(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) arg1).Q(arg2, arg3);
        return;
    }

    /** K()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** T(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;ILandroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V */
    public static void T(Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
                    arg5 = "$screenContent";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
                    arg5 = "$preloader";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg5);
                    oA1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) arg1).I(arg2);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg5 = api.h5.Animation.a;
                    o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$q) o0).$init(arg1, oA1);
                    ((api.h5.Animation) arg5).m(arg3, arg4, o0);
                    return;
            }
        }
    }

    /** U(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** W(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
                    arg5 = "$server";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg5);
                    arg5 = "$screenContent";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
                    arg5 = "$preloader";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg5);
                    iA1 = ((api.I3.DnsServer) arg2).getId();
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) arg1).I(iA1);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg5 = api.h5.Animation.a;
                    o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$r) o0).$init(arg1, arg2);
                    ((api.h5.Animation) arg5).m(arg3, arg4, o0);
                    return;
            }
        }
    }

    /** X(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$server";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg3);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) arg1).Y(arg2, arg3);
        return;
    }

    /** I(I)LI3/b; */
    public static Object I(Object self, int serverId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).editTextNameInput;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).L(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).editTextUpstreamsInput;
                    if (o2 == null) { block = 10; continue; }
                case 4:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).M(o2);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).editTextUpstreamsInput;
                    if (o3 == null) { block = 10; continue; }
                case 7:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).J(o2, o3);
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = api.I3.DnsServer.$allocate();
                    ((api.I3.DnsServer) o1).$init(o2, o0, serverId, o3);
                case 10:
                    return o1;
            }
        }
    }

    /** J(Ljava/util/List;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LI3/c; */
    public static Object J(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.g.DnsUpstreamExtensions.a(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.Nu;
                    i0 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).y(iA1, i0);
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    return arg1;
            }
        }
    }

    /** L(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/lang/String; */
    public static Object L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$b) o0).$init(arg1, self);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).u(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i2 = api.N8.o.y(o0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i0 = api.e.l.Mu;
                    i2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(i0, i2);
                    o0 = o1;
                case 3:
                    o1 = o0;
                case 4:
                    return o1;
            }
        }
    }

    /** M(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/util/List; */
    public static Object M(Object self, Object arg1) throws Throwable {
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
                    o0 = api.x3.CharSequenceExtensions.e(o0, o4, i2, i3, o1);
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = "://";
                    o3 = api.x3.StringExtensions.c(o3, o4);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 3; continue;
                case 5:
                    o0 = api.x3.CollectionExtensions.b(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = o0;
                    block = 8; continue;
                case 7:
                    i0 = api.e.l.Mu;
                    i2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(i0, i2);
                case 8:
                    return o1;
            }
        }
    }

    /** N()LL2/b; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).v;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L2.DnsCustomServerDetailsViewModel.class);
        return o0;
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).preloader;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).screenContent;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).editTextUpstreamsInput;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i3 = api.e.l.Lu;
                    i4 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).y(i3, i4);
                case 6:
                    o0 = api.h5.Animation.a;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.h5.Animation.p(o0, o1, o2, o3, i4, o5);
                    return;
            }
        }
    }

    /** P(I)V */
    public static void P(Object self, int id) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).getVm();
        ((api.L2.DnsCustomServerDetailsViewModel) o0).j(id);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(self);
        return;
    }

    /** Q(Landroid/view/View;LC5/b;)V */
    public static void Q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o42 = null, o43 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i31 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o5 = "server_id";
                    i3 = ((api.android.os.BaseBundle) o3).getInt(o5);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    o5 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o5 == null) { block = 7; continue; }
                case 6:
                    o6 = "server_name";
                    o5 = ((api.android.os.BaseBundle) o5).getString(o6);
                    block = 8; continue;
                case 7:
                    i5 = 0;
                    o5 = null;
                case 8:
                    o6 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o6 == null) { block = 10; continue; }
                case 9:
                    o7 = "server_upstream";
                    o6 = ((api.android.os.BaseBundle) o6).getString(o7);
                    block = 11; continue;
                case 10:
                    i6 = 0;
                    o6 = null;
                case 11:
                    o15 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$e) o15).$init(o0);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$f) o14).$init(o1);
                    o29 = api.A2.TransitiveWarningBundle.$allocate();
                    o7 = ((api.android.view.View) arg1).getContext();
                    o13 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o13);
                    i8 = api.e.l.t5;
                    i12 = 0;
                    o12 = null;
                    o9 = new api.java.lang.Object[i12];
                    i11 = 63;
                    if (i8 != 0) { block = 13; continue; }
                case 12:
                    i17 = 0;
                    o17 = null;
                    block = 14; continue;
                case 13:
                    o9 = api.java.util.Arrays.copyOf(o9, i12);
                    o7 = ((api.android.content.Context) o7).getString(i8, o9);
                    o7 = api.androidx.core.text.HtmlCompat.fromHtml(o7, i11);
                    o17 = o7;
                case 14:
                    o7 = ((api.android.view.View) arg1).getContext();
                    i8 = api.e.l.q5;
                    o18 = ((api.android.content.Context) o7).getText(i8);
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$h) o7).$init(o0, o3, o5, o6);
                    o8 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$i) o8).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$j) o9).$init(o2);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o29;
                    o19 = o7;
                    o20 = o8;
                    o21 = o9;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o43 = api.A2.TransitiveWarningBundle.$allocate();
                    o7 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o13);
                    i8 = api.e.l.j5;
                    o9 = new api.java.lang.Object[i12];
                    if (i8 != 0) { block = 16; continue; }
                case 15:
                    i31 = 0;
                    o31 = null;
                    block = 17; continue;
                case 16:
                    o9 = api.java.util.Arrays.copyOf(o9, i12);
                    o7 = ((api.android.content.Context) o7).getString(i8, o9);
                    o7 = api.androidx.core.text.HtmlCompat.fromHtml(o7, i11);
                    o31 = o7;
                case 17:
                    o7 = ((api.android.view.View) arg1).getContext();
                    i8 = api.e.l.q5;
                    o32 = ((api.android.content.Context) o7).getText(i8);
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$k) o7).$init(o0, o3, o5, o6);
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$l) o3).$init(o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$m) o5).$init(o2);
                    i41 = 992;
                    i42 = 0;
                    o42 = null;
                    i36 = 0;
                    o36 = null;
                    i37 = 0;
                    o37 = null;
                    i38 = 0;
                    o38 = null;
                    i39 = 0;
                    o39 = null;
                    i40 = 0;
                    o40 = null;
                    o30 = o43;
                    o33 = o7;
                    o34 = o3;
                    o35 = o5;
                    ((api.A2.TransitiveWarningBundle) o30).$init(o31, o32, o33, o34, o35, o36, o37, i38, i39, i40, i41, o42);
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o13);
                    i6 = api.e.l.u5;
                    o7 = new api.java.lang.Object[i12];
                    if (i6 != 0) { block = 19; continue; }
                case 18:
                    i8 = 0;
                    o8 = null;
                    block = 20; continue;
                case 19:
                    o7 = api.java.util.Arrays.copyOf(o7, i12);
                    o5 = ((api.android.content.Context) o5).getString(i6, o7);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i11);
                    o8 = o5;
                case 20:
                    o5 = ((api.android.view.View) arg1).getContext();
                    i6 = api.e.l.r5;
                    o9 = ((api.android.content.Context) o5).getText(i6);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$n) o5).$init(o2);
                    i18 = 992;
                    i19 = 0;
                    o19 = null;
                    i6 = 0;
                    o6 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    o7 = o3;
                    o10 = o15;
                    i4 = i11;
                    o11 = o15;
                    i4 = i12;
                    o12 = o5;
                    o5 = o13;
                    o13 = o6;
                    o6 = o14;
                    o14 = o16;
                    o22 = o15;
                    i15 = i17;
                    i16 = i20;
                    i17 = i21;
                    ((api.A2.TransitiveWarningBundle) o7).$init(o8, o9, o10, o11, o12, o13, o14, i15, i16, i17, i18, o19);
                    o32 = api.A2.TransitiveWarningBundle.$allocate();
                    o7 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o5);
                    i8 = api.e.l.k5;
                    o9 = new api.java.lang.Object[i4];
                    if (i8 != 0) { block = 22; continue; }
                case 21:
                    i8 = 0;
                    o8 = null;
                    block = 23; continue;
                case 22:
                    o9 = api.java.util.Arrays.copyOf(o9, i4);
                    o7 = ((api.android.content.Context) o7).getString(i8, o9);
                    i8 = 63;
                    o7 = api.androidx.core.text.HtmlCompat.fromHtml(o7, i8);
                    o8 = o7;
                case 23:
                    o7 = ((api.android.view.View) arg1).getContext();
                    i9 = api.e.l.r5;
                    o9 = ((api.android.content.Context) o7).getText(i9);
                    o12 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$o) o12).$init(o2);
                    i18 = 992;
                    i19 = 0;
                    o19 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    o7 = o32;
                    o10 = o22;
                    o11 = o22;
                    ((api.A2.TransitiveWarningBundle) o7).$init(o8, o9, o10, o11, o12, o13, o14, i15, i16, i17, i18, o19);
                    o11 = api.A2.TransitiveWarningBundle.$allocate();
                    o7 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o5);
                    i8 = api.e.l.v5;
                    o9 = new api.java.lang.Object[i4];
                    if (i8 != 0) { block = 25; continue; }
                case 24:
                    i17 = 0;
                    o17 = null;
                    block = 26; continue;
                case 25:
                    o9 = api.java.util.Arrays.copyOf(o9, i4);
                    o7 = ((api.android.content.Context) o7).getString(i8, o9);
                    i8 = 63;
                    o7 = api.androidx.core.text.HtmlCompat.fromHtml(o7, i8);
                    o17 = o7;
                case 26:
                    o7 = ((api.android.view.View) arg1).getContext();
                    i8 = api.e.l.s5;
                    o18 = ((api.android.content.Context) o7).getText(i8);
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$p) o7).$init(o2);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o11;
                    o19 = o6;
                    o20 = o6;
                    o21 = o7;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o12 = api.A2.TransitiveWarningBundle.$allocate();
                    o7 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o5);
                    i5 = api.e.l.l5;
                    o8 = new api.java.lang.Object[i4];
                    if (i5 != 0) { block = 28; continue; }
                case 27:
                    i17 = 0;
                    o17 = null;
                    block = 29; continue;
                case 28:
                    o4 = api.java.util.Arrays.copyOf(o8, i4);
                    o4 = ((api.android.content.Context) o7).getString(i5, o4);
                    i5 = 63;
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i5);
                    o17 = o4;
                case 29:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i5 = api.e.l.s5;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$g) o4).$init(o2);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o12;
                    o19 = o6;
                    o20 = o6;
                    o21 = o4;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o7 = o29;
                    o8 = o43;
                    o9 = o3;
                    o10 = o32;
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o7, (api.A2.TransitiveWarningBundle) o8, (api.A2.TransitiveWarningBundle) o9, (api.A2.TransitiveWarningBundle) o10, (api.A2.TransitiveWarningBundle) o11, (api.A2.TransitiveWarningBundle) o12};
                    o2 = api.f7.q.p(o2);
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** R(LL2/b$b;)V */
    public static void R(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(configuration, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).c();
                case 2:
                    i0 = (configuration instanceof api.L2.DnsCustomServerDetailsViewModel$b$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    configuration = bridge.Runtime.cast(configuration, api.L2.DnsCustomServerDetailsViewModel$b$a.class);
                    i0 = ((api.L2.DnsCustomServerDetailsViewModel$b$a) configuration).d();
                    o1 = ((api.L2.DnsCustomServerDetailsViewModel$b$a) configuration).e();
                    configuration = ((api.L2.DnsCustomServerDetailsViewModel$b$a) configuration).f();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).S(i0, o1, configuration);
                    block = 10; continue;
                case 4:
                    i0 = (configuration instanceof api.L2.DnsCustomServerDetailsViewModel$b$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    configuration = bridge.Runtime.cast(configuration, api.L2.DnsCustomServerDetailsViewModel$b$b.class);
                    configuration = ((api.L2.DnsCustomServerDetailsViewModel$b$b) configuration).d();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).V(configuration);
                    block = 10; continue;
                case 6:
                    i0 = (configuration instanceof api.L2.DnsCustomServerDetailsViewModel$b$c ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).O();
                    block = 10; continue;
                case 8:
                    iA1 = (configuration instanceof api.L2.DnsCustomServerDetailsViewModel$b$d ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(self);
                case 10:
                    return;
            }
        }
    }

    /** S(ILjava/lang/String;Ljava/util/List;)V */
    public static void S(Object self, int serverId, Object serverName, Object upstreams) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = serverName;
                    o2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).preloader;
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o5 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).screenContent;
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).title;
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    i6 = api.e.l.o5;
                    ((api.android.widget.TextView) o3).setText(i6);
                case 8:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).knownDnsProviders;
                    i6 = 0;
                    o6 = null;
                    if (o3 == null) { block = 15; continue; }
                case 9:
                    ((api.android.view.View) o3).setVisibility(i6);
                    i7 = api.e.l.m5;
                    o8 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).getLinks();
                    o8 = ((api.D1.Links) o8).E();
                    o8 = new api.java.lang.Object[] {(api.java.lang.Object) o8};
                    i9 = 0;
                    o9 = null;
                    if (i7 != 0) { block = 11; continue; }
                case 10:
                    o2 = o9;
                    block = 12; continue;
                case 11:
                    i10 = 1;
                    o8 = api.java.util.Arrays.copyOf(o8, i10);
                    o2 = ((api.android.content.Context) o2).getString(i7, o8);
                    i7 = 63;
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o2, i7);
                case 12:
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    o9 = api.com.adguard.android.extension.CharSequenceExtensionsKt.a(o2);
                case 14:
                    ((api.android.widget.TextView) o3).setText(o9);
                    o2 = api.android.text.method.LinkMovementMethod.getInstance();
                    ((api.android.widget.TextView) o3).setMovementMethod(o2);
                case 15:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).saveButton;
                    if (o2 == null) { block = 17; continue; }
                case 16:
                    i3 = api.e.l.n5;
                    ((api.android.widget.TextView) o2).setText(i3);
                    o3 = api.h2.g.$allocate();
                    i7 = serverId;
                    ((api.h2.g) o3).$init(o0, i7, o5, o4);
                    ((api.android.view.View) o2).setOnClickListener(o3);
                case 17:
                    if (o1 == null) { block = 20; continue; }
                case 18:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).editTextNameInput;
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).setText(o1);
                case 20:
                    if (upstreams == null) { block = 23; continue; }
                case 21:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).editTextUpstreamsInput;
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    i14 = 62;
                    i15 = 0;
                    o15 = null;
                    o8 = "\n";
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o7 = upstreams;
                    o2 = api.f7.q.u0(o7, o8, o9, o10, i11, o12, o13, i14, o15);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).setText(o2);
                case 23:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).cancelButton;
                    if (o1 == null) { block = 25; continue; }
                case 24:
                    ((api.android.view.View) o1).setVisibility(i6);
                    o2 = api.h2.h.$allocate();
                    ((api.h2.h) o2).$init(o0);
                    ((api.android.view.View) o1).setOnClickListener(o2);
                case 25:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) o0).removeButton;
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    i2 = 4;
                    ((api.android.view.View) o1).setVisibility(i2);
                    ((api.android.view.View) o1).setEnabled(i6);
                case 27:
                    o3 = api.h5.Animation.a;
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    api.h5.Animation.p(o3, o4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** V(LI3/b;)V */
    public static void V(Object self, Object server) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).preloader;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).screenContent;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).title;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o3 = ((api.I3.DnsServer) server).getName();
                    ((api.android.widget.TextView) o0).setText(o3);
                case 7:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).knownDnsProviders;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i3 = 8;
                    ((api.android.view.View) o0).setVisibility(i3);
                case 10:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).editTextNameInput;
                    if (o0 == null) { block = 14; continue; }
                case 11:
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.I3.DnsServer) server).getName();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(o3);
                case 14:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).editTextUpstreamsInput;
                    if (o0 == null) { block = 21; continue; }
                case 15:
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o3 == null) { block = 17; continue; }
                case 16:
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 != 0) { block = 21; continue; }
                case 17:
                    o4 = ((api.I3.DnsServer) server).getUpstreams();
                    if (o4 == null) { block = 19; continue; }
                case 18:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o3 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                    if (o3 != null) { block = 20; continue; }
                case 19:
                    o3 = "";
                case 20:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(o3);
                case 21:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).saveButton;
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    i3 = api.e.l.p5;
                    ((api.android.widget.TextView) o0).setText(i3);
                    o3 = api.h2.i.$allocate();
                    ((api.h2.i) o3).$init(self, server, o2, o1);
                    ((api.android.view.View) o0).setOnClickListener(o3);
                case 23:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).cancelButton;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 25; continue; }
                case 24:
                    i4 = 4;
                    ((api.android.view.View) o0).setVisibility(i4);
                    ((api.android.view.View) o0).setEnabled(i3);
                case 25:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).removeButton;
                    if (o0 == null) { block = 27; continue; }
                case 26:
                    ((api.android.view.View) o0).setVisibility(i3);
                    o3 = api.h2.j.$allocate();
                    ((api.h2.j) o3).$init(self, server);
                    ((api.android.view.View) o0).setOnClickListener(o3);
                case 27:
                    o0 = api.h5.Animation.a;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.h5.Animation.p(o0, o1, o2, o3, i4, o5);
                    return;
            }
        }
    }

    /** Y(LI3/b;Landroid/view/View;)V */
    public static void Y(Object self, Object arg1, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s) o4).$init(arg1, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Remove Dns server";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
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
        iA3 = api.e.g.y0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).softInputModeAssistant;
        ((api.g5.SoftInputModeAssistant) o0).p();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = "server_id";
                    i0 = ((api.android.os.BaseBundle) o0).getInt(o2);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o3 = "server_name";
                    o2 = ((api.android.os.BaseBundle) o2).getString(o3);
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o1 = "server_upstream";
                    o1 = ((api.android.os.BaseBundle) o3).getString(o1);
                case 8:
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).getVm();
                    ((api.L2.DnsCustomServerDetailsViewModel) o3).g(o0, o2, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).softInputModeAssistant;
                    ((api.g5.SoftInputModeAssistant) o0).k();
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).softInputModeAssistant;
        i0 = 0;
        o0 = null;
        i1 = 1;
        api.g5.SoftInputModeAssistant.r(savedInstanceState, o0, i1, o0);
        iA2 = api.e.f.u7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).preloader = savedInstanceState;
        iA2 = api.e.f.w8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.constraintlayout.widget.ConstraintLayout.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).screenContent = savedInstanceState;
        iA2 = api.e.f.z9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).title = savedInstanceState;
        iA2 = api.e.f.I8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).editTextNameInput = savedInstanceState;
        iA2 = api.e.f.J8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).editTextUpstreamsInput = savedInstanceState;
        iA2 = api.e.f.Q9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).saveButton = savedInstanceState;
        iA2 = api.e.f.K1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).cancelButton = savedInstanceState;
        iA2 = api.e.f.d8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).removeButton = savedInstanceState;
        iA2 = api.e.f.m6;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).knownDnsProviders = savedInstanceState;
        savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment) self).getVm();
        savedInstanceState = ((api.L2.DnsCustomServerDetailsViewModel) savedInstanceState).getConfigurationLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$c) o1).$init(self, view);
        view = api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$d) view).$init(o1);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        return;
    }
}
