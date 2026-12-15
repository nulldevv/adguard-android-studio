package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** AbstractDialogActivity.kt (com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) */
public abstract class AbstractDialogActivity {
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$a; */
    public static Object w;
    /** LC3/a; */
    public static Object x;
    public static int y;
    /** Le7/g; */
    public Object viewModel;
    /** Landroid/view/ViewGroup; */
    public Object dialogLayout;
    /** Ljava/util/List; */
    public Object subscriptions;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object dialogLaunchGuard;
    /** LT4/d$a; */
    public Object edgeToEdgeParams;

    /** V()I */
    public abstract int V();

    /** X()V */
    public abstract void X();

    /** a0()V */
    public abstract void a0();

    /** dismiss()V */
    public abstract void dismiss();

    /** h0(Landroid/content/Intent;)Z */
    public abstract boolean h0(Object intent);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.w = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x = o0;
        i0 = api.i3.b.P;
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.y = i0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object lazyViewModel) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "lazyViewModel";
        api.kotlin.jvm.internal.Intrinsics.g(lazyViewModel, o0);
        ((api.T4.SymbioticActivity) self).$init();
        lazyViewModel = ((api.kotlin.jvm.functions.Function1) lazyViewModel).invoke(self);
        lazyViewModel = bridge.Runtime.cast(lazyViewModel, api.e7.Lazy$g.class);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).viewModel = lazyViewModel;
        lazyViewModel = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) lazyViewModel).$init();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).subscriptions = lazyViewModel;
        lazyViewModel = api.v3.d.a;
        lazyViewModel = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$d.$allocate();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$d) lazyViewModel).$init(o0);
        lazyViewModel = api.e7.h.b(lazyViewModel);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).bus = lazyViewModel;
        lazyViewModel = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$e.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$e) lazyViewModel).$init(o0);
        lazyViewModel = api.e7.h.b(lazyViewModel);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).dialogLaunchGuard = lazyViewModel;
        lazyViewModel = api.T4.SymbioticActivity$a.$allocate();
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
        o0 = lazyViewModel;
        ((api.T4.SymbioticActivity$a) o0).$init(i1, i2, i3, i4, i5, i6, i7, o8);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).edgeToEdgeParams = lazyViewModel;
        return;
    }

    /** B()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** I(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;)V */
    public static void I(Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.k0(arg1);
        return;
    }

    /** J(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;Lt7/a;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.S(arg1, arg2);
        return;
    }

    /** K(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;Lt7/a;J)V */
    public static void K(Object arg1, Object arg2, long arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.Q(arg1, arg2, arg3);
        return;
    }

    /** L(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;Lt7/a;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.R(arg1, arg2);
        return;
    }

    /** M(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;)Z */
    public static int M(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).b0();
        return iA0;
    }

    /** P(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;JLt7/a;ILjava/lang/Object;)V */
    public static void P(Object arg1, long arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).O(arg2, arg3);
                    return;
                case 6:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA1 = "Super calls with default arguments not supported in this target, function: dismissInternal";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** Q(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;Lt7/a;J)V */
    public static void Q(Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).getViewModel();
                    i0 = ((api.I4.AbstractDialogViewModel) o0).b();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).dialogLayout;
                    i1 = 1;
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).getViewModel();
                    ((api.I4.AbstractDialogViewModel) oA2).k(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).i0();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).N();
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    ((api.t7.Functions$a) arg2).invoke();
                case 5:
                    return;
                case 6:
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).getViewModel();
                    o2 = ((api.I4.AbstractDialogViewModel) o2).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Dismissing the \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\' dialog";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o2);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).getViewModel();
                    ((api.I4.AbstractDialogViewModel) o0).k(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).Y();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).getDialogLayout();
                    o0 = api.androidx.core.view.ViewCompat.animate(o0);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).getDialogLayout();
                    i1 = ((api.android.view.View) o1).getHeight();
                    i1 = Float.floatToRawIntBits((float) i1);
                    o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).translationY(Float.intBitsToFloat(i1));
                    oA2 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).setDuration(arg3);
                    oA3 = api.z4.b.$allocate();
                    ((api.z4.b) oA3).$init(arg1, arg2);
                    arg1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA2).withEndAction(oA3);
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg1).start();
                    return;
            }
        }
    }

    /** R(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;Lt7/a;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.android.app.Activity) arg1).getWindow();
        o0 = ((api.android.view.Window) o0).getDecorView();
        o0 = api.androidx.core.view.ViewCompat.animate(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).alpha(Float.intBitsToFloat(i1));
        l1 = 200L;
        o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).setDuration(l1);
        o1 = api.z4.d.$allocate();
        ((api.z4.d) o1).$init(arg1, arg2);
        arg1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).withEndAction(o1);
        ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg1).start();
        return;
    }

    /** S(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;Lt7/a;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).N();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.t7.Functions$a) arg2).invoke();
                case 2:
                    return;
            }
        }
    }

    /** k0(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;)V */
    public static void k0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).b0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).getViewModel();
                    o1 = ((api.I4.AbstractDialogViewModel) o1).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Dialog inflater isn\'t configured within timeout, opening anyway: name=\'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) arg1).c0();
                    return;
            }
        }
    }

    /** C()LT4/d$a; */
    public static Object getEdgeToEdgeParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).edgeToEdgeParams;
        return o0;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).d0();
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
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    o2 = "The exception caught while closing the dialog window";
                    ((api.C3.AsyncLoggerDecorator) o1).warn(o2, o0);
                case 4:
                    i0 = 0x10a0000;
                    i1 = 0;
                    o1 = null;
                    ((api.android.app.Activity) self).overridePendingTransition(i0, i1);
                    return;
            }
        }
    }

    /** O(JLt7/a;)V */
    public static void O(Object self, long animationDuration, Object invokeOnDismiss) throws Throwable {
        Object o0 = null;
        o0 = api.z4.a.$allocate();
        ((api.z4.a) o0).$init(self, invokeOnDismiss, animationDuration);
        ((api.android.app.Activity) self).runOnUiThread(o0);
        return;
    }

    /** T()Ly4/e; */
    public static Object getDialogLaunchGuard(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).dialogLaunchGuard;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.y4.DialogLaunchGuard.class);
        return o0;
    }

    /** U()Landroid/view/ViewGroup; */
    public static Object getDialogLayout(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).dialogLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "dialogLayout";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** W()LI4/a; */
    public static Object getViewModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).viewModel;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I4.AbstractDialogViewModel.class);
        return o0;
    }

    /** Y()V */
    public static void Y(Object self) throws Throwable {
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

    /** Z(Z)V */
    public static void Z(Object self, int hideNotificationPanel) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (hideNotificationPanel != 0) { block = 2; continue; }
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
                    hideNotificationPanel = 1;
                    ((api.android.app.Activity) self).requestWindowFeature(hideNotificationPanel);
                    return;
            }
        }
    }

    /** b0()Z */
    public static int b0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    i0 = ((api.I4.AbstractDialogViewModel) o0).b();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    i0 = ((api.I4.AbstractDialogViewModel) o0).i();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    i0 = ((api.I4.AbstractDialogViewModel) o0).h();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).c0();
                    return i1;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** c0()V */
    public static void c0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).i0();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    i0 = ((api.I4.AbstractDialogViewModel) o0).c();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).Z(i0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).V();
                    ((api.T4.SymbioticActivity) self).setContentView(i0);
                    i0 = api.i3.f.A;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).setDialogLayout(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).a0();
                    o0 = ((api.android.app.Activity) self).getActionBar();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.ActionBar) o0).hide();
                case 2:
                    return;
            }
        }
    }

    /** d0()V */
    public static void d0(Object self) throws Throwable {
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getDialogLaunchGuard();
                    o2 = ((api.android.app.Activity) self).getIntent();
                    i3 = 0;
                    o3 = null;
                    i2 = ((api.android.content.Intent) o2).getIntExtra(o1, i3);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.y4.DialogLaunchGuard) o0).b(o2);
                    o0 = ((api.android.app.Activity) self).getIntent();
                    ((api.android.content.Intent) o0).removeExtra(o1);
                    return;
            }
        }
    }

    /** e0(Landroid/view/ViewGroup;)V */
    public static void setDialogLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).dialogLayout = arg1;
        return;
    }

    /** f0()Z */
    public static int f0(Object self) throws Throwable {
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
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).g0(i0);
                    block = 9; continue;
                case 6:
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i3 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.y;
                    i4 = 1;
                    i1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i3, o0, i4);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.android.util.TypedValue) o0).data;
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).g0(i0);
                    block = 9; continue;
                case 8:
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o4 = "Can\'t resolve the ";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    o3 = " attribute, finish and return";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                case 9:
                    return i2;
            }
        }
    }

    /** g0(I)Z */
    public static int g0(Object self, int resId) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setTheme(resId);
                    resId = api.i3.b.Q;
                    resId = api.y3.ResourceExtensions.a(self, resId);
                    if (resId == 0) { block = 3; continue; }
                case 1:
                    i0 = api.com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
                    ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).$init();
                    oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).setThemeOverlay(resId);
                    oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) oA1).build();
                    api.com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(self, oA1);
                case 3:
                    resId = 1;
                    return resId;
            }
        }
    }

    /** i0()V */
    public static void i0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).subscriptions;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getBus();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).subscriptions;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.m3.Bus$a.c(o0, o1, i4, i2, o3);
                    return;
            }
        }
    }

    /** j0()V */
    public static void j0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).b0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).subscriptions;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getBus();
                    o6 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$f) o6).$init(self);
                    o2 = api.I4.b.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i3 = 1;
                    i4 = 1;
                    i5 = 1;
                    o1 = ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
                    ((api.java.util.Collection) o0).add(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).subscriptions;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getBus();
                    o6 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$g) o6).$init(self);
                    o2 = api.I4.DialogViewModel$m.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    o1 = ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
                    ((api.java.util.Collection) o0).add(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).subscriptions;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getBus();
                    o6 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$h.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$h) o6).$init(self);
                    o2 = api.I4.SceneDialogViewModel$h.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    o1 = ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
                    ((api.java.util.Collection) o0).add(o1);
                    o0 = ((api.android.app.Activity) self).getWindow();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.z4.c.$allocate();
                    ((api.z4.c) o1).$init(self);
                    l2 = 5000L;
                    ((api.android.view.View) o0).postDelayed(o1, l2);
                case 5:
                    return;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, oA1 = null, oA2 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onActivityResult(requestCode, resultCode, data);
                case 1:
                    try {
                        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                        o1 = ((api.I4.AbstractDialogViewModel) o0).d();
                        if (o1 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = "null cannot be cast to non-null type D of com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity";
                        api.kotlin.jvm.internal.Intrinsics.e(self, o0);
                        o6 = self;
                        o6 = bridge.Runtime.cast(o6, api.y4.DialogInterface.class);
                        i2 = requestCode;
                        i3 = resultCode;
                        o4 = data;
                        o5 = self;
                        ((api.y4.DialogInterface$a) o1).a(i2, i3, o4, o5, o6);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = caughtError;
                    oA2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    data = "Failed to cast dialog type in the onActivityResult callback";
                    ((api.C3.AsyncLoggerDecorator) oA2).error(data, oA1);
                case 5:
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
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).d0();
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).i0();
                    return;
            }
        }
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int requestCode, Object permissions, Object grantResults) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "permissions";
                    api.kotlin.jvm.internal.Intrinsics.g(permissions, o0);
                    o0 = "grantResults";
                    api.kotlin.jvm.internal.Intrinsics.g(grantResults, o0);
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onRequestPermissionsResult(requestCode, permissions, grantResults);
                    permissions = api.g5.FileManagerWrapper$a.Companion;
                    permissions = ((api.g5.FileManagerWrapper$a$a) permissions).a(requestCode);
                    if (permissions != null) { block = 2; continue; }
                case 1:
                    permissions = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    grantResults = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) grantResults).$init();
                    o0 = "Unknown request code ";
                    ((api.java.lang.StringBuilder) grantResults).append(o0);
                    ((api.java.lang.StringBuilder) grantResults).append(requestCode);
                    oA1 = " received in the onRequestPermissionsResult callback";
                    ((api.java.lang.StringBuilder) grantResults).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) grantResults).$toString();
                    ((api.C3.AsyncLoggerDecorator) permissions).error(oA1);
                    return;
                case 2:
                    requestCode = (self instanceof api.y4.DialogInterface ? 1 : 0);
                    if (requestCode == 0) { block = 4; continue; }
                case 3:
                    oA1 = self;
                    oA1 = bridge.Runtime.cast(oA1, api.y4.DialogInterface.class);
                    block = 5; continue;
                case 4:
                    requestCode = 0;
                    oA1 = null;
                case 5:
                    if (oA1 != null) { block = 7; continue; }
                case 6:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    permissions = "Failed to cast dialog type in the onRequestPermissionsResult callback";
                    ((api.C3.AsyncLoggerDecorator) oA1).error(permissions);
                    return;
                case 7:
                    o0 = ((api.g5.FileManagerWrapper$a) permissions).getManifestValue$common_release();
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$c) o1).$init(self, oA1, permissions);
                    api.com.adguard.mobile.multikit.common.ui.extension.ActivityExtensions.b(self, o0, grantResults, o1);
                    return;
            }
        }
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
                    o0 = ((api.androidx.activity.ComponentActivity) self).getOnBackPressedDispatcher();
                    savedInstanceState = "<get-onBackPressedDispatcher>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, savedInstanceState);
                    o3 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity$b) o3).$init(self);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o1 = self;
                    api.androidx.activity.OnBackPressedDispatcherKt.addCallback$default(o0, o1, i2, o3, i4, o5);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).f0();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finish();
                    return;
                case 2:
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    iA1 = ((api.I4.AbstractDialogViewModel) savedInstanceState).b();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.app.Activity) self).finish();
                    savedInstanceState = api.e7.Unit.a;
                    savedInstanceState = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    o0 = "Close dialog since it has been recreated right after dismissing";
                    ((api.C3.AsyncLoggerDecorator) savedInstanceState).debug(o0);
                    return;
                case 4:
                    savedInstanceState = ((api.android.app.Activity) self).getIntent();
                    o0 = "getIntent(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).h0(savedInstanceState);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.android.app.Activity) self).finish();
                    savedInstanceState = api.e7.Unit.a;
                    savedInstanceState = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    o0 = "Failed to set up DialogViewModel";
                    ((api.C3.AsyncLoggerDecorator) savedInstanceState).warn(o0);
                    return;
                case 6:
                    savedInstanceState = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    o0 = ((api.I4.AbstractDialogViewModel) o0).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Opening the \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "\' dialog";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) savedInstanceState).debug(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).j0();
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$t();
                case 1:
                    try {
                        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                        ((api.I4.AbstractDialogViewModel) o0).e();
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    o2 = "Failed to cast dialog type in the onPause callback";
                    ((api.C3.AsyncLoggerDecorator) o1).error(o2, o0);
                case 4:
                    return;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$v();
                case 1:
                    try {
                        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                        o0 = ((api.I4.AbstractDialogViewModel) o0).g();
                        if (o0 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = "null cannot be cast to non-null type D of com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity";
                        api.kotlin.jvm.internal.Intrinsics.e(self, o1);
                        o1 = self;
                        o1 = bridge.Runtime.cast(o1, api.y4.DialogInterface.class);
                        ((api.y4.DialogInterface$f) o0).a(o1);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.x;
                    o2 = "Failed to cast dialog type in the onResume callback";
                    ((api.C3.AsyncLoggerDecorator) o1).error(o2, o0);
                case 5:
                    return;
            }
        }
    }
}
