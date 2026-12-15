package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i) */
public final class RequestDetailsFragment$i {
    public String name;
    public String value;
    public int endIcon;
    /** LH0/a; */
    public Object originalCertificateInfo;
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;ILH0/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i5 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = "value";
        o4 = arg3;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "originalCertificateInfo";
        o6 = arg5;
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        i0 = 0;
        o0 = null;
        o9 = new api.java.lang.Object[i0];
        i11 = 4;
        i12 = 0;
        o12 = null;
        i10 = 0;
        o10 = null;
        o7 = arg1;
        i8 = arg2;
        o3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o7, i8, o9, o10, i11, o12);
        o1 = self;
        o2 = arg1;
        i5 = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i) o1).$init(o2, o3, o4, i5, o6);
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;Ljava/lang/String;ILH0/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "originalCertificateInfo";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i) self).k = arg1;
        i2 = api.e.g.f4;
        o0 = api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i$a.$allocate();
        o3 = o0;
        o4 = arg2;
        o5 = arg3;
        i6 = arg4;
        o7 = arg1;
        o8 = arg5;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i$a) o3).$init(o4, o5, i6, o7, o8);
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
        ((api.N4.RecyclerEntities$A) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i) self).name = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i) self).value = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i) self).endIcon = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i) self).originalCertificateInfo = arg5;
        return;
    }
}
