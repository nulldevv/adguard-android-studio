package lowered.com.adguard.android.service.vpn;

/** com.adguard.android.service.vpn.LocalVpnService$s */
public final class LocalVpnService$s {
    /** Lcom/adguard/android/service/vpn/LocalVpnService; */
    public Object e;

    /** <init>(Lcom/adguard/android/service/vpn/LocalVpnService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.vpn.LocalVpnService$s) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Ljava/net/InetSocketAddress;)Ljava/lang/Long; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService$s) self).e;
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService.f(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.corelibs.tcpip.NativeTcpIpStack) o0).getTcpConnectionIdBySocketAddress(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    l0 = 0L;
                    block = 6; continue;
                case 5:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                case 6:
                    arg1 = api.java.lang.Long.valueOf(l0);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.net.InetSocketAddress.class);
        arg1 = ((api.com.adguard.android.service.vpn.LocalVpnService$s) self).a(arg1);
        return arg1;
    }
}
