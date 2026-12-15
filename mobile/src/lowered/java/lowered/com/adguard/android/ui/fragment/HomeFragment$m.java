package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$m) */
public final class HomeFragment$m {
    public int nameStatistic;
    public String valueStatistic;
    public int color;
    public int drawable;
    public int size;
    /** Lcom/adguard/android/model/Card; */
    public Object card;
    /** Lkotlin/jvm/functions/Function1; */
    public Object openStories;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object n;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILjava/lang/String;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i14 = 0;
        o9 = self;
        i10 = arg2;
        o11 = arg3;
        o12 = arg7;
        o13 = arg8;
        o0 = "valueStatistic";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "card";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "openStories";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o3 = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$m) o9).n = o3;
        i14 = api.e.g.R2;
        o15 = api.com.adguard.android.ui.fragment.HomeFragment$m$a.$allocate();
        o0 = o15;
        o1 = arg3;
        i2 = arg4;
        i4 = arg2;
        i5 = arg5;
        i6 = arg6;
        o7 = arg8;
        o8 = arg7;
        ((api.com.adguard.android.ui.fragment.HomeFragment$m$a) o0).$init(o1, i2, o3, i4, i5, i6, o7, o8);
        o4 = api.com.adguard.android.ui.fragment.HomeFragment$m$b.e;
        o5 = api.com.adguard.android.ui.fragment.HomeFragment$m$c.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$m$c) o5).$init(i10);
        i7 = 36;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i1 = i14;
        o2 = o15;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.HomeFragment$m) o9).nameStatistic = i10;
        ((api.com.adguard.android.ui.fragment.HomeFragment$m) o9).valueStatistic = o11;
        i0 = arg4;
        ((api.com.adguard.android.ui.fragment.HomeFragment$m) o9).color = i0;
        i0 = arg5;
        ((api.com.adguard.android.ui.fragment.HomeFragment$m) o9).drawable = i0;
        i0 = arg6;
        ((api.com.adguard.android.ui.fragment.HomeFragment$m) o9).size = i0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$m) o9).card = o12;
        ((api.com.adguard.android.ui.fragment.HomeFragment$m) o9).openStories = o13;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/HomeFragment$m;)I */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.HomeFragment$m) arg1).nameStatistic;
        return iA0;
    }
}
