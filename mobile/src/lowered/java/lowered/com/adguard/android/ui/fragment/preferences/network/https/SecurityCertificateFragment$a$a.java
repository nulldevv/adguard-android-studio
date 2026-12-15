package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) */
public final class SecurityCertificateFragment$a$a {
    public int e;
    public int i;
    public String j;
    public boolean k;

    /** <init>(IILjava/lang/String;Z)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) self).k = arg4;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) self).e;
                    iA3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) self).j;
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) self).k;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).r(iA1, iA3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleNote2(o0);
                    iA1 = 0;
                    arg1 = null;
                    iA3 = 2;
                    i0 = 0;
                    o0 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = api.e.b.I;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleNoteColorByAttr(i1);
                    i1 = api.e.e.K0;
                    api.p5.StartImage$a.a(arg2, i1, i0, iA3, arg1);
                    block = 3; continue;
                case 2:
                    i1 = api.e.e.e3;
                    api.p5.StartImage$a.a(arg2, i1, i0, iA3, arg1);
                    iA1 = api.e.b.E;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleNoteColorByAttr(iA1);
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
