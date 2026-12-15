package lowered.com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c) */
public final class LowLevelPreferencesBlockingModeDetailsFragment$c {
    /** Ljava/lang/CharSequence; */
    public Object ipv4InputValue;
    /** Ljava/lang/CharSequence; */
    public Object ipv6InputValue;
    /** Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "ipv4InputValue";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "ipv6InputValue";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c) self).i = arg1;
        i2 = api.e.g.J3;
        o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a) o3).$init(arg2, arg1, arg3);
        o5 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$b.e;
        o6 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$c.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$c) o6).$init(arg2, arg3);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c) self).ipv4InputValue = arg2;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c) self).ipv6InputValue = arg3;
        return;
    }

    /** i()Ljava/lang/CharSequence; */
    public static Object getIpv4InputValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c) self).ipv4InputValue;
        return o0;
    }

    /** j()Ljava/lang/CharSequence; */
    public static Object getIpv6InputValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c) self).ipv6InputValue;
        return o0;
    }
}
