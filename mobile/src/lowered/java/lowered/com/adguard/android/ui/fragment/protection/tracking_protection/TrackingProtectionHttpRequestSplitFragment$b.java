package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionHttpRequestSplitFragment.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b) */
public final class TrackingProtectionHttpRequestSplitFragment$b {
    public int inputValue;
    /** Landroid/util/Range; */
    public Object range;
    /** Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;ILandroid/util/Range;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "range";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "onTextChanged";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b) self).i = arg1;
        i2 = api.e.g.L4;
        o3 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$a) o3).$init(arg2, arg3, arg4);
        o5 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$b.e;
        o6 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$c) o6).$init(arg2);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$D) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b) self).inputValue = arg2;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b) self).range = arg3;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$b;)I */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b) arg1).inputValue;
        return iA0;
    }
}
