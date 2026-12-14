package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity */
public final class TvDialogActivity {
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity$a; */
    public static Object w;
    /** LF2/a; */
    public static Object x;
    public static int y;
    /** Lm6/g; */
    public Object q;
    /** Lm6/g; */
    public Object r;
    /** Landroidx/navigation/NavController; */
    public Object s;
    /** Landroid/view/ViewGroup; */
    public Object t;
    /** Landroid/view/ViewGroup; */
    public Object u;
    public long v;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.w = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.x = o0;
        i0 = api.l2.b.Z;
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.y = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.Q3.d) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$j) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).q = o0;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$k.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$k) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).r = o0;
        return;
    }

    /** A(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;)Lp2/e; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) arg1).u();
        return arg1;
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;)Landroid/view/ViewGroup; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) arg1).u;
        return arg1;
    }

    /** C(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;)V */
    public static void C(Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) arg1).H();
        return;
    }

    /** D()Lz3/d; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).r;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.z3.d.class);
        return o0;
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).D();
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

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.y;
                    i3 = 1;
                    i1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.util.TypedValue) o0).data;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setTheme(i0);
                    return i3;
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.x;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Can\'t resolve the ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " attribute, finish and return";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.a) o0).warn(o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** K(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;Landroid/view/View;ZJJLB6/a;LB6/a;ILjava/lang/Object;)V */
    public static void K(Object arg1, Object arg2, int arg3, long arg4, long arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, oA2 = null, oA3 = null, oA9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA4 = 0;
        long l1 = 0L, l3 = 0L, lA7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = arg3;
                case 3:
                    i1 = arg8 & 4;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    l1 = 250L;
                    block = 6; continue;
                case 5:
                    l1 = arg4;
                case 6:
                    i3 = arg8 & 8;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    l3 = 0L;
                    block = 9; continue;
                case 8:
                    l3 = arg5;
                case 9:
                    i5 = arg8 & 16;
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = o6;
                    block = 12; continue;
                case 11:
                    o5 = arg6;
                case 12:
                    i7 = arg8 & 32;
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o6 = arg7;
                case 15:
                    oA2 = arg1;
                    oA3 = arg2;
                    iA4 = i0;
                    arg5 = l1;
                    lA7 = l3;
                    oA9 = o5;
                    arg9 = o6;
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) oA2).J(oA3, iA4, arg5, lA7, oA9, arg9);
                    return;
            }
        }
    }

    /** M(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;Landroid/view/View;ZJJLB6/a;LB6/a;ILjava/lang/Object;)V */
    public static void M(Object arg1, Object arg2, int arg3, long arg4, long arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, oA2 = null, oA3 = null, oA9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA4 = 0;
        long l1 = 0L, l3 = 0L, lA7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = arg3;
                case 3:
                    i1 = arg8 & 4;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    l1 = 250L;
                    block = 6; continue;
                case 5:
                    l1 = arg4;
                case 6:
                    i3 = arg8 & 8;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    l3 = 0L;
                    block = 9; continue;
                case 8:
                    l3 = arg5;
                case 9:
                    i5 = arg8 & 16;
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = o6;
                    block = 12; continue;
                case 11:
                    o5 = arg6;
                case 12:
                    i7 = arg8 & 32;
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o6 = arg7;
                case 15:
                    oA2 = arg1;
                    oA3 = arg2;
                    iA4 = i0;
                    arg5 = l1;
                    lA7 = l3;
                    oA9 = o5;
                    arg9 = o6;
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) oA2).L(oA3, iA4, arg5, lA7, oA9, arg9);
                    return;
            }
        }
    }

    /** u()Lp2/e; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).q;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.e.class);
        return o0;
    }

    /** E(Landroid/view/View;JJ)Landroid/animation/Animator; */
    public static Object E(Object self, Object arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.android.view.View) arg1).getWidth();
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = 2;
        o1 = new float[i1];
        i2 = 0;
        o2 = null;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        i2 = 1;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        o0 = "translationX";
        arg1 = api.android.animation.ObjectAnimator.ofFloat$2(arg1, o0, o1);
        arg1 = ((api.android.animation.ObjectAnimator) arg1).setDuration(arg2);
        ((api.android.animation.Animator) arg1).setStartDelay(arg3);
        oA2 = "apply(...)";
        api.kotlin.jvm.internal.p.e(arg1, oA2);
        return arg1;
    }

    /** F(Landroid/view/View;JJ)Landroid/animation/Animator; */
    public static Object F(Object self, Object arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = ((api.android.view.View) arg1).getWidth();
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = 2;
        o1 = new float[i1];
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        ((float[]) o1)[i3] = Float.intBitsToFloat(i2);
        i2 = 1;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        o0 = "translationX";
        arg1 = api.android.animation.ObjectAnimator.ofFloat$2(arg1, o0, o1);
        arg1 = ((api.android.animation.ObjectAnimator) arg1).setDuration(arg2);
        ((api.android.animation.Animator) arg1).setStartDelay(arg3);
        oA2 = "apply(...)";
        api.kotlin.jvm.internal.p.e(arg1, oA2);
        return arg1;
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).G();
        ((api.android.app.Activity) self).finish();
        return;
    }

    /** J(Landroid/view/View;ZJJLB6/a;LB6/a;)V */
    public static void J(Object self, Object arg1, int arg2, long arg3, long arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                    ((api.android.view.View) arg1).setEnabled(arg2);
                case 2:
                    o0 = self;
                    o1 = arg1;
                    l2 = arg3;
                    l4 = arg4;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) o0).E(o1, l2, l4);
                    oA2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$f) oA2).$init(arg5);
                    ((api.android.animation.Animator) arg1).addListener(oA2);
                    oA2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$g) oA2).$init(arg6);
                    ((api.android.animation.Animator) arg1).addListener(oA2);
                    ((api.android.animation.Animator) arg1).start();
                    return;
            }
        }
    }

    /** L(Landroid/view/View;ZJJLB6/a;LB6/a;)V */
    public static void L(Object self, Object arg1, int arg2, long arg3, long arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                    ((api.android.view.View) arg1).setEnabled(arg2);
                case 2:
                    o0 = self;
                    o1 = arg1;
                    l2 = arg3;
                    l4 = arg4;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) o0).F(o1, l2, l4);
                    oA2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$h.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$h) oA2).$init(arg5);
                    ((api.android.animation.Animator) arg1).addListener(oA2);
                    oA2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$i.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$i) oA2).$init(arg6);
                    ((api.android.animation.Animator) arg1).addListener(oA2);
                    ((api.android.animation.Animator) arg1).start();
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).s;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.navigation.NavController) o0).popBackStack();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).dismiss();
                case 4:
                    return;
            }
        }
    }

    /** b(ILandroid/os/Bundle;)V */
    public static void b(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) o0).navigate(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).u();
                    o1 = api.H3.a.$allocate();
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).v;
                    ((api.H3.a) o1).$init(l2);
                    o2 = api.H3.a.class;
                    o2 = api.kotlin.jvm.internal.G.b(o2);
                    ((api.p2.e) o0).b(o2, o1);
                    o3 = api.d4.a.a;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).u;
                    i1 = 1;
                    o4 = new api.android.view.View[i1];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o4)[i1] = o0;
                    i9 = 14;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    l6 = 0L;
                    i8 = 0;
                    o8 = null;
                    api.d4.a.l(o3, o4, i5, l6, o8, i9, o10);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).t;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o8 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$e) o8).$init(self);
                    i9 = 30;
                    i10 = 0;
                    o10 = null;
                    i2 = 0;
                    o2 = null;
                    l3 = 0L;
                    l5 = 0L;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity.M(o0, o1, i2, l3, l5, o7, o8, i9, o10);
                    o0 = api.m6.E.a;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).H();
                case 5:
                    return;
            }
        }
    }

    /** k(Landroid/os/Bundle;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q3.d) self).$parent$k(arg1);
                    o0 = ((api.androidx.activity.ComponentActivity) self).getOnBackPressedDispatcher();
                    arg1 = "<get-onBackPressedDispatcher>(...)";
                    api.kotlin.jvm.internal.p.e(o0, arg1);
                    o3 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$b) o3).$init(self);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o1 = self;
                    api.androidx.activity.OnBackPressedDispatcherKt.addCallback$default(o0, o1, i2, o3, i4, o5);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).I();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finish();
                    return;
                case 2:
                    arg1 = ((api.android.app.Activity) self).getWindow();
                    o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.ColorDrawable) o0).$init(i1);
                    ((api.android.view.Window) arg1).setBackgroundDrawable(o0);
                    iA1 = api.l2.f.i;
                    ((api.Q3.d) self).setContentView(iA1);
                    arg1 = ((api.android.app.Activity) self).getIntent();
                    o0 = "graph";
                    iA1 = ((api.android.content.Intent) arg1).getIntExtra(o0, i1);
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o2 = "timestamp";
                    l3 = -1L;
                    l2 = ((api.android.content.Intent) o0).getLongExtra(o2, l3);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).v = l2;
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o4 = "start_destination_args";
                    o0 = ((api.android.content.Intent) o0).getBundleExtra(o4);
                    o4 = ((api.android.app.Activity) self).getIntent();
                    o5 = "start_destination_id";
                    i1 = ((api.android.content.Intent) o4).getIntExtra(o5, i1);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    ((api.android.app.Activity) self).finish();
                    return;
                case 4:
                    i4 = api.l2.e.i;
                    o4 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i4);
                    o4 = bridge.Runtime.cast(o4, api.android.view.ViewGroup.class);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).t = o4;
                    i4 = api.l2.e.u;
                    o4 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i4);
                    o4 = bridge.Runtime.cast(o4, api.android.view.ViewGroup.class);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).u = o4;
                    i4 = api.l2.e.M;
                    o4 = api.androidx.navigation.ActivityKt.findNavController(self, i4);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).s = o4;
                    if (o4 == null) { block = 15; continue; }
                case 5:
                    o4 = ((api.androidx.navigation.NavController) o4).getNavInflater();
                    if (o4 == null) { block = 15; continue; }
                case 6:
                    arg1 = ((api.androidx.navigation.NavInflater) o4).inflate(iA1);
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    block = 15; continue;
                case 8:
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.navigation.NavGraph) arg1).setStartDestination(i1);
                case 10:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).s;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.navigation.NavController) o1).setGraph(arg1, o0);
                case 12:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).t;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$c) o0).$init(self, l2);
                    api.T3.e.b(arg1, o0);
                case 14:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).u();
                    o0 = api.H3.b.$allocate();
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$d) o1).$init(self);
                    ((api.H3.b) o0).$init(o1, l2);
                    o1 = api.H3.b.class;
                    o1 = api.kotlin.jvm.internal.G.b(o1);
                    ((api.p2.e) arg1).b(o1, o0);
                    return;
                case 15:
                    ((api.android.app.Activity) self).finish();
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
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity) self).G();
                case 2:
                    return;
            }
        }
    }
}
