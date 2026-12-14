package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a */
public abstract class a {
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$a; */
    public static Object w;
    /** LF2/a; */
    public static Object x;
    public static int y;
    /** Lm6/g; */
    public Object q;
    /** Landroid/view/ViewGroup; */
    public Object r;
    /** Ljava/util/List; */
    public Object s;
    /** Lm6/g; */
    public Object t;
    /** Lm6/g; */
    public Object u;
    /** LQ3/d$a; */
    public Object v;

    /** N()I */
    public abstract int N();

    /** P()V */
    public abstract void P();

    /** S()V */
    public abstract void S();

    /** Z(Landroid/content/Intent;)Z */
    public abstract boolean Z(Object arg1);

    /** dismiss()V */
    public abstract void dismiss();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.w = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x = o0;
        i0 = api.l2.b.K;
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.y = i0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "lazyViewModel";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.Q3.d) self).$init();
        arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(self);
        arg1 = bridge.Runtime.cast(arg1, api.m6.g.class);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).q = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).s = arg1;
        arg1 = api.y2.d.a;
        arg1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$d.$allocate();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$d) arg1).$init(o0);
        arg1 = api.m6.h.a(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).t = arg1;
        arg1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$e.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$e) arg1).$init(o0);
        arg1 = api.m6.h.a(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).u = arg1;
        arg1 = api.Q3.d$a.$allocate();
        i7 = 31;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 1;
        o0 = arg1;
        ((api.Q3.d$a) o0).$init(i1, i2, i3, i4, i5, i6, i7, o8);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).v = arg1;
        return;
    }

    /** A(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;)V */
    public static void A(Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.c0(arg1);
        return;
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;LB6/a;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.K(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;LB6/a;J)V */
    public static void C(Object arg1, Object arg2, long arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.I(arg1, arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;LB6/a;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.J(arg1, arg2);
        return;
    }

    /** E(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;)Z */
    public static int E(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).T();
        return iA0;
    }

    /** H(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;JLB6/a;ILjava/lang/Object;)V */
    public static void H(Object arg1, long arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 6; continue; }
                case 1:
                    iA5 = arg4 & 1;
                    if (iA5 == 0) { block = 3; continue; }
                case 2:
                    arg2 = 300L;
                case 3:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    iA3 = 0;
                    arg3 = null;
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).G(arg2, arg3);
                    return;
                case 6:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA1 = "Super calls with default arguments not supported in this target, function: dismissInternal";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** I(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;LB6/a;J)V */
    public static void I(Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).O();
                    i0 = ((api.I3.a) o0).b();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).r;
                    i1 = 1;
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).O();
                    ((api.I3.a) oA2).k(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).a0();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).F();
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    ((api.B6.a) arg2).invoke();
                case 5:
                    return;
                case 6:
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).O();
                    o2 = ((api.I3.a) o2).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Dismissing the \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\' dialog";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.a) o0).debug(o2);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).O();
                    ((api.I3.a) o0).k(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).Q();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).M();
                    o0 = api.androidx.core.view.ViewCompat.animate(o0);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).M();
                    i1 = ((api.android.view.View) o1).getHeight();
                    i1 = Float.floatToRawIntBits((float) i1);
                    o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).translationY(Float.intBitsToFloat(i1));
                    oA2 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).setDuration(arg3);
                    oA3 = api.A3.c.$allocate();
                    ((api.A3.c) oA3).$init(arg1, arg2);
                    arg1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA2).withEndAction(oA3);
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg1).start();
                    return;
            }
        }
    }

    /** J(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;LB6/a;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.android.app.Activity) arg1).getWindow();
        o0 = ((api.android.view.Window) o0).getDecorView();
        o0 = api.androidx.core.view.ViewCompat.animate(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).alpha(Float.intBitsToFloat(i1));
        l1 = 200L;
        o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).setDuration(l1);
        o1 = api.A3.d.$allocate();
        ((api.A3.d) o1).$init(arg1, arg2);
        arg1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).withEndAction(o1);
        ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg1).start();
        return;
    }

    /** K(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;LB6/a;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).F();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.B6.a) arg2).invoke();
                case 2:
                    return;
            }
        }
    }

    /** c0(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;)V */
    public static void c0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).T();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).O();
                    o1 = ((api.I3.a) o1).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Dialog inflater isn\'t configured within timeout, opening anyway: name=\'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.a) o0).warn(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) arg1).U();
                    return;
            }
        }
    }

    /** u()Lp2/e; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).t;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.e.class);
        return o0;
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).V();
                case 1:
                    try {
                        ((api.android.app.Activity) self).finishAfterTransition();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    o2 = "The exception caught while closing the dialog window";
                    ((api.F2.a) o1).warn(o2, o0);
                case 4:
                    i0 = 0x10a0000;
                    i1 = 0;
                    o1 = null;
                    ((api.android.app.Activity) self).overridePendingTransition(i0, i1);
                    return;
            }
        }
    }

    /** G(JLB6/a;)V */
    public static void G(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.A3.a.$allocate();
        ((api.A3.a) o0).$init(self, arg2, arg1);
        ((api.android.app.Activity) self).runOnUiThread(o0);
        return;
    }

    /** L()Lz3/d; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).u;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.z3.d.class);
        return o0;
    }

    /** M()Landroid/view/ViewGroup; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).r;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "dialogLayout";
                    api.kotlin.jvm.internal.p.w(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** O()LI3/a; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).q;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I3.a.class);
        return o0;
    }

    /** Q()V */
    public static void Q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input_method";
                    o0 = ((api.android.content.Context) self).getSystemService(o0);
                    i1 = (o0 instanceof api.android.view.inputmethod.InputMethodManager ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.inputmethod.InputMethodManager.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.android.app.Activity) self).getCurrentFocus();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.android.view.View) o1).getWindowToken();
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.inputmethod.InputMethodManager) o0).hideSoftInputFromWindow(o1, i2);
                case 7:
                    return;
            }
        }
    }

    /** R(Z)V */
    public static void R(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = ((api.android.app.Activity) self).getWindow();
                    i0 = 0x4000000;
                    ((api.android.view.Window) oA1).clearFlags(i0);
                    i0 = -2147483648;
                    ((api.android.view.Window) oA1).addFlags(i0);
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.Window) oA1).setStatusBarColor(i0);
                    o0 = ((api.android.view.Window) oA1).getDecorView();
                    i1 = 4;
                    ((api.android.view.View) o0).setSystemUiVisibility(i1);
                    i0 = 1024;
                    ((api.android.view.Window) oA1).setFlags(i0, i0);
                    arg1 = 1;
                    ((api.android.app.Activity) self).requestWindowFeature(arg1);
                    return;
            }
        }
    }

    /** T()Z */
    public static int T(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    i0 = ((api.I3.a) o0).b();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    i0 = ((api.I3.a) o0).i();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    i0 = ((api.I3.a) o0).h();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).U();
                    return i1;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** U()V */
    public static void U(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).a0();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    i0 = ((api.I3.a) o0).c();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).R(i0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).N();
                    ((api.Q3.d) self).setContentView(i0);
                    i0 = api.l2.e.z;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).S();
                    o0 = ((api.android.app.Activity) self).getActionBar();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.ActionBar) o0).hide();
                case 2:
                    return;
            }
        }
    }

    /** V()V */
    public static void V(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o1 = "dialog_source_view_hash";
                    i0 = ((api.android.content.Intent) o0).hasExtra(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).L();
                    o2 = ((api.android.app.Activity) self).getIntent();
                    i3 = 0;
                    o3 = null;
                    i2 = ((api.android.content.Intent) o2).getIntExtra(o1, i3);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.z3.d) o0).b(o2);
                    o0 = ((api.android.app.Activity) self).getIntent();
                    ((api.android.content.Intent) o0).removeExtra(o1);
                    return;
            }
        }
    }

    /** W(Landroid/view/ViewGroup;)V */
    public static void W(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).r = arg1;
        return;
    }

    /** X()Z */
    public static int X(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.app.Activity) self).getIntent();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o3 = "dialog_theme";
                    i1 = ((api.android.content.Intent) o1).getIntExtra(o3, i2);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.java.lang.Integer) o1).intValue();
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).Y(i0);
                    block = 9; continue;
                case 6:
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i3 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.y;
                    i4 = 1;
                    i1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i3, o0, i4);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.android.util.TypedValue) o0).data;
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).Y(i0);
                    block = 9; continue;
                case 8:
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o4 = "Can\'t resolve the ";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    o3 = " attribute, finish and return";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.a) o0).warn(o1);
                case 9:
                    return i2;
            }
        }
    }

    /** Y(I)Z */
    public static int Y(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setTheme(arg1);
                    arg1 = api.l2.b.L;
                    arg1 = api.B2.j.a(self, arg1);
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
                    ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).$init();
                    oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).setThemeOverlay(arg1);
                    oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) oA1).build();
                    api.com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(self, oA1);
                case 3:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).s;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).u();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).s;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.p2.e$a.b(o0, o1, i4, i2, o3);
                    return;
            }
        }
    }

    /** b0()V */
    public static void b0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).T();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).s;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).u();
                    o6 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$f) o6).$init(self);
                    o2 = api.I3.b.class;
                    o2 = api.kotlin.jvm.internal.G.b(o2);
                    i3 = 1;
                    i4 = 1;
                    i5 = 1;
                    o1 = ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
                    ((api.java.util.Collection) o0).add(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).s;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).u();
                    o6 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$g) o6).$init(self);
                    o2 = api.I3.m.class;
                    o2 = api.kotlin.jvm.internal.G.b(o2);
                    o1 = ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
                    ((api.java.util.Collection) o0).add(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).s;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).u();
                    o6 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$h.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$h) o6).$init(self);
                    o2 = api.I3.h.class;
                    o2 = api.kotlin.jvm.internal.G.b(o2);
                    o1 = ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
                    ((api.java.util.Collection) o0).add(o1);
                    o0 = ((api.android.app.Activity) self).getWindow();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.A3.b.$allocate();
                    ((api.A3.b) o1).$init(self);
                    l2 = 5000L;
                    ((api.android.view.View) o0).postDelayed(o1, l2);
                case 5:
                    return;
            }
        }
    }

    /** k(Landroid/os/Bundle;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q3.d) self).$parent$k(arg1);
                    o0 = ((api.androidx.activity.ComponentActivity) self).getOnBackPressedDispatcher();
                    arg1 = "<get-onBackPressedDispatcher>(...)";
                    api.kotlin.jvm.internal.p.e(o0, arg1);
                    o3 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$b) o3).$init(self);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o1 = self;
                    api.androidx.activity.OnBackPressedDispatcherKt.addCallback$default(o0, o1, i2, o3, i4, o5);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).X();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finish();
                    return;
                case 2:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    iA1 = ((api.I3.a) arg1).b();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.app.Activity) self).finish();
                    arg1 = api.m6.E.a;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    o0 = "Close dialog since it has been recreated right after dismissing";
                    ((api.F2.a) arg1).debug(o0);
                    return;
                case 4:
                    arg1 = ((api.android.app.Activity) self).getIntent();
                    o0 = "getIntent(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).Z(arg1);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.android.app.Activity) self).finish();
                    arg1 = api.m6.E.a;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    o0 = "Failed to set up DialogViewModel";
                    ((api.F2.a) arg1).warn(o0);
                    return;
                case 6:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    o0 = ((api.I3.a) o0).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Opening the \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "\' dialog";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.a) arg1).debug(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).b0();
                    return;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q3.d) self).$parent$m();
                case 1:
                    try {
                        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                        ((api.I3.a) o0).e();
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    o2 = "Failed to cast dialog type in the onPause callback";
                    ((api.F2.a) o1).error(o2, o0);
                case 4:
                    return;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q3.d) self).$parent$o();
                case 1:
                    try {
                        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                        ((api.I3.a) o0).g();
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    o2 = "Failed to cast dialog type in the onResume callback";
                    ((api.F2.a) o1).error(o2, o0);
                case 4:
                    return;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onActivityResult(arg1, arg2, arg3);
                case 1:
                    try {
                        oA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                        ((api.I3.a) oA1).d();
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = caughtError;
                    oA2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    arg3 = "Failed to cast dialog type in the onActivityResult callback";
                    ((api.F2.a) oA2).error(arg3, oA1);
                case 4:
                    return;
            }
        }
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$onDestroy();
                    i0 = ((api.android.app.Activity) self).isFinishing();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).V();
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).a0();
                    return;
            }
        }
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "permissions";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "grantResults";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onRequestPermissionsResult(arg1, arg2, arg3);
                    arg2 = api.c4.b.Companion;
                    arg2 = ((api.c4.b$a) arg2).a(arg1);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unknown request code ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    oA1 = " received in the onRequestPermissionsResult callback";
                    ((api.java.lang.StringBuilder) arg3).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.F2.a) arg2).error(oA1);
                    return;
                case 2:
                    arg1 = (self instanceof api.z3.c ? 1 : 0);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = self;
                    oA1 = bridge.Runtime.cast(oA1, api.z3.c.class);
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    if (oA1 != null) { block = 7; continue; }
                case 6:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.x;
                    arg2 = "Failed to cast dialog type in the onRequestPermissionsResult callback";
                    ((api.F2.a) oA1).error(arg2);
                    return;
                case 7:
                    o0 = ((api.c4.b) arg2).getManifestValue$common_release();
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$c) o1).$init(self, oA1, arg2);
                    api.com.adguard.mobile.multikit.common.ui.extension.a.b(self, o0, arg3, o1);
                    return;
            }
        }
    }

    /** v()LQ3/d$a; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).v;
        return o0;
    }
}
