package lowered.com.adguard.android.ui.fragment.statistics;

/** com.adguard.android.ui.fragment.statistics.RecentActivityFragment */
public final class RecentActivityFragment {
    /** Ljava/text/SimpleDateFormat; */
    public static Object A;
    /** Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$a; */
    public static Object z;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object o;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object p;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object q;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object r;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object s;
    /** Landroid/widget/ImageView; */
    public Object t;
    /** LC5/c; */
    public Object u;
    /** Lb5/b; */
    public Object v;
    /** Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h; */
    public Object w;
    /** Landroidx/activity/result/ActivityResultLauncher; */
    public Object x;
    /** Lg5/q; */
    public Object y;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.z = o0;
        o0 = api.java.text.SimpleDateFormat.$allocate();
        o1 = "HH:mm:ss";
        o2 = api.java.util.Locale.US;
        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.A = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$m.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$m) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$n) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$o) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.l.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$p) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$q) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$l) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).n = o0;
        o0 = api.C5.c.$allocate();
        i2 = 1;
        ((api.C5.c) o0).$init(o1, i2, o1);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).u = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$h) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).w = o0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument.$allocate();
        o1 = api.B5.b.Application_Zip;
        o1 = ((api.B5.b) o1).getMime();
        ((api.androidx.activity.result.contract.ActivityResultContracts$CreateDocument) o0).$init(o1);
        o1 = api.l2.Y.$allocate();
        ((api.l2.Y) o1).$init(self);
        o0 = ((api.androidx.fragment.app.Fragment) self).registerForActivityResult(o0, o1);
        o1 = "registerForActivityResult(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).x = o0;
        o0 = api.g5.q.$allocate();
        ((api.g5.q) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).y = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.i0(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.Z(arg1, arg2);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/net/Uri;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.W(arg1, arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LC5/c; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).u;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lx5/n; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).X();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).q;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LN4/Q; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).o;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).p;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).r;
        return arg1;
    }

    /** K()Ljava/text/SimpleDateFormat; */
    public static Object K() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.A;
        return o0;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LV2/l; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).Y();
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;ILandroid/os/Bundle;)V */
    public static void M(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Ljava/lang/String; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).b0();
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LV2/l$g;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).c0(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LV2/l$g;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).d0(arg2);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Ljava/lang/String;)Le7/E; */
    public static Object Q(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).e0(arg2);
        return arg1;
    }

    /** R(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LN4/Q;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).o = arg2;
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object S(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).j0(arg2, arg3);
        return arg1;
    }

    /** T(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V */
    public static void T(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).k0(arg2, arg3, arg4);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/app/Activity;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).l0(arg2, arg3);
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Le7/E; */
    public static Object V(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).m0();
        return arg1;
    }

    /** W(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/net/Uri;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) arg1).Y();
                    ((api.V2.l) arg1).T(arg2);
                case 2:
                    return;
            }
        }
    }

    /** X()Lx5/n; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.n.class);
        return o0;
    }

    /** Z(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V */
    public static void Z(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        iA1 = api.e.f.v0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.Z4.k.p(arg1, iA1, o0, i1, o0);
        return;
    }

    /** h0(Landroid/widget/ImageView;)V */
    public static void h0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.q;
        o1 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i) o1).$init(self, arg1);
        o0 = api.L4.f.a(arg1, i0, o1);
        o1 = api.l2.a0.$allocate();
        ((api.l2.a0) o1).$init(o0);
        ((api.android.view.View) arg1).setOnClickListener(o1);
        return;
    }

    /** i0(LL4/b;Landroid/view/View;)V */
    public static void i0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.L4.b) arg1).show();
        return;
    }

    /** Y()LV2/l; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.l.class);
        return o0;
    }

    /** a0()Landroid/os/Parcelable; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "recent_list_state";
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.os.Parcelable.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** b0()Ljava/lang/String; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "search query";
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** c0(LV2/l$g;)V */
    public static void c0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.V2.l$g) arg1).d();
                    i0 = (arg1 instanceof api.V2.l$h$c ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.V2.l$h$c.class);
                    i2 = ((api.V2.l$h$c) o2).a();
                    ((api.b5.b) o0).f(i2);
                    o0 = api.e7.E.a;
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 != null) { block = 26; continue; }
                case 5:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    api.kotlin.jvm.internal.p.d(o0);
                    o2 = api.a5.i.$allocate();
                    ((api.a5.i) o2).$init(o0);
                    i0 = api.e.l.xv;
                    o0 = ((api.a5.b) o2).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.i.class);
                    o0 = ((api.a5.b) o0).j();
                    o0 = bridge.Runtime.cast(o0, api.b5.b.class);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.V2.l$h$c.class);
                    iA1 = ((api.V2.l$h$c) arg1).a();
                    ((api.b5.b) o0).e(iA1);
                    o1 = o0;
                case 9:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v = o1;
                    block = 26; continue;
                case 10:
                    i0 = (arg1 instanceof api.V2.l$h$d ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 11:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.b5.c) o0).a();
                case 13:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v = o1;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o1 = api.a5.h.$allocate();
                    ((api.a5.h) o1).$init(o0);
                    i2 = api.e.l.yv;
                    o3 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$f) o3).$init(arg1, self, o0);
                    o1 = ((api.a5.e) o1).D(i2, o3);
                    o1 = bridge.Runtime.cast(o1, api.a5.h.class);
                    i3 = api.e.l.Av;
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.V2.l$h$d.class);
                    o2 = ((api.V2.l$h$d) o2).a();
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o2, i3, o4, o5, i6, o7);
                    o3 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$g) o3).$init(arg1, self, o0);
                    arg1 = ((api.a5.b) o1).u(o2, o3);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    i0 = 5000;
                    arg1 = ((api.a5.b) arg1).k(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                case 15:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).Y();
                    ((api.V2.l) arg1).N();
                    block = 26; continue;
                case 16:
                    o0 = api.V2.l$h$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 22; continue; }
                case 17:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v;
                    if (arg1 == null) { block = 19; continue; }
                case 18:
                    ((api.b5.c) arg1).a();
                case 19:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v = o1;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (arg1 == null) { block = 21; continue; }
                case 20:
                    o0 = api.a5.h.$allocate();
                    ((api.a5.h) o0).$init(arg1);
                    iA1 = api.e.l.wv;
                    arg1 = ((api.a5.b) o0).r(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                case 21:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).Y();
                    ((api.V2.l) arg1).N();
                    block = 26; continue;
                case 22:
                    o0 = api.V2.l$h$b.a;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 26; continue; }
                case 23:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v;
                    if (arg1 == null) { block = 25; continue; }
                case 24:
                    ((api.b5.c) arg1).a();
                case 25:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v = o1;
                case 26:
                    return;
            }
        }
    }

    /** d0(LV2/l$g;)V */
    public static void d0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).t;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    iA1 = ((api.V2.l$g) arg1).e();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.e.v1;
                    block = 4; continue;
                case 3:
                    iA1 = api.e.e.u1;
                case 4:
                    ((api.android.widget.ImageView) o0).setImageResource(iA1);
                case 5:
                    return;
            }
        }
    }

    /** e0(Ljava/lang/String;)Le7/E; */
    public static Object e0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "search query";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o1, arg1);
                    arg1 = api.e7.E.a;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** f0()Le7/E; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i2 = api.e.f.m2;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o1).o();
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o2 = "is_collapsing_view_collapsed";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o2, o1);
                    o0 = api.e7.E.a;
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return o0;
            }
        }
    }

    /** g0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;)V */
    public static void g0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).w;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).w(o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setText(arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).w;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).k(arg2);
        return;
    }

    /** j0(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object j0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j) o0).$init(arg1, self);
        iA1 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg2, o1, o0, iA1, o1);
        return arg1;
    }

    /** k0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V */
    public static void k0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA3 = api.V2.l$j.Default;
                    if (arg2 == oA3) { block = 4; continue; }
                case 3:
                    iA2 = api.e.b.B;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg1).setMiddleTitleColorByAttr(iA2);
                    iA2 = api.e.b.B;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg1).setMiddleSummaryColorByAttr(iA2);
                    iA2 = api.e.b.B;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg1).setEndTitleColorByAttr(iA2);
                    block = 5; continue;
                case 4:
                    iA2 = api.e.b.r;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg1).setMiddleTitleColorByAttr(iA2);
                    iA2 = api.e.b.t;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg1).setMiddleSummaryColorByAttr(iA2);
                    iA2 = api.e.b.t;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg1).setEndTitleColorByAttr(iA2);
                case 5:
                    return;
            }
        }
    }

    /** l0(Landroid/app/Activity;Landroid/view/View;)V */
    public static void l0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o4 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k) o4).$init(self);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "RecentActivity Clear all dialog";
        i2 = 0;
        o2 = null;
        o0 = arg1;
        o3 = arg2;
        api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
        return;
    }

    /** m0()Le7/E; */
    public static Object m0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).x;
                        o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).Y();
                        o1 = ((api.V2.l) o1).W();
                        ((api.androidx.activity.result.ActivityResultLauncher) o0).launch(o1);
                        o0 = api.e7.E.a;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.a5.h.$allocate();
                    ((api.a5.h) o1).$init(o0);
                    i0 = api.e.l.wv;
                    o0 = ((api.a5.b) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    ((api.a5.b) o0).y();
                    o0 = api.e7.E.a;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.a2;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.c) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).v = o0;
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).o = o0;
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).t = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).f0();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).Y();
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).r;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).getEditTextView();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.AppCompatEditText) o1).getText();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) o1).$toString();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.V2.l) o0).l0(o1);
                    return;
            }
        }
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onStart();
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    o1 = "search query";
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o2 == null) { block = 10; continue; }
                case 6:
                    o2 = ((api.android.os.BaseBundle) o2).getString(o1);
                    if (o2 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.android.os.Bundle) o0).remove(o1);
                case 9:
                    o0 = o2;
                    block = 12; continue;
                case 10:
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).r;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).g0(o1, o0);
                case 14:
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).s;
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).g0(o1, o0);
                case 16:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).y;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.q) arg2).A(o0);
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    i0 = 0;
                    o0 = null;
                    o1 = "search query";
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.androidx.navigation.NavController) arg2).getPreviousBackStackEntry();
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    arg2 = ((api.androidx.navigation.NavBackStackEntry) arg2).getSavedStateHandle();
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg2 = ((api.androidx.lifecycle.SavedStateHandle) arg2).get(o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    block = 5; continue;
                case 4:
                    arg2 = o0;
                case 5:
                    o2 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (o2 == null) { block = 9; continue; }
                case 6:
                    o2 = ((api.androidx.navigation.NavController) o2).getPreviousBackStackEntry();
                    if (o2 == null) { block = 9; continue; }
                case 7:
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getSavedStateHandle();
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    o3 = "recent_list_state";
                    o2 = ((api.androidx.lifecycle.SavedStateHandle) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.android.os.Parcelable.class);
                    block = 10; continue;
                case 9:
                    o2 = o0;
                case 10:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o3 == null) { block = 14; continue; }
                case 11:
                    o4 = "search query company";
                    o3 = ((api.android.os.BaseBundle) o3).getString(o4);
                    if (o3 == null) { block = 14; continue; }
                case 12:
                    o4 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o4 == null) { block = 14; continue; }
                case 13:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "company:";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.android.os.BaseBundle) o4).putString(o1, o3);
                case 14:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o3 == null) { block = 19; continue; }
                case 15:
                    o3 = ((api.android.os.BaseBundle) o3).getString(o1);
                    if (o3 == null) { block = 19; continue; }
                case 16:
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (arg2 == null) { block = 18; continue; }
                case 17:
                    ((api.android.os.Bundle) arg2).remove(o1);
                case 18:
                    arg2 = o3;
                case 19:
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).p = o1;
                    i1 = api.e.f.x7;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).q = o1;
                    i1 = api.e.f.z8;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).setEnabled(i3);
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).r = o1;
                    i1 = api.e.f.m2;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i1 = api.e.f.k2;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).s = o1;
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).p;
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    o3 = api.N4.N.$allocate();
                    o5 = ((api.android.view.View) arg1).getContext();
                    o6 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o5, o6);
                    i7 = api.e.b.z;
                    i5 = api.y3.c.a(o5, i7);
                    o7 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.p.f(o7, o6);
                    i6 = api.e.b.A;
                    i6 = api.y3.c.a(o7, i6);
                    o7 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$d) o7).$init(o4);
                    ((api.N4.N) o3).$init(o1, i5, i6, o7);
                case 21:
                    i1 = api.e.f.J3;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    o0 = api.l2.Z.$allocate();
                    ((api.l2.Z) o0).$init(self);
                    ((api.android.view.View) o1).setOnClickListener(o0);
                    o0 = o1;
                case 23:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).t = o0;
                    i0 = api.e.f.i7;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    if (arg1 == null) { block = 25; continue; }
                case 24:
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).h0(arg1);
                case 25:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).r;
                    if (arg1 == null) { block = 27; continue; }
                case 26:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).w;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).k(o0);
                case 27:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).Y();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.j.a(o0);
                    o1 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e) o1).$init(self, arg2, o2, o4);
                    ((api.M5.b) arg1).i(o0, o1);
                    o3 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.a.a;
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).r;
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).s;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i0 = api.e.f.v9;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.V5;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.j9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i7 = api.e.f.z8;
                    o7 = api.java.lang.Integer.valueOf(i7);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o7};
                    o0 = api.f7.q.p(o0);
                    o0 = api.e7.t.a(arg1, o0);
                    o7 = api.f7.L.e(o0);
                    i0 = api.e.f.k2;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1};
                    o0 = api.f7.q.p(o0);
                    arg1 = api.e7.t.a(arg1, o0);
                    o8 = api.f7.L.e(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.a) o3).a(o4, o5, o6, o7, o8);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).Y();
                    ((api.V2.l) arg1).l0(arg2);
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        int i0 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).b0();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).a0();
        i0 = ((api.Z4.k) self).$parent$v();
        return i0;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).b0();
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment) self).a0();
        ((api.com.adguard.android.ui.fragment.a) self).$parent$y();
        return;
    }
}
