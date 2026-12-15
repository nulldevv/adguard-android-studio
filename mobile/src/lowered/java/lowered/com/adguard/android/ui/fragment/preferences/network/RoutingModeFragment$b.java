package lowered.com.adguard.android.ui.fragment.preferences.network;

/** RoutingModeFragment.kt (com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b) */
public final class RoutingModeFragment$b {
    public boolean enabled;
    public int value;
    /** Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;ZI)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b) self).i = arg1;
        i1 = api.e.g.R3;
        o2 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b$a) o2).$init(arg3, arg2, arg1);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b$b) o4).$init(arg2, arg3);
        i7 = 52;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$A) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b) self).enabled = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b) self).value = arg3;
        return;
    }

    /** i()Z */
    public static int getEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b) self).enabled;
        return i0;
    }

    /** j()I */
    public static int getValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b) self).value;
        return i0;
    }
}
