package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$c */
public final class SecurityCertificateFragment$c$c {
    /** LS2/i$d; */
    public Object e;

    /** <init>(LS2/i$d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$c) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$c;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$c) self).e;
                    i1 = (o0 instanceof api.S2.i$d$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.S2.i$d$b.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.S2.i$d$b) o0).e();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    block = 6; continue;
                case 5:
                    o0 = o2;
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c) arg1).i();
                    i1 = (arg1 instanceof api.S2.i$d$b ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.S2.i$d$b.class);
                    block = 9; continue;
                case 8:
                    arg1 = o2;
                case 9:
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    iA1 = ((api.S2.i$d$b) arg1).e();
                    o2 = api.java.lang.Boolean.valueOf(iA1);
                case 11:
                    iA1 = api.kotlin.jvm.internal.p.b(o0, o2);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c.class);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$c) self).a(arg1);
        return arg1;
    }
}
