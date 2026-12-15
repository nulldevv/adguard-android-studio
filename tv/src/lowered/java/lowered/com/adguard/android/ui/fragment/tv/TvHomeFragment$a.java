package lowered.com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt (com.adguard.android.ui.fragment.tv.TvHomeFragment$a) */
public final class TvHomeFragment$a {
    /** Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch; */
    public Object mainSwitch;
    /** LF4/a; */
    public Object stateBox;
    /** Landroid/widget/TextView; */
    public Object title;
    /** Landroid/widget/TextView; */
    public Object summary;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onCheckedChangeListener;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment; */
    public Object f;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) self).f = arg1;
        ((api.java.lang.Object) self).$init();
        i0 = api.e.e.U0;
        o0 = ((api.android.view.View) arg2).findViewById(i0);
        o1 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch.class);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) self).mainSwitch = o0;
        i0 = api.e.e.F1;
        o0 = ((api.android.view.View) arg2).findViewById(i0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) self).title = o0;
        i0 = api.e.e.z1;
        arg2 = ((api.android.view.View) arg2).findViewById(i0);
        api.kotlin.jvm.internal.Intrinsics.e(arg2, o1);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) self).summary = arg2;
        arg2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$b) arg2).$init(arg1);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) self).onCheckedChangeListener = arg2;
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a;)Lkotlin/jvm/functions/Function1; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) arg1).onCheckedChangeListener;
        return arg1;
    }

    /** b(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a;)Landroid/widget/TextView; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) arg1).summary;
        return arg1;
    }

    /** c(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a;)Landroid/widget/TextView; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) arg1).title;
        return arg1;
    }

    /** d()Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch; */
    public static Object getMainSwitch(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) self).mainSwitch;
        return o0;
    }

    /** e(Ly4/a;)V */
    public static void e(Object self, Object statusInfoHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "statusInfoHolder";
                    api.kotlin.jvm.internal.Intrinsics.f(statusInfoHolder, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) self).stateBox;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) self).f();
                case 2:
                    statusInfoHolder = ((api.y4.Holder) statusInfoHolder).a();
                    statusInfoHolder = bridge.Runtime.cast(statusInfoHolder, api.N0.StateInfo.class);
                    o1 = ((api.N0.StateInfo) statusInfoHolder).f();
                    o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$a.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 1;
                    if (i1 == i2) { block = 10; continue; }
                case 3:
                    i2 = 2;
                    if (i1 == i2) { block = 7; continue; }
                case 4:
                    iA1 = 3;
                    if (i1 == iA1) { block = 6; continue; }
                case 5:
                    statusInfoHolder = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Enabled;
                    ((api.F4.StateBox) o0).a(statusInfoHolder);
                    block = 11; continue;
                case 6:
                    statusInfoHolder = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Enabling;
                    ((api.F4.StateBox) o0).a(statusInfoHolder);
                    block = 11; continue;
                case 7:
                    statusInfoHolder = ((api.N0.StateInfo) statusInfoHolder).e();
                    o1 = api.N0.StateInfo$c$c.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(statusInfoHolder, o1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    statusInfoHolder = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.PausedDueToThirdPartyVpn;
                    ((api.F4.StateBox) o0).a(statusInfoHolder);
                    block = 11; continue;
                case 9:
                    statusInfoHolder = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Paused;
                    ((api.F4.StateBox) o0).a(statusInfoHolder);
                    block = 11; continue;
                case 10:
                    statusInfoHolder = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Disabled;
                    ((api.F4.StateBox) o0).a(statusInfoHolder);
                case 11:
                    return;
            }
        }
    }

    /** f()LF4/a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.F4.StateBoxBuilder.$allocate();
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.F4.StateBoxBuilder) o0).$init(o1);
        o1 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Initial;
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$c) o2).$init(self);
        o0 = ((api.F4.StateBoxBuilder) o0).a(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Disabled;
        o3 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d) o3).$init(self);
        o0 = ((api.F4.StateBoxBuilder) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Enabling;
        o3 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$e) o3).$init(self);
        o0 = ((api.F4.StateBoxBuilder) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Enabled;
        o3 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f) o3).$init(self);
        o0 = ((api.F4.StateBoxBuilder) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.Paused;
        o3 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$g) o3).$init(self);
        o0 = ((api.F4.StateBoxBuilder) o0).a(o2, o3);
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$b.PausedDueToThirdPartyVpn;
        o3 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a$h) o3).$init(self);
        o0 = ((api.F4.StateBoxBuilder) o0).a(o2, o3);
        o0 = ((api.F4.StateBoxBuilder) o0).c(o1);
        return o0;
    }
}
