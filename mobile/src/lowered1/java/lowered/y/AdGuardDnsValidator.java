package lowered.y;

/** AdGuardDnsValidator.kt (y.a) */
public final class AdGuardDnsValidator {
    /** Ly/a$a; */
    public static Object a;
    /** LC3/n; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y.AdGuardDnsValidator$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y.AdGuardDnsValidator$a) o0).$init(o1);
        api.y.AdGuardDnsValidator.a = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.y.AdGuardDnsValidator.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.y.AdGuardDnsValidator.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "upstream";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        api.com.adguard.dnslibs.proxy.DnsStamp.parse(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    o0 = api.y.AdGuardDnsValidator.b;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid DNS upstream format: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(arg1);
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }
}
