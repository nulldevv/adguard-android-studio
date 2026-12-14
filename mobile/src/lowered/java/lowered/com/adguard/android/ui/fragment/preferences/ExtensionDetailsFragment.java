package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment */
public final class ExtensionDetailsFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$a; */
    public static Object p;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** LA2/b; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.p = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$o.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$o) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$p) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$q) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.u.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$r) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$s) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$n) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;Ljava/lang/String;LI2/u$a;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.Q(arg1, arg2, arg3, arg4);
        return;
    }

    /** C(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lt7/a;Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.U(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;ILandroid/view/View;)V */
    public static void D(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.O(arg1, arg2, arg3, arg4);
        return;
    }

    /** E(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lt7/a;Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment.S(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;)LF5/f; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) arg1).K();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;)LI2/u; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) arg1).M();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;LA2/b;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) arg1).o = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;Landroid/view/View;LC5/b;)V */
    public static void I(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) arg1).P(arg2, arg3);
        return;
    }

    /** K()LF5/f; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.f.class);
        return o0;
    }

    /** O(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;Ljava/lang/String;ILandroid/view/View;)V */
    public static void O(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        arg4 = "$this_setUpUrlViewOrHide";
        api.kotlin.jvm.internal.p.g(arg1, arg4);
        arg4 = "$url";
        api.kotlin.jvm.internal.p.g(arg2, arg4);
        arg4 = api.g5.a.a;
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        ((api.g5.a) arg4).a(o0, arg1, arg2, arg3);
        return;
    }

    /** P(Landroid/view/View;LC5/b;)V */
    public static void P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.C5.b) arg2).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.u$a.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.i.b(self, i0, o2, iA1, o2);
                    return;
                case 2:
                    o3 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k) o3).$init(arg1, o1, self, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).o;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    ((api.t7.a) o3).invoke();
                case 4:
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).o;
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    ((api.A2.b) arg2).c();
                case 6:
                    arg2 = ((api.I2.u$a) o1).b();
                    arg2 = ((api.C.a) arg2).d();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).K();
                    arg2 = ((api.C.c) arg2).g(o3);
                    i3 = api.e.f.z9;
                    o3 = ((api.android.view.View) arg1).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    ((api.android.widget.TextView) o3).setText(arg2);
                    i3 = api.e.f.l2;
                    o3 = ((api.android.view.View) arg1).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    ((api.android.widget.TextView) o3).setText(arg2);
                case 9:
                    i3 = api.e.f.A6;
                    o3 = ((api.android.view.View) arg1).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o3).setMiddleTitle(arg2);
                    o4 = ((api.I2.u$a) o1).b();
                    i4 = ((api.C.a) o4).b();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o3).setCheckedQuietly(i4);
                    o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$g) o4).$init(self, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o3).setOnSwitchCheckedChangeListener(o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o3).setSwitchTalkback(arg2);
                    api.kotlin.jvm.internal.p.d(o3);
                    arg2 = ((api.I2.u$a) o1).a();
                    api.X4.b.h(o3, arg2);
                    iA2 = api.e.f.N5;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o3 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o3);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class);
                    i4 = api.e.l.d6;
                    i5 = api.e.l.e6;
                    o6 = ((api.I2.u$a) o1).b();
                    o6 = ((api.C.a) o6).d();
                    o6 = ((api.C.c) o6).d();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).N(arg2, i4, i5, o6);
                    iA2 = api.e.f.j3;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    api.kotlin.jvm.internal.p.f(arg2, o3);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class);
                    i4 = api.e.l.o6;
                    i5 = api.e.l.p6;
                    o6 = ((api.I2.u$a) o1).b();
                    o6 = ((api.C.a) o6).d();
                    o6 = ((api.C.c) o6).c();
                    i7 = api.android.webkit.URLUtil.isNetworkUrl(o6);
                    if (i7 == 0) { block = 11; continue; }
                case 10:
                    o2 = o6;
                case 11:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).N(arg2, i4, i5, o2);
                    iA2 = api.e.f.N9;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    api.kotlin.jvm.internal.p.f(arg2, o3);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class);
                    i2 = api.e.l.l6;
                    i4 = api.e.l.m6;
                    o5 = ((api.I2.u$a) o1).b();
                    o5 = ((api.C.a) o5).d();
                    o5 = ((api.C.c) o5).l();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).N(arg2, i2, i4, o5);
                    iA2 = api.e.f.C3;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    o2 = ((api.android.view.View) arg1).getContext();
                    o4 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o2, o4);
                    o4 = ((api.I2.u$a) o1).b();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).L(o2, o4);
                    ((api.android.widget.TextView) arg2).setText(o2);
                    arg2 = ((api.I2.u$a) o1).b();
                    arg2 = ((api.C.a) arg2).d();
                    arg2 = ((api.C.c) arg2).j();
                    if (arg2 == null) { block = 15; continue; }
                case 12:
                    o2 = ((api.I2.u$a) o1).b();
                    o2 = ((api.C.a) o2).d();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).K();
                    o2 = ((api.C.c) o2).g(o4);
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    o2 = arg2;
                case 14:
                    i4 = api.e.f.k3;
                    o4 = ((api.android.view.View) arg1).findViewById(i4);
                    o5 = api.W1.m0.$allocate();
                    ((api.W1.m0) o5).$init(self, arg2, o1);
                    ((api.android.view.View) o4).setOnClickListener(o5);
                    iA2 = api.e.f.X7;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    api.kotlin.jvm.internal.p.f(arg2, o3);
                    o4 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$h) o4).$init(self, o1);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).R(arg2, o2, o4);
                    iA2 = api.e.f.N2;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    api.kotlin.jvm.internal.p.f(arg2, o3);
                    o3 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$i) o3).$init(self, o1);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).T(arg2, o2, o3);
                case 15:
                    iA2 = api.e.f.u7;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    o1 = api.h5.a.a;
                    i2 = 1;
                    o2 = new api.android.view.View[i2];
                    ((Object[]) o2)[i0] = arg2;
                    i0 = api.e.f.u2;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    i3 = api.e.f.m2;
                    arg1 = ((api.android.view.View) arg1).findViewById(i3);
                    o4 = new api.android.view.View[] {(api.android.view.View) o0, (api.android.view.View) arg1};
                    o6 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$j) o6).$init(arg2);
                    i3 = 1;
                    i5 = 1;
                    ((api.h5.a) o1).o(o2, i3, o4, i5, o6);
                    return;
            }
        }
    }

    /** Q(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;Ljava/lang/String;LI2/u$a;Landroid/view/View;)V */
    public static void Q(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg4);
                    arg4 = "$extensionBaseName";
                    api.kotlin.jvm.internal.p.g(arg2, arg4);
                    arg4 = "$configuration";
                    api.kotlin.jvm.internal.p.g(arg3, arg4);
                    iA3 = api.e.f.q;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "extension_key";
                    ((api.android.os.BaseBundle) o0).putString(o1, arg2);
                    arg2 = ((api.I2.u$a) arg3).b();
                    arg2 = ((api.C.a) arg2).d();
                    arg2 = ((api.C.c) arg2).o();
                    arg3 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.p.b(arg2, arg3);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.I2.v$e.Userstyle;
                    block = 3; continue;
                case 2:
                    arg2 = api.I2.v$e.Userscript;
                case 3:
                    arg3 = "extension_type";
                    ((api.android.os.Bundle) o0).putSerializable(arg3, arg2);
                    arg2 = api.e7.E.a;
                    ((api.Z4.k) arg1).o(iA3, o0);
                    return;
            }
        }
    }

    /** S(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lt7/a;Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i6 = 0, i7 = 0;
        o0 = "$activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "$extensionName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "$payload";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$l) o5).$init(arg2, arg3, arg4);
        i6 = 4;
        i7 = 0;
        o7 = null;
        o2 = "Reinstall extension";
        i3 = 0;
        o3 = null;
        o1 = arg1;
        o4 = arg5;
        api.C4.c.b(o1, o2, o3, o4, o5, i6, o7);
        return;
    }

    /** U(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lt7/a;Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;Landroid/view/View;)V */
    public static void U(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i6 = 0, i7 = 0;
        o0 = "$activity";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "$extensionName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "$payload";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o5 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m) o5).$init(arg2, arg3, arg4);
        i6 = 4;
        i7 = 0;
        o7 = null;
        o2 = "Remove extension";
        i3 = 0;
        o3 = null;
        o1 = arg1;
        o4 = arg5;
        api.C4.c.b(o1, o2, o3, o4, o5, i6, o7);
        return;
    }

    /** J(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)V */
    public static void J(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 6; continue; }
                case 1:
                    i0 = api.N8.o.y(arg4);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = api.N8.o.y(arg1);
                    i0 = i0 ^ 1;
                    i1 = 10;
                    o2 = "append(...)";
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.lang.Appendable) arg1).append(i1);
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    o0 = ((api.java.lang.Appendable) o0).append(i1);
                    api.kotlin.jvm.internal.p.f(o0, o2);
                case 5:
                    oA3 = ((api.android.content.Context) arg2).getString(arg3);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(oA3, o0);
                    i0 = api.e.b.r;
                    arg2 = api.g.o.b(oA3, arg2, i0);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    api.kotlin.jvm.internal.p.f(arg1, o2);
                    arg1 = ((api.java.lang.Appendable) arg1).append(i1);
                    api.kotlin.jvm.internal.p.f(arg1, o2);
                    ((api.java.lang.Appendable) arg1).append(arg4);
                case 6:
                    return;
            }
        }
    }

    /** L(Landroid/content/Context;LC/a;)Ljava/lang/CharSequence; */
    public static Object L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o0).$init();
                    o1 = ((api.C.a) arg2).d();
                    o1 = ((api.C.c) o1).o();
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = api.e.l.k6;
                    block = 3; continue;
                case 2:
                    i1 = api.e.l.j6;
                case 3:
                    i2 = api.e.l.i6;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getString(i1);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).J(o0, arg1, i2, o1);
                    i1 = api.e.l.V5;
                    o2 = ((api.C.a) arg2).d();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).K();
                    o2 = ((api.C.c) o2).f(o3);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).J(o0, arg1, i1, o2);
                    i1 = api.e.l.q6;
                    o2 = ((api.C.a) arg2).d();
                    o2 = ((api.C.c) o2).n();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).J(o0, arg1, i1, o2);
                    i1 = api.e.l.n6;
                    l2 = ((api.C.a) arg2).c();
                    i4 = 4;
                    o2 = api.android.text.format.DateUtils.formatDateTime(arg1, l2, i4);
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).J(o0, arg1, i1, o2);
                    i1 = api.e.l.U5;
                    o2 = ((api.C.a) arg2).d();
                    o3 = ((api.C.c) o2).e();
                    i2 = 0;
                    o2 = null;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = ", ";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o3 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    block = 6; continue;
                case 5:
                    o3 = o2;
                case 6:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).J(o0, arg1, i1, o3);
                    i1 = api.e.l.f6;
                    arg2 = ((api.C.a) arg2).d();
                    o3 = ((api.C.c) arg2).i();
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = ", ";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o2 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                case 8:
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).J(o0, arg1, i1, o2);
                    return o0;
            }
        }
    }

    /** M()LI2/u; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.u.class);
        return o0;
    }

    /** N(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;IILjava/lang/String;)V */
    public static void N(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 3; continue; }
                case 1:
                    arg4 = api.x3.v.e(arg4);
                    arg4 = bridge.Runtime.cast(arg4, api.java.lang.String.class);
                    if (arg4 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) arg1).getContext();
                    oA2 = ((api.android.content.Context) o0).getString(arg2);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(oA2, o0);
                    oA2 = api.g.o.a(oA2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg1).setMiddleTitle(oA2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg1).setMiddleSummary(arg4);
                    oA2 = api.W1.n0.$allocate();
                    ((api.W1.n0) oA2).$init(arg1, arg4, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(oA2);
                    oA2 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$e) oA2).$init(arg1, arg4, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg1).setMiddleIconClickListener(oA2);
                    oA2 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$f) oA2).$init(arg1, arg4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI) arg1).setEndIconClickListener(oA2);
                    block = 4; continue;
                case 3:
                    arg2 = 1;
                    arg3 = 0;
                    oA3 = null;
                    iA4 = 0;
                    arg4 = null;
                    api.W4.r.b(arg1, iA4, arg2, oA3);
                case 4:
                    return;
            }
        }
    }

    /** R(Landroid/view/View;Ljava/lang/String;Lt7/a;)V */
    public static void R(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.W1.p0.$allocate();
                    ((api.W1.p0) o1).$init(o0, arg2, arg3, self);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** T(Landroid/view/View;Ljava/lang/String;Lt7/a;)V */
    public static void T(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.W1.o0.$allocate();
                    ((api.W1.o0) o1).$init(o0, arg2, arg3, self);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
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
        iA3 = api.e.g.H0;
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
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.b) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).o = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o2 = "extension_key";
                    o0 = ((api.android.os.BaseBundle) o0).getString(o2);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).M();
                    ((api.I2.u) o2).g(o0);
                    o0 = api.e7.E.a;
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    i2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.i.b(self, i0, o1, i2, o1);
                case 6:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.androidx.navigation.NavController) arg2).getCurrentBackStackEntry();
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    arg2 = ((api.androidx.navigation.NavBackStackEntry) arg2).getSavedStateHandle();
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    o0 = "extension_result_name";
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) arg2).getLiveData(o0);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$b) o2).$init(self, arg2);
                    arg2 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$d) arg2).$init(o2);
                    ((api.androidx.lifecycle.LiveData) o0).observe(o1, arg2);
                case 4:
                    iA2 = api.e.f.m2;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    o1 = api.e7.t.a(o0, o1);
                    o1 = api.f7.L.e(o1);
                    i2 = api.e.f.z9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.A6;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o2 = api.f7.q.p(o2);
                    o0 = api.e7.t.a(o0, o2);
                    o0 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg2).i(o1, o0);
                    iA2 = api.e.f.u2;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o0 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = 0;
                    o0 = null;
                    o0 = new api.android.view.View[i0];
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    api.W4.o.h(arg2, o0, o2, i1, o2);
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment) self).M();
                    arg2 = ((api.I2.u) arg2).e();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$c) o1).$init(self, arg1);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$d) arg1).$init(o1);
                    ((api.g5.l) arg2).observe(o0, arg1);
                    return;
            }
        }
    }
}
