package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) */
public final class SecurityCertificateFragment$X$a$b$a {
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment; */
    public Object e;
    public int i;
    public int j;
    public boolean k;
    public int l;
    /** Lkotlin/jvm/internal/D; */
    public Object m;
    /** Lkotlin/jvm/internal/D; */
    public Object n;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Ly4/p;LD4/j;)V */
    public static void a(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZILkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Ly4/p;LD4/j;)V */
    public static void c(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        o0 = "this$0";
        o10 = arg1;
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$personalCertDeleted";
        o8 = arg6;
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "$intermediateCertDeleted";
        o9 = arg7;
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "dialog";
        o11 = arg8;
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "preloader";
        o1 = arg9;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        ((api.D4.DialogProgressAnimation$j) arg9).start();
        o0 = api.J.SecurityCertificateType.Personal;
        o12 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$a.$allocate();
        o1 = o12;
        o2 = arg1;
        o3 = arg8;
        i4 = arg2;
        i5 = arg3;
        i6 = arg4;
        i7 = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$a) o1).$init(o2, o3, i4, i5, i6, i7);
        o13 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b.$allocate();
        o1 = o13;
        o2 = arg6;
        o3 = arg1;
        o4 = arg8;
        i5 = arg2;
        i6 = arg3;
        i7 = arg4;
        o8 = arg7;
        i9 = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b) o1).$init(o2, o3, o4, i5, i6, i7, o8, i9);
        o1 = arg1;
        o2 = o0;
        o3 = arg8;
        i4 = arg2;
        o5 = o12;
        o6 = o13;
        api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.g0(o1, o2, o3, i4, o5, o6);
        return;
    }

    /** b(LE4/i;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o8 = null, o9 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "$this$negative";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E4.ActButtons$i) arg1).c();
        i1 = api.e.l.Cr;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).e;
        i4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).i;
        i5 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).j;
        i6 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).k;
        i7 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).l;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).m;
        o9 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).n;
        o0 = api.Z1.D.$allocate();
        o2 = o0;
        ((api.Z1.D) o2).$init(o3, i4, i5, i6, i7, o8, o9);
        ((api.E4.ActButtons$i) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$i.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
