package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) */
public final class RequestDetailsFragment$d {
    public String name;
    /** Ljava/lang/CharSequence; */
    public Object value;
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        i0 = 0;
        o0 = null;
        o3 = new api.java.lang.Object[i0];
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        i2 = arg2;
        oA2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
        o3 = new api.java.lang.Object[i0];
        i2 = arg3;
        oA3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) self).$init(arg1, oA2, oA3);
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIII)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        i0 = 0;
        o0 = null;
        o3 = new api.java.lang.Object[i0];
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        i2 = arg2;
        oA2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
        oA3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.y(arg1, arg3, arg4, arg5);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) self).$init(arg1, oA2, oA3);
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/CharSequence;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, oA2 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i0 = 0;
        o0 = null;
        o3 = new api.java.lang.Object[i0];
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        i2 = arg2;
        oA2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) self).$init(arg1, oA2, arg3);
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;Ljava/lang/CharSequence;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) self).i = arg1;
        i2 = api.e.g.g4;
        o3 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d$a) o3).$init(arg2, arg3);
        i8 = 60;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$C) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) self).name = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d) self).value = arg3;
        return;
    }
}
