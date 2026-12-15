package lowered.com.adguard.android.ui.activity.tv;

/** TvMigrationSplashActivity.kt (com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) */
public final class TvMigrationSplashActivity {
    /** Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$a; */
    public static Object r;
    /** LF2/a; */
    public static Object s;
    /** Landroid/widget/TextView; */
    public Object title;
    /** Landroid/widget/TextView; */
    public Object summary;
    /** Landroid/widget/ImageView; */
    public Object image;
    /** Landroid/widget/Button; */
    public Object button;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object progress;
    /** LF4/a; */
    public Object stateBox;
    /** Lm6/g; */
    public Object viewModel;
    /** Lm6/g; */
    public Object redirector;
    /** Lm6/g; */
    public Object threading;
    public boolean redirected;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.r = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.D1.ThemedActivity) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$j) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).viewModel = o0;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$k.$allocate();
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$k) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).redirector = o0;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$l.$allocate();
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$l) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).threading = o0;
        return;
    }

    /** B()LD1/b; */
    public static Object getRedirector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).redirector;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.StartupRedirector.class);
        return o0;
    }

    /** C()Lp2/M; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).threading;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.Threading.class);
        return o0;
    }

    /** D()LZ1/b; */
    public static Object getViewModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).viewModel;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Z1.StartupViewModel.class);
        return o0;
    }

    /** F(Landroid/widget/Button;Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o7 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        long l3 = 0L;
        arg3 = "$this_apply";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
        o0 = api.d4.Animation.a;
        iA2 = 1;
        o1 = new api.android.view.View[iA2];
        iA2 = 0;
        arg3 = null;
        ((Object[]) o1)[iA2] = arg1;
        i6 = 12;
        i7 = 0;
        o7 = null;
        i2 = 1;
        l3 = 0L;
        i5 = 0;
        o5 = null;
        api.d4.Animation.l(o0, o1, i2, l3, o5, i6, o7);
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg2).getViewModel();
        ((api.Z1.StartupViewModel) arg1).v();
        return;
    }

    /** k(Landroid/widget/Button;Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;Landroid/view/View;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.F(arg1, arg2, arg3);
        return;
    }

    /** l(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;LZ1/b;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg1).y(arg2);
        return;
    }

    /** m(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;LZ1/a;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg1).z(arg2);
        return;
    }

    /** n(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Landroid/widget/Button; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg1).button;
        return arg1;
    }

    /** o(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Landroid/widget/ImageView; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg1).image;
        return arg1;
    }

    /** p()LF2/a; */
    public static Object p() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.s;
        return o0;
    }

    /** q(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg1).progress;
        return arg1;
    }

    /** r(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)LD1/b; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg1).getRedirector();
        return arg1;
    }

    /** s(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Landroid/widget/TextView; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg1).summary;
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Landroid/widget/TextView; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg1).title;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)LZ1/b; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) arg1).getViewModel();
        return arg1;
    }

    /** z(LZ1/a;)V */
    public static void z(Object self, Object step) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z1.StartupStep$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(step, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    step = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.s;
                    o0 = "The migration is in progress, let\'s show the processing state";
                    ((api.F2.AsyncLoggerDecorator) step).info(o0);
                    step = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).stateBox;
                    if (step == null) { block = 15; continue; }
                case 2:
                    o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Processing;
                    ((api.F4.StateBox) step).a(o0);
                    block = 15; continue;
                case 3:
                    i0 = (step instanceof api.Z1.StartupStep$c ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.s;
                    step = bridge.Runtime.cast(step, api.Z1.StartupStep$c.class);
                    i1 = ((api.Z1.StartupStep$c) step).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The migration outcome is known, succeeded: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$3(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.AsyncLoggerDecorator) o0).info(o1);
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).stateBox;
                    if (o0 == null) { block = 15; continue; }
                case 5:
                    iA1 = ((api.Z1.StartupStep$c) step).a();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    step = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Success;
                    block = 8; continue;
                case 7:
                    step = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Error;
                case 8:
                    ((api.F4.StateBox) o0).a(step);
                    block = 15; continue;
                case 9:
                    o0 = api.Z1.StartupStep$d.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(step, o0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    o0 = api.Z1.StartupStep$e.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(step, o0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o0 = api.Z1.StartupStep$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(step, o0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).A(step);
                case 15:
                    return;
            }
        }
    }

    /** A(LZ1/a;)V */
    public static void A(Object self, Object step) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).redirected;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).redirected = i0;
                    o1 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).button;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = api.d4.Animation.a;
                    o3 = new api.android.view.View[i0];
                    i0 = 0;
                    o0 = null;
                    ((Object[]) o3)[i0] = o1;
                    i8 = 12;
                    i9 = 0;
                    o9 = null;
                    i4 = 1;
                    l5 = 0L;
                    i7 = 0;
                    o7 = null;
                    api.d4.Animation.l(o2, o3, i4, l5, o7, i8, o9);
                case 4:
                    o0 = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).getThreading();
                    o0 = ((api.p2.Threading) o0).getBackground();
                    o1 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$g.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$g) o1).$init(step, self);
                    ((api.p2.WorkExecutor$O) o0).a(o1);
                    return;
            }
        }
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.e.F1;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).title = o0;
                    i0 = api.e.e.z1;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).summary = o0;
                    i0 = api.e.e.C0;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).image = o0;
                    i0 = api.e.e.N;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.E1.f.$allocate();
                    ((api.E1.f) o1).$init(o0, self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).button = o0;
                    i0 = api.e.e.e1;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o0).d();
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).progress = o0;
                    return;
            }
        }
    }

    /** j()I */
    public static int getThemeId(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.k.b;
        return i0;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.D1.ThemedActivity) self).$parent$onCreate(savedInstanceState);
                    iA1 = api.e.f.A0;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setContentView(iA1);
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).E();
                    savedInstanceState = api.F4.StateBoxBuilder.$allocate();
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.F4.StateBoxBuilder) savedInstanceState).$init(o0);
                    savedInstanceState = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).w(savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).v(savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).x(savedInstanceState);
                    savedInstanceState = ((api.F4.StateBoxBuilder) savedInstanceState).b();
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).stateBox = savedInstanceState;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Processing;
                    ((api.F4.StateBox) savedInstanceState).a(o0);
                case 2:
                    savedInstanceState = ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).getThreading();
                    savedInstanceState = ((api.p2.Threading) savedInstanceState).getBackground();
                    o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$h.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$h) o0).$init(self);
                    ((api.p2.WorkExecutor$O) savedInstanceState).a(o0);
                    return;
            }
        }
    }

    /** v(LF4/b;)LF4/b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Error;
        o1 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$c) o1).$init(self);
        arg1 = ((api.F4.StateBoxBuilder) arg1).a(o0, o1);
        return arg1;
    }

    /** w(LF4/b;)LF4/b; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Processing;
        o1 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$d.$allocate();
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$d) o1).$init(self);
        arg1 = ((api.F4.StateBoxBuilder) arg1).a(o0, o1);
        return arg1;
    }

    /** x(LF4/b;)LF4/b; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$b.Success;
        o1 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$e.$allocate();
        ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$e) o1).$init(self);
        arg1 = ((api.F4.StateBoxBuilder) arg1).a(o0, o1);
        return arg1;
    }

    /** y(LZ1/b;)V */
    public static void y(Object self, Object viewModel) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.app.Activity) self).isFinishing();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.android.app.Activity) self).isDestroyed();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.Z1.StartupViewModel) viewModel).getLastStep();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity) self).z(o0);
                case 5:
                    o0 = ((api.Z1.StartupViewModel) viewModel).getStepLiveData();
                    o1 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$f.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$f) o1).$init(self);
                    o2 = api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$i.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$i) o2).$init(o1);
                    ((api.c4.RealTimeLiveData) o0).observe(self, o2);
                    i0 = ((api.Z1.StartupViewModel) viewModel).getFlowStarted();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.Z1.StartupViewModel) viewModel).u();
                case 7:
                    return;
            }
        }
    }
}
