package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionProtectAgainstDpiFragment.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d) */
public final class TrackingProtectionProtectAgainstDpiFragment$d {
    /** LX4/a; */
    public Object colorStrategy;
    /** Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;IILjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LI2/a0$b;LX4/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i12 = 0;
        o9 = self;
        o10 = arg8;
        o0 = "switchState";
        o5 = arg5;
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "onCheckChanged";
        o7 = arg6;
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "configuration";
        o6 = arg7;
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = arg1;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d) o9).h = o0;
        i8 = api.e.g.K4;
        o11 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$a.$allocate();
        o0 = o11;
        i1 = arg2;
        i2 = arg3;
        o3 = arg4;
        o4 = arg8;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$a) o0).$init(i1, i2, o3, o4, o5, o6, o7);
        o4 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$b.e;
        o5 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$c) o5).$init(o10);
        i7 = 36;
        i12 = 0;
        o12 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i1 = i8;
        o2 = o11;
        o8 = o12;
        ((api.N4.RecyclerEntities$B) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d) o9).colorStrategy = o10;
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;IILjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LI2/a0$b;LX4/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9 & 4;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o5 = o0;
                    block = 3; continue;
                case 2:
                    o5 = arg4;
                case 3:
                    o1 = self;
                    o2 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    o6 = arg5;
                    o7 = arg6;
                    o8 = arg7;
                    o9 = arg8;
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d) o1).$init(o2, i3, i4, o5, o6, o7, o8, o9);
                    return;
            }
        }
    }

    /** i()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d) self).colorStrategy;
        return o0;
    }
}
