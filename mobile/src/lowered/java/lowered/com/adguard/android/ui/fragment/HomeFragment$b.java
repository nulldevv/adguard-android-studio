package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$b) */
public final class HomeFragment$b {
    public int size;
    /** Lkotlin/jvm/functions/Function1; */
    public Object openStories;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "openStories";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment$b) self).i = arg1;
        i2 = api.e.g.T2;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$b$a) o3).$init(arg1, arg2, arg3);
        o5 = api.com.adguard.android.ui.fragment.HomeFragment$b$b.e;
        o6 = api.com.adguard.android.ui.fragment.HomeFragment$b$c.e;
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.HomeFragment$b) self).size = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$b) self).openStories = arg3;
        return;
    }
}
