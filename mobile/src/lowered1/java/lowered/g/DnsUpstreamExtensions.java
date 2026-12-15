package lowered.g;

/** DnsUpstreamExtensions.kt (g.g) */
public final class DnsUpstreamExtensions {

    /** a(Ljava/util/List;)LI3/c; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.g.DnsUpstreamExtensions.b(o2);
                    if (o3 != null) { block = 5; continue; }
                case 3:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "udp://";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.g.DnsUpstreamExtensions.b(o2);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    arg1 = api.I3.DnsServerType.Multitypes;
                    return arg1;
                case 8:
                    o1 = o3;
                    block = 1; continue;
                case 9:
                    return o1;
            }
        }
    }

    /** b(Ljava/lang/String;)LI3/c; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = api.com.adguard.dnslibs.proxy.DnsStamp.parse(arg1);
                        arg1 = ((api.com.adguard.dnslibs.proxy.DnsStamp) arg1).getProto();
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA0 = -1;
                    block = 7; continue;
                case 6:
                    o1 = api.g.DnsUpstreamExtensions$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o1)[iA0];
                case 7:
                    i1 = 1;
                    if (iA0 == i1) { block = 17; continue; }
                case 8:
                    i1 = 2;
                    if (iA0 == i1) { block = 16; continue; }
                case 9:
                    i1 = 3;
                    if (iA0 == i1) { block = 15; continue; }
                case 10:
                    i1 = 4;
                    if (iA0 == i1) { block = 14; continue; }
                case 11:
                    i1 = 5;
                    if (iA0 == i1) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    o0 = api.I3.DnsServerType.Regular;
                    block = 18; continue;
                case 14:
                    o0 = api.I3.DnsServerType.Encrypted;
                    block = 18; continue;
                case 15:
                    o0 = api.I3.DnsServerType.DoQ;
                    block = 18; continue;
                case 16:
                    o0 = api.I3.DnsServerType.DoT;
                    block = 18; continue;
                case 17:
                    o0 = api.I3.DnsServerType.DoH;
                case 18:
                    return o0;
            }
        }
    }
}
