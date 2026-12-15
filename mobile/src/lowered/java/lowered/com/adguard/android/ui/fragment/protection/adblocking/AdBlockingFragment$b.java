package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b) */
public final class AdBlockingFragment$b {
    public boolean enabled;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b) self).h = arg1;
        i1 = api.e.g.w2;
        o2 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b$a) o2).$init(arg2, arg1);
        o4 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b$b.e;
        o5 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b$c) o5).$init(arg2);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b) self).enabled = arg2;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$b;)Z */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b) arg1).enabled;
        return iA0;
    }
}
