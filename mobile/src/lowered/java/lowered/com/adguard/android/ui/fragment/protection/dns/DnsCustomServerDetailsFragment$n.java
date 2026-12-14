package lowered.com.adguard.android.ui.fragment.protection.dns;

/** com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$n */
public final class DnsCustomServerDetailsFragment$n {
    /** LC5/b; */
    public Object e;

    /** <init>(LC5/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$n) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$n) self).e;
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.L2.b$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Boolean.FALSE;
                case 2:
                    i1 = (o0 instanceof api.L2.b$b$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.L2.b$b$a.class);
                    i0 = ((api.L2.b$b$a) o0).b();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$n) self).invoke();
        return o0;
    }
}
