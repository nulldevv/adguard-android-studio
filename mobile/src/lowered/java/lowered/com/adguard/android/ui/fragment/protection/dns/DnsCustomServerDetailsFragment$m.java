package lowered.com.adguard.android.ui.fragment.protection.dns;

/** com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$m */
public final class DnsCustomServerDetailsFragment$m {
    /** LC5/b; */
    public Object e;

    /** <init>(LC5/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$m) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$m) self).e;
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.L2.b$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Boolean.FALSE;
                case 2:
                    i1 = (o0 instanceof api.L2.b$b$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.L2.b$b$b.class);
                    i0 = ((api.L2.b$b$b) o0).a();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i2 = 1;
                case 5:
                    o0 = api.java.lang.Boolean.valueOf(i2);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$m) self).invoke();
        return o0;
    }
}
