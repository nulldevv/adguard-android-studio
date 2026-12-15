package lowered.N0;

/** ProtectionManager.kt (N0.g$V) */
public final class ProtectionManager$V {
    /** LN0/g; */
    public Object e;
    /** LI2/g; */
    public Object i;

    /** <init>(LN0/g;LI2/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.N0.ProtectionManager$V) self).e = arg1;
        ((api.N0.ProtectionManager$V) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lr2/i;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.N0.ProtectionManager$V) self).e;
                    arg1 = api.N0.ProtectionManager.o(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.N0.ProtectionManager.v();
                    o0 = "Configuration is null during the settings check, do nothing";
                    ((api.F2.AsyncLoggerDecorator) arg1).warn(o0);
                    return;
                case 2:
                    o0 = api.C4.Networker.n;
                    o1 = ((api.N0.ProtectionManager$V) self).e;
                    o1 = api.N0.ProtectionManager.p(o1);
                    i0 = ((api.C4.Networker) o0).w(o1);
                    o1 = ((api.N0.Configuration) arg1).getParamsFromProtectionSettings();
                    i1 = ((api.S0.ProtectionSettingsManager$b) o1).c();
                    o2 = ((api.N0.ProtectionManager$V) self).e;
                    o2 = api.N0.ProtectionManager.A(o2);
                    o3 = ((api.N0.Configuration) arg1).getParamsFromProtectionSettings();
                    o3 = ((api.S0.ProtectionSettingsManager$b) o3).e();
                    o2 = ((api.c1.RoutingManager) o2).g(i0, i1, o3);
                    o3 = ((api.N0.ProtectionManager$V) self).e;
                    o3 = api.N0.ProtectionManager.y(o3);
                    i3 = ((api.S0.ProtectionSettingsManager) o3).v();
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.N0.ProtectionManager$V) self).i;
                    o3 = ((api.I2.ConnectivityStateChanged) o3).b();
                    o3 = ((api.I2.ConnectivityState$f) o3).b();
                    o6 = ((api.N0.ProtectionManager$V) self).i;
                    o6 = ((api.I2.ConnectivityStateChanged) o6).a();
                    o6 = ((api.I2.ConnectivityState$f) o6).b();
                    if (o3 == o6) { block = 6; continue; }
                case 4:
                    o3 = ((api.N0.Configuration) arg1).getParamsFromProtectionSettings();
                    o3 = ((api.S0.ProtectionSettingsManager$b) o3).e();
                    o6 = api.com.adguard.android.storage.RoutingMode.AutoProxy;
                    if (o3 != o6) { block = 6; continue; }
                case 5:
                    i3 = i5;
                    block = 7; continue;
                case 6:
                    i3 = i4;
                case 7:
                    o6 = ((api.N0.Configuration) arg1).getParamsFromRouting();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o6, o2);
                    i2 = i2 ^ i5;
                    if (i2 != 0) { block = 33; continue; }
                case 8:
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    block = 33; continue;
                case 10:
                    o2 = ((api.N0.Configuration) arg1).getParamsFromHttpsFiltering();
                    if (o2 == null) { block = 13; continue; }
                case 11:
                    o2 = ((api.H.HttpsFilteringManager$c) o2).h();
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    i2 = ((api.H.HttpsFilteringState) o2).getHttpsFilteringEnabled();
                    block = 14; continue;
                case 13:
                    i2 = i4;
                case 14:
                    o3 = ((api.N0.Configuration) arg1).getParamsFromHttpsFiltering();
                    if (o3 == null) { block = 16; continue; }
                case 15:
                    i3 = ((api.H.HttpsFilteringManager$c) o3).e();
                    block = 17; continue;
                case 16:
                    i3 = i4;
                case 17:
                    o6 = ((api.N0.ProtectionManager$V) self).e;
                    o6 = api.N0.ProtectionManager.q(o6);
                    o1 = ((api.w.DnsFilteringManager) o6).O1(i1, i2, i3);
                    o2 = ((api.N0.Configuration) arg1).getParamsFromDnsFiltering();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o1);
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    i2 = ((api.N0.Configuration) arg1).getActiveIPv6InterfaceExists();
                    if (i0 == i2) { block = 32; continue; }
                case 19:
                    if (o1 == null) { block = 32; continue; }
                case 20:
                    o2 = api.N0.ProtectionManager.v();
                    o3 = "Parameters from DNS filtering are not the same, let\'s restart the DNS Proxy";
                    ((api.F2.AsyncLoggerDecorator) o2).info(o3);
                    o2 = ((api.N0.Configuration) arg1).getParamsFromOutboundProxy();
                    o2 = ((api.C0.OutboundProxyManager$b) o2).a();
                    if (o2 == null) { block = 25; continue; }
                case 21:
                    o2 = ((api.C0.OutboundProxyManager$b$a) o2).a();
                    if (o2 == null) { block = 25; continue; }
                case 22:
                    o2 = ((api.C0.OutboundProxy) o2).getSettings();
                    if (o2 == null) { block = 25; continue; }
                case 23:
                    i2 = ((api.C0.OutboundProxy$a) o2).getFakeDnsEnabled();
                    if (i2 != i5) { block = 25; continue; }
                case 24:
                    i4 = i5;
                case 25:
                    o2 = ((api.N0.ProtectionManager$V) self).e;
                    o2 = api.N0.ProtectionManager.r(o2);
                    if (o2 != null) { block = 28; continue; }
                case 26:
                    if (i4 == 0) { block = 28; continue; }
                case 27:
                    o2 = api.N0.ProtectionManager.v();
                    o3 = "DNS proxy is null (Fake DNS mode), updating parameters without restart";
                    ((api.F2.AsyncLoggerDecorator) o2).info(o3);
                    ((api.N0.Configuration) arg1).setParamsFromDnsFiltering(o1);
                    ((api.N0.Configuration) arg1).setActiveIPv6InterfaceExists(i0);
                    return;
                case 28:
                    o2 = ((api.N0.ProtectionManager$V) self).e;
                    o2 = api.N0.ProtectionManager.r(o2);
                    if (o2 == null) { block = 31; continue; }
                case 29:
                    o3 = ((api.N0.Configuration) arg1).getOutboundProxyConfiguration();
                    o4 = ((api.N0.Configuration) arg1).getParamsFromProtectionSettings();
                    o4 = ((api.S0.ProtectionSettingsManager$b) o4).e();
                    i2 = ((api.P0.DnsProxyWrapper) o2).J(o1, o3, o4, i0);
                    if (i2 != i5) { block = 31; continue; }
                case 30:
                    ((api.N0.Configuration) arg1).setParamsFromDnsFiltering(o1);
                    ((api.N0.Configuration) arg1).setActiveIPv6InterfaceExists(i0);
                    return;
                case 31:
                    arg1 = api.N0.ProtectionManager.v();
                    o0 = "The DNS proxy restart is failed, let\'s restart the entire protection";
                    ((api.F2.AsyncLoggerDecorator) arg1).info(o0);
                    arg1 = ((api.N0.ProtectionManager$V) self).e;
                    ((api.N0.ProtectionManager) arg1).S0(i5);
                case 32:
                    return;
                case 33:
                    arg1 = api.N0.ProtectionManager.v();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Restart protection. Routing parameters is changed=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    o1 = ", need to reconfigure automatic proxy=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.AsyncLoggerDecorator) arg1).info(o0);
                    arg1 = ((api.N0.ProtectionManager$V) self).e;
                    ((api.N0.ProtectionManager) arg1).S0(i5);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.r2.FlowOperationStatus.class);
        ((api.N0.ProtectionManager$V) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
