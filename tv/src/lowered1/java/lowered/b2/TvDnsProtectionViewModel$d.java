package lowered.b2;

/** TvDnsProtectionViewModel.kt (b2.v$d) */
public final class TvDnsProtectionViewModel$d {
    public String e;
    /** Lb2/v; */
    public Object i;

    /** <init>(Ljava/lang/String;Lb2/v;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvDnsProtectionViewModel$d) self).e = arg1;
        ((api.b2.TvDnsProtectionViewModel$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ly4/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b2.TvDnsProtectionViewModel.c();
                    o1 = ((api.b2.TvDnsProtectionViewModel$d) self).e;
                    o2 = ((api.b2.TvDnsProtectionViewModel$d) self).i;
                    i3 = 0;
                    o3 = null;
                case 1:
                    try {
                        o4 = api.com.adguard.dnslibs.proxy.DnsStamp.parse(o1);
                        if (o4 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o5 = ((api.com.adguard.dnslibs.proxy.DnsStamp) o4).getProto();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o2 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o5 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (o5 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i5 = -1;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o6 = api.b2.TvDnsProtectionViewModel$d$a.a;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        i5 = ((int[]) o6)[i5];
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        i6 = 1;
                        if (i5 == i6) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        i6 = 2;
                        if (i5 == i6) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        i6 = 3;
                        if (i5 == i6) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        i6 = 4;
                        if (i5 == i6) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        i6 = 5;
                        if (i5 != i6) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o5 = "quic://";
                        o4 = ((api.com.adguard.dnslibs.proxy.DnsStamp) o4).getProviderName();
                        o1 = api.b2.TvDnsProtectionViewModel.a(o2, o5, o4);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        o4 = api.java.lang.IllegalArgumentException.$allocate();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Invalid proto type ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append$2(o2);
                        o2 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.java.lang.IllegalArgumentException) o4).$init(o2);
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        o5 = "tls://";
                        o4 = ((api.com.adguard.dnslibs.proxy.DnsStamp) o4).getProviderName();
                        o1 = api.b2.TvDnsProtectionViewModel.a(o2, o5, o4);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        o5 = "https://";
                        o6 = ((api.com.adguard.dnslibs.proxy.DnsStamp) o4).getProviderName();
                        o4 = ((api.com.adguard.dnslibs.proxy.DnsStamp) o4).getPath();
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        ((api.java.lang.StringBuilder) o7).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o7).$toString();
                        o1 = api.b2.TvDnsProtectionViewModel.a(o2, o5, o4);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        o1 = ((api.com.adguard.dnslibs.proxy.DnsStamp) o4).getServerAddr();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    o3 = o1;
                    block = 20; continue;
                case 19:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Failed to parse SDNS stamp ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.Logger) o0).error(o1, o2);
                case 20:
                    o0 = api.y4.OptionalHolder.$allocate();
                    ((api.y4.OptionalHolder) o0).$init(o3);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvDnsProtectionViewModel$d) self).a();
        return o0;
    }
}
