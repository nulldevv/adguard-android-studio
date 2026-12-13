package p260c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.Protocol;
import java.net.InetSocketAddress;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p118N0.NetworkRule;
import p309g.PortRangeExtensions;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Unit;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: c1.a, reason: use source file name */
/* JADX INFO: compiled from: IPv4RoutingSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0087\u0001\u0010\u001c\u001a\u00020\u000e2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00130\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00130\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J1\u0010!\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\t2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00130\u0011H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010$\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0004\b$\u0010%J%\u0010&\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0013H\u0002¢\u0006\u0004\b&\u0010%J?\u0010'\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\t2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00130\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0013H\u0002¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0013H\u0002¢\u0006\u0004\b)\u0010%J%\u0010*\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0013H\u0002¢\u0006\u0004\b*\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010/R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\t038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00104¨\u00066"}, m19802d2 = {"Lc1/a;", "", "LF2/n;", "log", "Lkotlin/Function0;", "", "iptablesExecutableFileCode", "ip6tablesExecutableFileCode", "Lkotlin/Function1;", "", "Lm6/E;", "runCommand", "<init>", "(LF2/n;LB6/a;LB6/a;Lkotlin/jvm/functions/Function1;)V", "", "k", "()Z", "", "", "", "excludedUidsWithPackageNames", "LN0/b;", "dnsRedirectRules", "networksToExclude", "excludedForQuicUidsWithPackageNames", "quicPorts", "redirectPorts", "suitableRedirectRulesExceptDns", "h", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z", "iptables", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "e", "(Ljava/lang/String;Ljava/util/Map;)V", "redirectRules", "j", "(Ljava/lang/String;Ljava/util/List;)V", "g", "f", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "c", DateTokenConverter.CONVERTER_KEY, "a", "LF2/n;", "b", "LB6/a;", "Lkotlin/jvm/functions/Function1;", "Lc1/i;", "Lc1/i;", "kit", "Lm2/a;", "Lm2/a;", "iptablesPathBox", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IPv4RoutingSupporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC0107a<byte[]> iptablesExecutableFileCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<String, Unit> runCommand;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SupporterKit kit;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CacheBox<String> iptablesPathBox;

    /* JADX INFO: renamed from: c1.a$a */
    /* JADX INFO: compiled from: IPv4RoutingSupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8441a;

        static {
            int[] iArr = new int[Protocol.values().length];
            try {
                iArr[Protocol.TCP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Protocol.UDP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8441a = iArr;
        }
    }

    /* JADX INFO: renamed from: c1.a$b */
    /* JADX INFO: compiled from: IPv4RoutingSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: c1.a$b$a */
        /* JADX INFO: compiled from: IPv4RoutingSupporter.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"", "a", "()[B"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<byte[]> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ IPv4RoutingSupporter f8443e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IPv4RoutingSupporter iPv4RoutingSupporter) {
                super(0);
                this.f8443e = iPv4RoutingSupporter;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final byte[] invoke() {
                return (byte[]) this.f8443e.iptablesExecutableFileCode.invoke();
            }
        }

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return IPv4RoutingSupporter.this.kit.m10200g("/system/bin/iptables", new a(IPv4RoutingSupporter.this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IPv4RoutingSupporter(Logger2 log, InterfaceC0107a<byte[]> iptablesExecutableFileCode, InterfaceC0107a<byte[]> ip6tablesExecutableFileCode, Function1<? super String, Unit> runCommand) {
        Intrinsics.m19859f(log, "log");
        Intrinsics.m19859f(iptablesExecutableFileCode, "iptablesExecutableFileCode");
        Intrinsics.m19859f(ip6tablesExecutableFileCode, "ip6tablesExecutableFileCode");
        Intrinsics.m19859f(runCommand, "runCommand");
        this.log = log;
        this.iptablesExecutableFileCode = iptablesExecutableFileCode;
        this.runCommand = runCommand;
        this.kit = new SupporterKit(log, ip6tablesExecutableFileCode);
        this.iptablesPathBox = new CacheBox<>(CacheExpire.b.f18368b, false, false, new b(), 6, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m10129c(String iptables, List<Integer> quicPorts) {
        Iterator<T> it = quicPorts.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.runCommand.invoke(iptables + " -A ADGUARD_OUTPUT -p udp --dport " + iIntValue + " -j REJECT");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10130d(String iptables, List<Integer> redirectPorts) {
        Iterator<T> it = redirectPorts.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.runCommand.invoke(iptables + " -A ADGUARD_INPUT -p tcp --dport " + iIntValue + " '!' -i lo -j REJECT --reject-with tcp-reset");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m10131e(String iptables, Map<Integer, ? extends List<String>> excludedUidsWithPackageNames) {
        Iterator<Map.Entry<Integer, ? extends List<String>>> it = excludedUidsWithPackageNames.entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().getKey().intValue();
            this.runCommand.invoke(iptables + " -t nat -A ADGUARD_OUTPUT -m owner --uid-owner " + iIntValue + " -j RETURN");
            this.runCommand.invoke(iptables + " -A ADGUARD_OUTPUT -m owner --uid-owner " + iIntValue + " -j RETURN");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m10132f(String iptables, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts) {
        Iterator<Map.Entry<Integer, ? extends List<String>>> it = excludedForQuicUidsWithPackageNames.entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().getKey().intValue();
            Iterator<T> it2 = quicPorts.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = ((Number) it2.next()).intValue();
                this.runCommand.invoke(iptables + " -A ADGUARD_OUTPUT -p udp -m owner --uid-owner " + iIntValue + " --dport " + iIntValue2 + " -j RETURN");
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m10133g(String iptables, List<String> networksToExclude) {
        for (String str : networksToExclude) {
            this.runCommand.invoke(iptables + " -t nat -A ADGUARD_OUTPUT -d " + str + " -j RETURN");
        }
        this.runCommand.invoke(iptables + " -t nat -A ADGUARD_OUTPUT -d 127.0.0.1 -j RETURN");
    }

    /* JADX INFO: renamed from: h */
    public final boolean m10134h(Map<Integer, ? extends List<String>> excludedUidsWithPackageNames, List<NetworkRule> dnsRedirectRules, List<String> networksToExclude, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts, List<Integer> redirectPorts, List<NetworkRule> suitableRedirectRulesExceptDns) {
        Intrinsics.m19859f(excludedUidsWithPackageNames, "excludedUidsWithPackageNames");
        Intrinsics.m19859f(dnsRedirectRules, "dnsRedirectRules");
        Intrinsics.m19859f(networksToExclude, "networksToExclude");
        Intrinsics.m19859f(excludedForQuicUidsWithPackageNames, "excludedForQuicUidsWithPackageNames");
        Intrinsics.m19859f(quicPorts, "quicPorts");
        Intrinsics.m19859f(redirectPorts, "redirectPorts");
        Intrinsics.m19859f(suitableRedirectRulesExceptDns, "suitableRedirectRulesExceptDns");
        this.log.info("Request 'configure system IPv4 routes' received");
        String strM21424b = this.iptablesPathBox.m21424b();
        if (strM21424b == null) {
            this.log.warn("The 'iptables' file is not found, can't configure");
            return false;
        }
        m10135i(strM21424b);
        m10131e(strM21424b, excludedUidsWithPackageNames);
        m10136j(strM21424b, dnsRedirectRules);
        m10133g(strM21424b, networksToExclude);
        m10132f(strM21424b, excludedForQuicUidsWithPackageNames, quicPorts);
        m10129c(strM21424b, quicPorts);
        m10130d(strM21424b, redirectPorts);
        m10136j(strM21424b, suitableRedirectRulesExceptDns);
        this.log.info("System IPv4 routes have been configured successfully");
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m10135i(String iptables) {
        this.runCommand.invoke(iptables + " -t nat -N ADGUARD_OUTPUT");
        this.runCommand.invoke(iptables + " -t nat -I OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(iptables + " -N ADGUARD_OUTPUT");
        this.runCommand.invoke(iptables + " -I OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(iptables + " -N ADGUARD_INPUT");
        this.runCommand.invoke(iptables + " -I INPUT -j ADGUARD_INPUT");
    }

    /* JADX INFO: renamed from: j */
    public final void m10136j(String iptables, List<NetworkRule> redirectRules) {
        for (NetworkRule networkRule : redirectRules) {
            InetSocketAddress redirectAddress = networkRule.getRedirectAddress();
            if (redirectAddress != null) {
                int port = redirectAddress.getPort();
                String destinationAddress = networkRule.getDestinationAddress();
                if (destinationAddress == null) {
                    destinationAddress = "0.0.0.0/0";
                }
                String strM15000a = PortRangeExtensions.m15000a(networkRule.getDestinationPortRange());
                int i9 = a.f8441a[networkRule.getProtocol().ordinal()];
                if (i9 == 1) {
                    this.runCommand.invoke(iptables + " -t nat -A ADGUARD_OUTPUT -p tcp -d " + destinationAddress + " --dport " + strM15000a + " -j REDIRECT --to " + port);
                } else if (i9 == 2) {
                    this.runCommand.invoke(iptables + " -t nat -A ADGUARD_OUTPUT -p udp -d " + destinationAddress + " --dport " + strM15000a + " -j REDIRECT --to " + port);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10137k() {
        this.log.info("Request 'reset system IPv4 routes' received");
        String strM21424b = this.iptablesPathBox.m21424b();
        if (strM21424b == null) {
            this.log.warn("The 'iptables' file is not found, can't reset");
            return false;
        }
        this.runCommand.invoke(strM21424b + " -t nat -D OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -t nat -F ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -t nat -X ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -D OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -F ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -X ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -D INPUT -j ADGUARD_INPUT");
        this.runCommand.invoke(strM21424b + " -F ADGUARD_INPUT");
        this.runCommand.invoke(strM21424b + " -X ADGUARD_INPUT");
        this.log.info("System IPv4 routes have been reset successfully");
        return true;
    }
}
