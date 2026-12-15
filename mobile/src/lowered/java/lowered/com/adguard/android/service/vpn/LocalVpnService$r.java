package lowered.com.adguard.android.service.vpn;

/** LocalVpnService.kt (com.adguard.android.service.vpn.LocalVpnService$r) */
public final class LocalVpnService$r {
    /** Lcom/adguard/corelibs/tcpip/NativeTcpIpStack; */
    public Object e;
    /** Lcom/adguard/android/service/vpn/LocalVpnService; */
    public Object i;

    /** <init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;Lcom/adguard/android/service/vpn/LocalVpnService;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.vpn.LocalVpnService$r) self).e = arg1;
        ((api.com.adguard.android.service.vpn.LocalVpnService$r) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.service.vpn.LocalVpnService$r) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
                    o2 = "The native stack is starting...";
                    ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                case 1:
                    try {
                        o1 = ((api.com.adguard.android.service.vpn.LocalVpnService$r) self).e;
                        ((api.com.adguard.corelibs.tcpip.NativeTcpIpStack) o1).run();
                        o0 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o0);
                        o1 = "The native stack has finished its work";
                        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o2 = "The native stack has finished its work unexpectedly";
                    ((api.C3.AsyncLoggerDecorator) o1).info(o2, o0);
                    o0 = ((api.com.adguard.android.service.vpn.LocalVpnService$r) self).i;
                    o1 = api.com.adguard.android.service.vpn.SupportClasses$a.NativeStackFinishedUnexpectedly;
                    api.com.adguard.android.service.vpn.LocalVpnService.d(o0, o1);
                    block = 7; continue;
                case 6:
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService$a.n(o1);
                    o2 = "The TCP/IP stack failed to start";
                    ((api.C3.AsyncLoggerDecorator) o1).warn(o2, o0);
                case 7:
                    return;
            }
        }
    }
}
