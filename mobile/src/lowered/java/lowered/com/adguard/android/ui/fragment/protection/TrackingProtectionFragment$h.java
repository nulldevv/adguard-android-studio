package lowered.com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h) */
public final class TrackingProtectionFragment$h {
    public int title;

    /** <init>(I)V */
    public static void initialize(Object self, int title) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        i1 = api.e.g.M4;
        o2 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h$a) o2).$init(title);
        o4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h$b.e;
        o5 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h$c) o5).$init(title);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h) self).title = title;
        return;
    }

    /** i()I */
    public static int getTitle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h) self).title;
        return i0;
    }
}
