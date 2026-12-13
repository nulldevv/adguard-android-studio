package p260c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.corelibs.network.Protocol;
import java.net.InetSocketAddress;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p118N0.NetworkRule;
import p309g.PortRangeExtensions;
import p376m6.Unit;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c1.c, reason: use source file name */
/* JADX INFO: compiled from: IPv6RoutingOverNatSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0087\u0001\u0010\u0018\u001a\u00020\u00172\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002¢\u0006\u0004\b\"\u0010!J?\u0010#\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b#\u0010$J%\u0010%\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b%\u0010!J%\u0010&\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b&\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010(R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)¨\u0006*"}, m19802d2 = {"Lc1/c;", "", "Lc1/i;", "kit", "LF2/n;", "log", "Lkotlin/Function1;", "", "Lm6/E;", "runCommand", "<init>", "(Lc1/i;LF2/n;Lkotlin/jvm/functions/Function1;)V", "", "", "", "excludedUidsWithPackageNames", "LN0/b;", "dnsRedirectRules", "networksToExclude", "excludedForQuicUidsWithPackageNames", "quicPorts", "redirectPorts", "suitableRedirectRulesExceptDns", "", "f", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z", "ip6tables", "g", "(Ljava/lang/String;)V", "c", "(Ljava/lang/String;Ljava/util/Map;)V", "redirectRules", "h", "(Ljava/lang/String;Ljava/util/List;)V", "e", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "a", "b", "Lc1/i;", "LF2/n;", "Lkotlin/jvm/functions/Function1;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IPv6RoutingOverNatSupporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SupporterKit kit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<String, Unit> runCommand;

    /* JADX INFO: renamed from: c1.c$a */
    /* JADX INFO: compiled from: IPv6RoutingOverNatSupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8450a;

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
            f8450a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IPv6RoutingOverNatSupporter(SupporterKit kit, Logger2 log, Function1<? super String, Unit> runCommand) {
        Intrinsics.m19859f(kit, "kit");
        Intrinsics.m19859f(log, "log");
        Intrinsics.m19859f(runCommand, "runCommand");
        this.kit = kit;
        this.log = log;
        this.runCommand = runCommand;
    }

    /* JADX INFO: renamed from: a */
    public final void m10140a(String ip6tables, List<Integer> quicPorts) {
        Iterator<T> it = quicPorts.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.runCommand.invoke(ip6tables + " -A ADGUARD_OUTPUT -p udp --dport " + iIntValue + " -j REJECT");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10141b(String ip6tables, List<Integer> redirectPorts) {
        Iterator<T> it = redirectPorts.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.runCommand.invoke(ip6tables + " -A ADGUARD_INPUT -p tcp --dport " + iIntValue + " '!' -i lo -j REJECT --reject-with tcp-reset");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10142c(String ip6tables, Map<Integer, ? extends List<String>> excludedUidsWithPackageNames) {
        Iterator<Map.Entry<Integer, ? extends List<String>>> it = excludedUidsWithPackageNames.entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().getKey().intValue();
            this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -m owner --uid-owner " + iIntValue + " -j RETURN");
            this.runCommand.invoke(ip6tables + " -A ADGUARD_OUTPUT -m owner --uid-owner " + iIntValue + " -j RETURN");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10143d(String ip6tables, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts) {
        Iterator<Map.Entry<Integer, ? extends List<String>>> it = excludedForQuicUidsWithPackageNames.entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().getKey().intValue();
            Iterator<T> it2 = quicPorts.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = ((Number) it2.next()).intValue();
                this.runCommand.invoke(ip6tables + " -A ADGUARD_OUTPUT -p udp -m owner --uid-owner " + iIntValue + " --dport " + iIntValue2 + " -j RETURN");
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m10144e(String ip6tables, List<String> networksToExclude) {
        for (String str : networksToExclude) {
            this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -d " + str + " -j RETURN");
        }
        this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -d ::1 -j RETURN");
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10145f(Map<Integer, ? extends List<String>> excludedUidsWithPackageNames, List<NetworkRule> dnsRedirectRules, List<String> networksToExclude, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts, List<Integer> redirectPorts, List<NetworkRule> suitableRedirectRulesExceptDns) {
        Intrinsics.m19859f(excludedUidsWithPackageNames, "excludedUidsWithPackageNames");
        Intrinsics.m19859f(dnsRedirectRules, "dnsRedirectRules");
        Intrinsics.m19859f(networksToExclude, "networksToExclude");
        Intrinsics.m19859f(excludedForQuicUidsWithPackageNames, "excludedForQuicUidsWithPackageNames");
        Intrinsics.m19859f(quicPorts, "quicPorts");
        Intrinsics.m19859f(redirectPorts, "redirectPorts");
        Intrinsics.m19859f(suitableRedirectRulesExceptDns, "suitableRedirectRulesExceptDns");
        this.log.info("Request 'configure IPv6 system routes using a nat table' received");
        String strM21424b = this.kit.m10197d().m21424b();
        if (strM21424b == null) {
            this.log.error("The 'ip6tables' file is not found, can't configure routes");
            return false;
        }
        m10146g(strM21424b);
        m10142c(strM21424b, excludedUidsWithPackageNames);
        m10147h(strM21424b, dnsRedirectRules);
        m10144e(strM21424b, networksToExclude);
        m10143d(strM21424b, excludedForQuicUidsWithPackageNames, quicPorts);
        m10140a(strM21424b, quicPorts);
        m10141b(strM21424b, redirectPorts);
        m10147h(strM21424b, suitableRedirectRulesExceptDns);
        this.log.info("System IPv6 routes have been configured successfully");
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m10146g(String ip6tables) {
        this.runCommand.invoke(ip6tables + " -t nat -N ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -t nat -I OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -N ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -I OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -N ADGUARD_INPUT");
        this.runCommand.invoke(ip6tables + " -I INPUT -j ADGUARD_INPUT");
    }

    /* JADX INFO: renamed from: h */
    public final void m10147h(String ip6tables, List<NetworkRule> redirectRules) {
        for (NetworkRule networkRule : redirectRules) {
            InetSocketAddress redirectAddress = networkRule.getRedirectAddress();
            if (redirectAddress != null) {
                int port = redirectAddress.getPort();
                String destinationAddress = networkRule.getDestinationAddress();
                if (destinationAddress == null) {
                    destinationAddress = "::0/0";
                }
                String strM15000a = PortRangeExtensions.m15000a(networkRule.getDestinationPortRange());
                int i9 = a.f8450a[networkRule.getProtocol().ordinal()];
                if (i9 == 1) {
                    this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -p tcp -d " + destinationAddress + " --dport " + strM15000a + " -j REDIRECT --to " + port);
                } else if (i9 == 2) {
                    this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -p udp -d " + destinationAddress + " --dport " + strM15000a + " -j REDIRECT --to " + port);
                }
            }
        }
    }
}
