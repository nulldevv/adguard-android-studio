package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.FeedbackFragment */
public final class FeedbackFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$a; */
    public static Object v;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object o;
    /** LJ5/a; */
    public Object p;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object q;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object r;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI; */
    public Object s;
    /** Ljava/util/ArrayList; */
    public Object t;
    /** Lg5/q; */
    public Object u;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.FeedbackFragment.v = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).m = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$j) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).n = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$k) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).o = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).t = o0;
        o0 = api.g5.q.$allocate();
        ((api.g5.q) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).u = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Lcom/adguard/android/management/SupportManager$FeedbackType;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.FeedbackFragment.P(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) arg1).q;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) arg1).r;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) arg1).s;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)Lcom/adguard/android/management/SupportManager; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) arg1).L();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Lcom/adguard/android/management/SupportManager$b;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) arg1).O(arg2);
        return;
    }

    /** J()La1/a; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.a.class);
        return o0;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Lcom/adguard/android/management/SupportManager$FeedbackType;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        arg3 = "$feedbackType";
        api.kotlin.jvm.internal.p.g(arg2, arg3);
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) arg1).Q(arg2);
        return;
    }

    /** H(Lcom/adguard/android/management/SupportManager$FeedbackType;)I */
    public static int H(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.gs;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.l.Zr;
                case 5:
                    return iA1;
            }
        }
    }

    /** I(Lcom/adguard/android/management/SupportManager$FeedbackType;)I */
    public static int I(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.hs;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.l.as;
                case 5:
                    return iA1;
            }
        }
    }

    /** K(Lcom/adguard/android/management/SupportManager$FeedbackType;)I */
    public static int K(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.is;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.l.bs;
                case 5:
                    return iA1;
            }
        }
    }

    /** L()Lcom/adguard/android/management/SupportManager; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.SupportManager.class);
        return o0;
    }

    /** M(Lcom/adguard/android/management/SupportManager$FeedbackType;)I */
    public static int M(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.e.s0;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.e.r2;
                case 5:
                    return iA1;
            }
        }
    }

    /** N(Lcom/adguard/android/management/SupportManager$FeedbackType;)I */
    public static int N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.js;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.l.cs;
                case 5:
                    return iA1;
            }
        }
    }

    /** O(Lcom/adguard/android/management/SupportManager$b;)V */
    public static void O(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$b.StandBy;
                    ((api.J5.a) o0).a(o1);
                case 2:
                    o0 = api.com.adguard.android.management.SupportManager$b$c.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    o2 = "messageInput";
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).r;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    api.kotlin.jvm.internal.p.x(o2);
                    block = 6; continue;
                case 5:
                    o1 = arg1;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).v();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).t();
                    arg1 = api.a5.h.$allocate();
                    ((api.a5.h) arg1).$init(o1);
                    i0 = api.e.l.fs;
                    arg1 = ((api.a5.b) arg1).r(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                    block = 14; continue;
                case 7:
                    o0 = api.com.adguard.android.management.SupportManager$b$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = api.com.adguard.android.management.SupportManager$b$b.a;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 14; continue; }
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).r;
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.p.x(o2);
                    block = 13; continue;
                case 12:
                    o1 = arg1;
                case 13:
                    iA1 = api.e.l.zf;
                    i0 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).y(iA1, i0);
                case 14:
                    return;
            }
        }
    }

    /** Q(Lcom/adguard/android/management/SupportManager$FeedbackType;)V */
    public static void Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).r;
                    o1 = "messageInput";
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.x(o1);
                    o0 = o2;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).v();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).q;
                    o3 = "emailInput";
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.x(o3);
                    o0 = o2;
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "";
                case 6:
                    i4 = api.x3.v.f(o0);
                    i5 = 1;
                    if (i4 != 0) { block = 11; continue; }
                case 7:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).q;
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.p.x(o3);
                    block = 10; continue;
                case 9:
                    o2 = arg1;
                case 10:
                    iA1 = api.e.l.ds;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).y(iA1, i5);
                    return;
                case 11:
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).q;
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    api.kotlin.jvm.internal.p.x(o3);
                    o4 = o2;
                case 13:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).v();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).r;
                    if (o3 != null) { block = 15; continue; }
                case 14:
                    api.kotlin.jvm.internal.p.x(o1);
                    o3 = o2;
                case 15:
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).getTrimmedText();
                    if (o3 == null) { block = 24; continue; }
                case 16:
                    i4 = api.N8.o.y(o3);
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    block = 24; continue;
                case 18:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).p;
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    o4 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$b.ActivationInProgress;
                    ((api.J5.a) o1).a(o4);
                case 20:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).L();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).s;
                    if (o4 != null) { block = 22; continue; }
                case 21:
                    o4 = "sendLogs";
                    api.kotlin.jvm.internal.p.x(o4);
                    block = 23; continue;
                case 22:
                    o2 = o4;
                case 23:
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) o2).isChecked();
                    ((api.com.adguard.android.management.SupportManager) o1).l(o0, o3, i2, arg1);
                    return;
                case 24:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).r;
                    if (arg1 != null) { block = 26; continue; }
                case 25:
                    api.kotlin.jvm.internal.p.x(o1);
                    block = 27; continue;
                case 26:
                    o2 = arg1;
                case 27:
                    iA1 = api.e.l.es;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).y(iA1, i5);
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
        iA3 = api.e.g.P1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).A();
        o1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).t;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).u;
        ((api.g5.q) o0).p();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).u;
        ((api.g5.q) o0).k();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 16; continue; }
                case 1:
                    o1 = "feedback_type_key";
                    iA2 = ((api.android.os.BaseBundle) arg2).getInt(o1);
                    o1 = api.com.adguard.android.management.SupportManager$FeedbackType.Companion;
                    i2 = 2;
                    arg2 = api.x5.e$a.ofOrNull$default(o1, iA2, o0, i2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.android.management.SupportManager$FeedbackType.class);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).u;
                    i3 = 1;
                    api.g5.q.r(o1, o0, i3, o0);
                    i0 = api.e.f.V5;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).M(arg2);
                    ((api.android.widget.ImageView) o0).setImageResource(i1);
                    i0 = api.e.f.z9;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).N(arg2);
                    ((api.android.widget.TextView) o0).setText(i1);
                    i0 = api.e.f.m9;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).K(arg2);
                    ((api.android.widget.TextView) o0).setText(i1);
                    i0 = api.e.f.x7;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i1 = api.e.f.n3;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).J();
                    o5 = ((api.a1.a) o5).P1();
                    if (o5 == null) { block = 6; continue; }
                case 4:
                    o6 = api.java.util.Locale.ROOT;
                    o5 = ((api.java.lang.String) o5).toLowerCase(o6);
                    o6 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(o5, o6);
                    if (o5 == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).setText(o5);
                case 6:
                    o5 = "apply(...)";
                    api.kotlin.jvm.internal.p.f(o1, o5);
                    ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).q = o4;
                    i1 = api.e.f.E6;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).I(arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).setHint(i6);
                    o6 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$c.a;
                    i7 = ((api.java.lang.Enum) arg2).ordinal();
                    i6 = ((int[]) o6)[i7];
                    if (i6 == i3) { block = 12; continue; }
                case 7:
                    if (i6 == i2) { block = 9; continue; }
                case 8:
                    block = 15; continue;
                case 9:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).L();
                    o2 = ((api.com.adguard.android.management.SupportManager) o2).i();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).setText(o2);
                case 11:
                    api.kotlin.jvm.internal.p.d(o4);
                    o2 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$h) o2).$init(self);
                    ((api.p5.c) o4).k(o2);
                    block = 15; continue;
                case 12:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).L();
                    o2 = ((api.com.adguard.android.management.SupportManager) o2).k();
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o4).setText(o2);
                case 14:
                    api.kotlin.jvm.internal.p.d(o4);
                    o2 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$g) o2).$init(self);
                    ((api.p5.c) o4).k(o2);
                case 15:
                    api.kotlin.jvm.internal.p.f(o1, o5);
                    ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).r = o4;
                    i1 = api.e.f.H8;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) o2).setCheckedQuietly(i3);
                    api.kotlin.jvm.internal.p.f(o1, o5);
                    ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).s = o2;
                    i1 = api.e.f.G1;
                    arg1 = ((api.android.view.View) arg1).findViewById(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).H(arg2);
                    ((api.android.widget.TextView) arg1).setText(i1);
                    o1 = api.W1.P0.$allocate();
                    ((api.W1.P0) o1).$init(self, arg2);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                    arg2 = api.J5.b.$allocate();
                    o1 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o1).$init();
                    ((api.J5.b) arg2).$init(o1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$b.StandBy;
                    o2 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$d) o2).$init(o0, self, arg1);
                    arg2 = ((api.J5.b) arg2).a(o1, o2);
                    o2 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$b.ActivationInProgress;
                    o3 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) o3).$init(o0, self, arg1);
                    arg1 = ((api.J5.b) arg2).a(o2, o3);
                    arg1 = ((api.J5.b) arg1).c(o1);
                    ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).p = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).t;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment) self).A();
                    o5 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$f) o5).$init(self);
                    arg2 = api.com.adguard.android.management.SupportManager$b.class;
                    o1 = api.kotlin.jvm.internal.H.b(arg2);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) arg1).add(arg2);
                    return;
                case 16:
                    iA1 = 0;
                    arg1 = null;
                    iA2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.i.b(self, iA1, o0, iA2, o0);
                    return;
            }
        }
    }
}
