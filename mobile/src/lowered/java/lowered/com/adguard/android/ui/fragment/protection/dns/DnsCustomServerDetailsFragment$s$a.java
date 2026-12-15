package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsCustomServerDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$a) */
public final class DnsCustomServerDetailsFragment$s$a {
    /** LI3/b; */
    public Object e;

    /** <init>(LI3/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.e.l.g5;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$a) self).e;
                    o1 = ((api.I3.DnsServer) o1).getName();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i3 = 1;
                case 3:
                    try {
                        o1 = api.java.util.Arrays.copyOf(o1, i3);
                        o2 = ((api.android.content.Context) arg1).getString(i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = "";
                case 6:
                    return o2;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$a) self).a(arg1);
        return arg1;
    }
}
