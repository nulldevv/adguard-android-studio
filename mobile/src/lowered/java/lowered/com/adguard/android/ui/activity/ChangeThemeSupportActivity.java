package lowered.com.adguard.android.ui.activity;

/** ChangeThemeSupportActivity.kt (com.adguard.android.ui.activity.ChangeThemeSupportActivity) */
public final class ChangeThemeSupportActivity {
    /** Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$a; */
    public static Object j;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object threading;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.ChangeThemeSupportActivity.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.activity.ComponentActivity) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).bus = o0;
        o0 = api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$h.$allocate();
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).threading = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;Landroid/view/View;I)Landroid/animation/ObjectAnimator; */
    public static Object m(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) arg1).p(arg2, arg3);
        return arg1;
    }

    /** n(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;)Lm3/e; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) arg1).getBus();
        return arg1;
    }

    /** o(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;)Lm3/N; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) arg1).getThreading();
        return arg1;
    }

    /** u()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** v()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** finish()V */
    public static void finish(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.app.Activity) self).overridePendingTransition(i0, i0);
        ((api.android.app.Activity) self).$parent$finish();
        ((api.android.app.Activity) self).overridePendingTransition(i0, i0);
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.activity.ComponentActivity) self).$parent$onCreate(savedInstanceState);
                    ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).w();
                    savedInstanceState = ((api.android.app.Activity) self).getWindow();
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    i2 = 512;
                    ((api.android.view.Window) savedInstanceState).setFlags(i2, i2);
                case 2:
                    savedInstanceState = ((api.android.app.Activity) self).getWindow();
                    if (savedInstanceState != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.android.view.Window) savedInstanceState).setNavigationBarColor(i1);
                case 5:
                    o2 = ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).getBus();
                    savedInstanceState = ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).getThreading();
                    o3 = ((api.m3.Threading) savedInstanceState).getBackground();
                    savedInstanceState = api.D2.ThemeChangePhases$g.class;
                    savedInstanceState = api.kotlin.jvm.internal.Reflection.b(savedInstanceState);
                    o6 = new api.kotlin.reflect.KClass[i0];
                    ((Object[]) o6)[i1] = savedInstanceState;
                    i12 = 464;
                    i13 = 0;
                    o13 = null;
                    l4 = 10L;
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    savedInstanceState = api.m3.ChannelExtensions.b(o2, o3, l4, o6, o7, i8, i9, o10, o11, i12, o13);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.D2.ThemeChangePhases$g.class);
                    if (savedInstanceState != null) { block = 7; continue; }
                case 6:
                    savedInstanceState = ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).getBus();
                    o0 = api.D2.ThemeChangePhases$h.a;
                    o1 = api.D2.ThemeChangePhases$h.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.m3.Bus$e) savedInstanceState).a(o1, o0);
                    ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).finish();
                    return;
                case 7:
                    o1 = ((api.android.app.Activity) self).getIntent();
                    o2 = "animations";
                    o1 = ((api.android.content.Intent) o1).getSerializableExtra(o2);
                    if (o1 == null) { block = 13; continue; }
                case 8:
                    i2 = (o1 instanceof api.java.util.HashSet ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.java.util.HashSet.class);
                    block = 11; continue;
                case 10:
                    i1 = 0;
                    o1 = null;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o1 = api.N1.ChangeThemeSupportActivity.FadeOut;
                    o2 = api.N1.ChangeThemeSupportActivity.Slide;
                    o1 = new api.N1.ChangeThemeSupportActivity[] {(api.N1.ChangeThemeSupportActivity) o1, (api.N1.ChangeThemeSupportActivity) o2};
                    o1 = api.f7.V.e(o1);
                case 14:
                    o2 = api.x7.Random$c.e;
                    o1 = api.f7.q.J0(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.N1.ChangeThemeSupportActivity.class);
                    o2 = api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$b.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    if (i1 == i0) { block = 20; continue; }
                case 15:
                    i0 = 2;
                    if (i1 == i0) { block = 19; continue; }
                case 16:
                    i0 = 3;
                    if (i1 == i0) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).s(savedInstanceState);
                    block = 21; continue;
                case 19:
                    ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).r(savedInstanceState);
                    block = 21; continue;
                case 20:
                    ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).q(savedInstanceState);
                case 21:
                    return;
            }
        }
    }

    /** p(Landroid/view/View;I)Landroid/animation/ObjectAnimator; */
    public static Object p(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        arg2 = Float.floatToRawIntBits((float) arg2);
        i0 = 1;
        o0 = new float[i0];
        i1 = 0;
        o1 = null;
        ((float[]) o0)[i1] = Float.intBitsToFloat(arg2);
        oA2 = "y";
        arg1 = api.android.animation.ObjectAnimator.ofFloat$2(arg1, oA2, o0);
        l0 = 600L;
        arg1 = ((api.android.animation.ObjectAnimator) arg1).setDuration(l0);
        oA2 = "setDuration(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
        oA2 = api.androidx.interpolator.view.animation.FastOutSlowInInterpolator.$allocate();
        ((api.androidx.interpolator.view.animation.FastOutSlowInInterpolator) oA2).$init();
        ((api.android.animation.Animator) arg1).setInterpolator(oA2);
        return arg1;
    }

    /** q(LD2/g;)V */
    public static void q(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.android.widget.ImageView.$allocate();
        ((api.android.widget.ImageView) o0).$init(self);
        event = ((api.D2.ThemeChangePhases$g) event).a();
        ((api.android.widget.ImageView) o0).setImageBitmap(event);
        event = ((api.android.app.Activity) self).getWindow();
        event = ((api.android.view.Window) event).getDecorView();
        o1 = "null cannot be cast to non-null type android.view.ViewGroup";
        api.kotlin.jvm.internal.Intrinsics.e(event, o1);
        event = bridge.Runtime.cast(event, api.android.view.ViewGroup.class);
        o1 = api.android.view.ViewGroup$LayoutParams.$allocate();
        i2 = -1;
        ((api.android.view.ViewGroup$LayoutParams) o1).$init(i2, i2);
        ((api.android.view.ViewGroup) event).addView(o0, o1);
        event = api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$c) event).$init(o0, self);
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).t(o0, event);
        return;
    }

    /** r(LD2/g;)V */
    public static void r(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = api.android.widget.LinearLayout.$allocate();
        ((api.android.widget.LinearLayout) o0).$init(self);
        o1 = ((api.android.app.Activity) self).getWindow();
        o1 = ((api.android.view.Window) o1).getDecorView();
        o2 = "null cannot be cast to non-null type android.view.ViewGroup";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
        o2 = api.android.view.ViewGroup$LayoutParams.$allocate();
        i3 = -1;
        ((api.android.view.ViewGroup$LayoutParams) o2).$init(i3, i3);
        ((api.android.view.ViewGroup) o1).addView(o0, o2);
        o1 = api.android.widget.ImageView.$allocate();
        ((api.android.widget.ImageView) o1).$init(self);
        event = ((api.D2.ThemeChangePhases$g) event).a();
        ((api.android.widget.ImageView) o1).setImageBitmap(event);
        event = api.android.view.ViewGroup$LayoutParams.$allocate();
        ((api.android.view.ViewGroup$LayoutParams) event).$init(i3, i3);
        ((api.android.view.ViewGroup) o0).addView(o1, event);
        event = api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$d.$allocate();
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$d) event).$init(self, o1);
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).t(o0, event);
        return;
    }

    /** s(LD2/g;)V */
    public static void s(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.androidx.constraintlayout.widget.ConstraintLayout.$allocate();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).$init(self);
        o1 = ((api.android.app.Activity) self).getWindow();
        o1 = ((api.android.view.Window) o1).getDecorView();
        o2 = "null cannot be cast to non-null type android.view.ViewGroup";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
        o2 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
        i3 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).$init(i3, i3);
        ((api.android.view.ViewGroup) o1).addView(o0, o2);
        o1 = api.com.adguard.mobile.multikit.common.ui.view.AnimationView.$allocate();
        i8 = 6;
        i9 = 0;
        o9 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o4 = o1;
        o5 = self;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o4).$init(o5, o6, i7, i8, o9);
        i2 = api.e.c.a;
        i2 = api.androidx.core.content.ContextCompat.getColor(self, i2);
        ((api.android.view.View) o1).setBackgroundColor(i2);
        o2 = api.android.widget.ImageView.$allocate();
        ((api.android.widget.ImageView) o2).$init(self);
        event = ((api.D2.ThemeChangePhases$g) event).a();
        ((api.android.widget.ImageView) o2).setImageBitmap(event);
        event = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) event).$init(i3, i3);
        ((api.android.view.ViewGroup) o0).addView(o2, event);
        event = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
        i4 = 12;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) event).$init(i3, i4);
        i3 = 0;
        o3 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) event).topToTop = i3;
        o3 = api.e7.Unit.a;
        ((api.android.view.ViewGroup) o0).addView(o1, event);
        event = api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$e.$allocate();
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$e) event).$init(self, o2);
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity) self).t(o0, event);
        return;
    }

    /** t(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$f.$allocate();
        ((api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$f) o0).$init(self, arg2, arg1);
        api.W4.ListenerExtensions.b(arg1, o0);
        return;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        o0 = ((api.androidx.activity.ComponentActivity) self).getOnBackPressedDispatcher();
        o1 = "<get-onBackPressedDispatcher>(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o3 = api.com.adguard.android.ui.activity.ChangeThemeSupportActivity$i.e;
        i4 = 2;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o1 = self;
        api.androidx.activity.OnBackPressedDispatcherKt.addCallback$default(o0, o1, i2, o3, i4, o5);
        return;
    }
}
