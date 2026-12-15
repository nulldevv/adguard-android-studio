package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionHttpRequestSplitFragment.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a) */
public final class TrackingProtectionHttpRequestSplitFragment$a {
    public boolean switchState;
    /** LX4/a; */
    public Object colorStrategy;
    /** Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;IIIZLkotlin/jvm/functions/Function1;LX4/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i13 = 0;
        o9 = self;
        i10 = arg5;
        o11 = arg7;
        o0 = "onCheckChanged";
        o5 = arg6;
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o7 = arg1;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a) o9).i = o7;
        i8 = api.e.g.J4;
        o12 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a$a.$allocate();
        o0 = o12;
        i1 = arg2;
        i2 = arg3;
        i3 = arg4;
        i4 = arg5;
        o6 = arg7;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a$a) o0).$init(i1, i2, i3, i4, o5, o6, o7);
        o4 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a$b.e;
        o5 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a$c) o5).$init(i10, o11);
        i7 = 36;
        i13 = 0;
        o13 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i1 = i8;
        o2 = o12;
        o8 = o13;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a) o9).switchState = i10;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a) o9).colorStrategy = o11;
        return;
    }

    /** i()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a) self).colorStrategy;
        return o0;
    }

    /** j()Z */
    public static int getSwitchState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a) self).switchState;
        return i0;
    }
}
