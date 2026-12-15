package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$g) */
public final class HomeFragment$g {
    public int size;
    public int summaryRes;
    public int drawableRes;
    /** Lcom/adguard/android/model/Card; */
    public Object card;
    /** Lkotlin/jvm/functions/Function1; */
    public Object openStories;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o11 = null, o12 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i10 = 0, i13 = 0, i14 = 0;
        o9 = self;
        i10 = arg3;
        o11 = arg5;
        o12 = arg6;
        o0 = "card";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "openStories";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o1 = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g) o9).l = o1;
        i7 = api.e.g.T2;
        o8 = api.com.adguard.android.ui.fragment.HomeFragment$g$a.$allocate();
        o0 = o8;
        i2 = arg3;
        i3 = arg4;
        i4 = arg2;
        o5 = arg5;
        o6 = arg6;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$a) o0).$init(o1, i2, i3, i4, o5, o6);
        o4 = api.com.adguard.android.ui.fragment.HomeFragment$g$b.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$b) o4).$init(o11);
        o5 = api.com.adguard.android.ui.fragment.HomeFragment$g$c.$allocate();
        ((api.com.adguard.android.ui.fragment.HomeFragment$g$c) o5).$init(i10);
        i13 = 36;
        i14 = 0;
        o14 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i1 = i7;
        o2 = o8;
        i7 = i13;
        o8 = o14;
        ((api.N4.RecyclerEntities$S) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        i0 = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g) o9).size = i0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g) o9).summaryRes = i10;
        i0 = arg4;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g) o9).drawableRes = i0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g) o9).card = o11;
        ((api.com.adguard.android.ui.fragment.HomeFragment$g) o9).openStories = o12;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/HomeFragment$g;)Lcom/adguard/android/model/Card; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$g) arg1).card;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/fragment/HomeFragment$g;)I */
    public static int j(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.HomeFragment$g) arg1).summaryRes;
        return iA0;
    }
}
