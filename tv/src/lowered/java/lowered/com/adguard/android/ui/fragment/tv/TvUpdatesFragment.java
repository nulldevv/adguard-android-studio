package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvUpdatesFragment */
public final class TvUpdatesFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$a; */
    public static Object m;
    /** LF2/a; */
    public static Object n;
    /** Lm6/g; */
    public Object j;
    /** LF4/a; */
    public Object k;
    /** Landroid/animation/Animator; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.m = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.n = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$p.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$p) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$q) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$r) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.t.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$s) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$t) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).j = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;[Landroid/view/View;Landroid/view/View;LB6/a;)V */
    public static void r(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) arg1).y(arg2, arg3, arg4);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) arg1).A(arg2);
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)V */
    public static void t(Object arg1) throws Throwable {
        ((api.G3.b) arg1).dismiss();
        return;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) arg1).B(arg2);
        return;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)LF4/a; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) arg1).k;
        return arg1;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)Lb2/t; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) arg1).C();
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Lb2/t$e;)Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) arg1).G(arg2);
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;[Landroid/view/View;Landroid/view/View;LB6/a;ILjava/lang/Object;)V */
    public static void z(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) arg1).y(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** A(Landroid/view/View;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i1 = 0x60000;
                    ((api.android.view.ViewGroup) o0).setDescendantFocusability(i1);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setFocusable(i0);
                    ((api.android.view.View) arg1).setFocusableInTouchMode(i0);
                    ((api.android.view.View) arg1).setClickable(i0);
                    return;
            }
        }
    }

    /** B(Landroid/view/View;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i1 = 0x40000;
                    ((api.android.view.ViewGroup) o0).setDescendantFocusability(i1);
                case 2:
                    i0 = 1;
                    ((api.android.view.View) arg1).setFocusable(i0);
                    ((api.android.view.View) arg1).setFocusableInTouchMode(i0);
                    ((api.android.view.View) arg1).setClickable(i0);
                    return;
            }
        }
    }

    /** C()Lb2/t; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.t.class);
        return o0;
    }

    /** D(Lb2/t$e;)Z */
    public static int D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.t$e) arg1).c();
                    o1 = api.b2.t$c$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.b2.t$e) arg1).b();
                    o1 = api.b2.t$b$b.a;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.b2.t$e) arg1).d();
                    o0 = api.b2.t$d$a.a;
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** E(Lb2/t$e;)Z */
    public static int E(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.b2.t$e) arg1).a();
        iA1 = (arg1 instanceof api.b2.t$a$d ? 1 : 0);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** F(Landroid/view/View;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i0 = 0;
        o10 = arg1;
        i0 = api.e.e.M0;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o11 = o0;
        o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.widget.ConstraintLayout.class);
        i0 = api.e.e.H0;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o12 = o0;
        o12 = bridge.Runtime.cast(o12, api.androidx.constraintlayout.widget.ConstraintLayout.class);
        i0 = api.e.e.y0;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o13 = o0;
        o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.widget.ConstraintLayout.class);
        i0 = api.e.e.O0;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o8 = o0;
        o8 = bridge.Runtime.cast(o8, api.android.widget.TextView.class);
        i0 = api.e.e.N0;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o9 = o0;
        o9 = bridge.Runtime.cast(o9, api.android.widget.TextView.class);
        i0 = api.e.e.J0;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o14 = o0;
        o14 = bridge.Runtime.cast(o14, api.android.widget.TextView.class);
        i0 = api.e.e.I0;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o15 = o0;
        o15 = bridge.Runtime.cast(o15, api.android.widget.TextView.class);
        i0 = api.e.e.d;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o16 = o0;
        o16 = bridge.Runtime.cast(o16, api.android.widget.Button.class);
        i0 = api.e.e.v1;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o17 = o0;
        o17 = bridge.Runtime.cast(o17, api.android.widget.Button.class);
        i0 = api.e.e.x0;
        o0 = ((api.android.view.View) o10).findViewById(i0);
        o18 = o0;
        o18 = bridge.Runtime.cast(o18, api.android.widget.Button.class);
        o7 = api.F4.b.$allocate();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.F4.b) o7).$init(o0);
        o6 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Updating;
        o5 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g.$allocate();
        o0 = o5;
        o1 = self;
        o2 = o12;
        o3 = o13;
        o4 = o11;
        o10 = o5;
        o5 = o8;
        o19 = o15;
        o15 = o6;
        o6 = arg1;
        o20 = o14;
        o14 = o7;
        o7 = o9;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        o10 = ((api.F4.b) o14).a(o15, o10);
        o14 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Downloading;
        o15 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h.$allocate();
        o0 = o15;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        o10 = ((api.F4.b) o10).a(o14, o15);
        o14 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.FilterErrorAppUpdateNotAvailable;
        o15 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$i.$allocate();
        o0 = o15;
        o2 = o11;
        o4 = o12;
        o5 = o20;
        o7 = o19;
        o8 = o16;
        o9 = o17;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$i) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
        o10 = ((api.F4.b) o10).a(o14, o15);
        o14 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.FilterErrorAppUpdateAvailable;
        o15 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j.$allocate();
        o0 = o15;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
        o10 = ((api.F4.b) o10).a(o14, o15);
        o14 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.AppUpdateAvailable;
        o15 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$k.$allocate();
        o0 = o15;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$k) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
        o10 = ((api.F4.b) o10).a(o14, o15);
        o14 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.AppUpdateDownloaded;
        o15 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l.$allocate();
        o0 = o15;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
        o10 = ((api.F4.b) o10).a(o14, o15);
        o14 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.AppUpdateDownloadError;
        o15 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m.$allocate();
        o0 = o15;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
        o10 = ((api.F4.b) o10).a(o14, o15);
        o14 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.SomeUpdatesNotInstalled;
        o15 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$n.$allocate();
        o0 = o15;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$n) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
        o0 = ((api.F4.b) o10).a(o14, o15);
        o7 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Done;
        o8 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$o.$allocate();
        o1 = o8;
        o2 = self;
        o3 = o11;
        o5 = o13;
        o6 = o18;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$o) o1).$init(o2, o3, o4, o5, o6);
        o0 = ((api.F4.b) o0).a(o7, o8);
        o0 = ((api.F4.b) o0).b();
        o1 = self;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) o1).k = o0;
        return;
    }

    /** G(Lb2/t$e;)Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b; */
    public static Object G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.n;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Received configuration = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.a) o0).debug(o1);
                    i0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).D(arg1);
                    i1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).E(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.FilterErrorAppUpdateNotAvailable;
                    block = 16; continue;
                case 3:
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.FilterErrorAppUpdateAvailable;
                    block = 16; continue;
                case 6:
                    if (i0 != 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.b2.t$e) arg1).a();
                    i1 = (o1 instanceof api.b2.t$a$d ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.AppUpdateAvailable;
                    block = 16; continue;
                case 9:
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.b2.t$e) arg1).a();
                    i1 = (o1 instanceof api.b2.t$a$b ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.SomeUpdatesNotInstalled;
                    block = 16; continue;
                case 12:
                    if (i0 != 0) { block = 15; continue; }
                case 13:
                    arg1 = ((api.b2.t$e) arg1).a();
                    iA1 = (arg1 instanceof api.b2.t$a$a ? 1 : 0);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Done;
                    block = 16; continue;
                case 15:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Done;
                case 16:
                    return arg1;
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
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.x;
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
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.Animator) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).l = o0;
                    ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).k = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Updating;
                    ((api.F4.a) o0).a(o1);
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).C();
                    ((api.b2.t) o0).j();
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).F(arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).C();
        arg1 = ((api.b2.t) arg1).h();
        arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.e(arg2, o0);
        o1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$d) o1).$init(self);
        o2 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$f) o2).$init(o1);
        ((api.c4.h) arg1).observe(arg2, o2);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).C();
        arg1 = ((api.b2.t) arg1).g();
        arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        api.kotlin.jvm.internal.p.e(arg2, o0);
        o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$e) o0).$init(self);
        o1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$f) o1).$init(o0);
        ((api.c4.h) arg1).observe(arg2, o1);
        return;
    }

    /** y([Landroid/view/View;Landroid/view/View;LB6/a;)V */
    public static void y(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.Animator) o0).cancel();
                case 2:
                    o1 = api.d4.a.a;
                    o4 = new api.android.view.View[] {(api.android.view.View) arg2};
                    o6 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c) o6).$init(arg1, self, arg2, arg3);
                    i7 = 10;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    arg1 = api.d4.a.p(o1, o2, i3, o4, i5, o6, i7, o8);
                    ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment) self).l = arg1;
                    return;
            }
        }
    }
}
