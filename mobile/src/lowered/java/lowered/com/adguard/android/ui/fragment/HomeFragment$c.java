package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$c) */
public final class HomeFragment$c {
    /** LJ/l; */
    public Object state;
    public int size;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;LJ/l;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment$c) self).i = arg1;
        i2 = api.e.g.S2;
        o3 = api.com.adguard.android.ui.fragment.HomeFragment$c$a.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$c$a) o3).$init(arg1, arg3, arg2);
        o5 = api.com.adguard.android.ui.fragment.HomeFragment$c$b.e;
        o6 = api.com.adguard.android.ui.fragment.HomeFragment$c$c.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$c$c) o6).$init(arg2);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.HomeFragment$c) self).state = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$c) self).size = arg3;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/HomeFragment$c;)LJ/l; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$c) arg1).state;
        return arg1;
    }
}
