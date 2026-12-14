package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.UpdateChannelFragment */
public final class UpdateChannelFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$b; */
    public static Object p;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.p = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$n.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$n) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$o) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$p) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.c0.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$q) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$r) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$m) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;)LN4/Q; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).o;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;)LI2/c0; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).I();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).K(arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;LN4/Q;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).o = arg2;
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object F(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).L(arg2, arg3);
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Ljava/lang/String;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).M(arg2);
        return;
    }

    /** H()Ll4/c; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.l4.c.class);
        return o0;
    }

    /** J(Le7/g;)LN2/a; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.e7.g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.N2.a.class);
        return arg1;
    }

    /** L(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k) o0).$init(arg2, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** I()LI2/c0; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.c0.class);
        return o0;
    }

    /** K(Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).I();
        ((api.I2.c0) o0).k(arg1);
        return;
    }

    /** M(Ljava/lang/String;)V */
    public static void M(Object self, Object arg1) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l) o4).$init(arg1, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Back up settings";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(arg1, arg2, arg3);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = -1;
                    if (arg2 == i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (arg3 == null) { block = 11; continue; }
                case 5:
                    o3 = ((api.android.content.Intent) arg3).getData();
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    oA2 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).H();
                    o5 = ((api.l4.c) oA2).e(o3);
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg2 = 1911;
                    if (arg1 != arg2) { block = 11; continue; }
                case 10:
                    oA1 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$c.$allocate();
                    arg2 = 0;
                    oA2 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$c) oA1).$init(oA2);
                    arg3 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$d) arg3).$init(self);
                    o0 = api.e7.k.NONE;
                    o2 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$e) o2).$init(arg3);
                    arg3 = api.e7.h.a(o0, o2);
                    o0 = api.N2.a.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    o2 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$f) o2).$init(arg3);
                    o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$g) o4).$init(oA2, arg3);
                    oA1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o0, o2, o4, oA1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.J(oA1);
                    o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$h) o4).$init(self);
                    o0 = self;
                    api.b2.x.k(o0, o1, o2, o3, o4, o5);
                case 11:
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
        iA3 = api.e.g.o2;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.z9;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
        i0 = api.e.l.U4;
        ((api.android.widget.TextView) arg2).setText(i0);
        iA2 = api.e.f.U7;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
        arg2 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).I();
        arg2 = ((api.I2.c0) arg2).f();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$i) o1).$init(self, arg1);
        arg1 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$j) arg1).$init(o1);
        ((api.g5.l) arg2).observe(o0, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).I();
        ((api.I2.c0) arg1).i();
        return;
    }
}
