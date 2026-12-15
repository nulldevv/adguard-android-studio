package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionProtectAgainstDpiFragment.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a) */
public final class TrackingProtectionProtectAgainstDpiFragment$a {
    /** LX4/a; */
    public Object colorStrategy;
    /** Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;IIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LI2/a0$b;LX4/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0;
        o9 = self;
        o10 = arg8;
        o0 = "switchState";
        o4 = arg5;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "onCheckChanged";
        o6 = arg6;
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "configuration";
        o5 = arg7;
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o8 = arg1;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a) o9).h = o8;
        i11 = api.e.g.J4;
        o12 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a.$allocate();
        o0 = o12;
        i1 = arg2;
        i2 = arg3;
        i3 = arg4;
        o7 = arg8;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a) o0).$init(i1, i2, i3, o4, o5, o6, o7, o8);
        o4 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$b.e;
        o5 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$c) o5).$init(o10);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i1 = i11;
        o2 = o12;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a) o9).colorStrategy = o10;
        return;
    }

    /** i()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a) self).colorStrategy;
        return o0;
    }
}
