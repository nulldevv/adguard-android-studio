package p361i1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.corelibs.network.Protocol;
import java.net.InetSocketAddress;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Logger2;
import p191T0.NetworkRule;
import p323e7.Unit;
import p337g.PortRangeExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i1.c, reason: use source file name */
/* JADX INFO: compiled from: IPv6RoutingOverNatSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0087\u0001\u0010\u0018\u001a\u00020\u00172\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002¢\u0006\u0004\b\"\u0010!J?\u0010#\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b#\u0010$J%\u0010%\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b%\u0010!J%\u0010&\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b&\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010(R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)¨\u0006*"}, m34209d2 = {"Li1/c;", "", "Li1/i;", "kit", "LC3/n;", "log", "Lkotlin/Function1;", "", "Le7/E;", "runCommand", "<init>", "(Li1/i;LC3/n;Lkotlin/jvm/functions/Function1;)V", "", "", "", "excludedUidsWithPackageNames", "LT0/b;", "dnsRedirectRules", "networksToExclude", "excludedForQuicUidsWithPackageNames", "quicPorts", "redirectPorts", "suitableRedirectRulesExceptDns", "", "f", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z", "ip6tables", "g", "(Ljava/lang/String;)V", "c", "(Ljava/lang/String;Ljava/util/Map;)V", "redirectRules", "h", "(Ljava/lang/String;Ljava/util/List;)V", "e", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "a", "b", "Li1/i;", "LC3/n;", "Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IPv6RoutingOverNatSupporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SupporterKit kit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<String, Unit> runCommand;

    /* JADX INFO: renamed from: i1.c$a */
    /* JADX INFO: compiled from: IPv6RoutingOverNatSupporter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32941a;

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
            f32941a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IPv6RoutingOverNatSupporter(SupporterKit kit, Logger2 log, Function1<? super String, Unit> runCommand) {
        Intrinsics3.m34267g(kit, "kit");
        Intrinsics3.m34267g(log, "log");
        Intrinsics3.m34267g(runCommand, "runCommand");
        this.kit = kit;
        this.log = log;
        this.runCommand = runCommand;
    }

    /* JADX INFO: renamed from: a */
    public final void m29728a(String ip6tables, List<Integer> quicPorts) {
        Iterator<T> it = quicPorts.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.runCommand.invoke(ip6tables + " -A ADGUARD_OUTPUT -p udp --dport " + iIntValue + " -j REJECT");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29729b(String ip6tables, List<Integer> redirectPorts) {
        Iterator<T> it = redirectPorts.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.runCommand.invoke(ip6tables + " -A ADGUARD_INPUT -p tcp --dport " + iIntValue + " '!' -i lo -j REJECT --reject-with tcp-reset");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29730c(String ip6tables, Map<Integer, ? extends List<String>> excludedUidsWithPackageNames) {
        Iterator<Map.Entry<Integer, ? extends List<String>>> it = excludedUidsWithPackageNames.entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().getKey().intValue();
            this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -m owner --uid-owner " + iIntValue + " -j RETURN");
            this.runCommand.invoke(ip6tables + " -A ADGUARD_OUTPUT -m owner --uid-owner " + iIntValue + " -j RETURN");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29731d(String ip6tables, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts) {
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
    public final void m29732e(String ip6tables, List<String> networksToExclude) {
        for (String str : networksToExclude) {
            this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -d " + str + " -j RETURN");
        }
        this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -d ::1 -j RETURN");
    }

    /* JADX INFO: renamed from: f */
    public final boolean m29733f(Map<Integer, ? extends List<String>> excludedUidsWithPackageNames, List<NetworkRule> dnsRedirectRules, List<String> networksToExclude, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts, List<Integer> redirectPorts, List<NetworkRule> suitableRedirectRulesExceptDns) {
        Intrinsics3.m34267g(excludedUidsWithPackageNames, "excludedUidsWithPackageNames");
        Intrinsics3.m34267g(dnsRedirectRules, "dnsRedirectRules");
        Intrinsics3.m34267g(networksToExclude, "networksToExclude");
        Intrinsics3.m34267g(excludedForQuicUidsWithPackageNames, "excludedForQuicUidsWithPackageNames");
        Intrinsics3.m34267g(quicPorts, "quicPorts");
        Intrinsics3.m34267g(redirectPorts, "redirectPorts");
        Intrinsics3.m34267g(suitableRedirectRulesExceptDns, "suitableRedirectRulesExceptDns");
        this.log.info("Request 'configure IPv6 system routes using a nat table' received");
        String strM33053b = this.kit.m29785d().m33053b();
        if (strM33053b == null) {
            this.log.error("The 'ip6tables' file is not found, can't configure routes");
            return false;
        }
        m29734g(strM33053b);
        m29730c(strM33053b, excludedUidsWithPackageNames);
        m29735h(strM33053b, dnsRedirectRules);
        m29732e(strM33053b, networksToExclude);
        m29731d(strM33053b, excludedForQuicUidsWithPackageNames, quicPorts);
        m29728a(strM33053b, quicPorts);
        m29729b(strM33053b, redirectPorts);
        m29735h(strM33053b, suitableRedirectRulesExceptDns);
        this.log.info("System IPv6 routes have been configured successfully");
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m29734g(String ip6tables) {
        this.runCommand.invoke(ip6tables + " -t nat -N ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -t nat -I OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -N ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -I OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -N ADGUARD_INPUT");
        this.runCommand.invoke(ip6tables + " -I INPUT -j ADGUARD_INPUT");
    }

    /* JADX INFO: renamed from: h */
    public final void m29735h(String ip6tables, List<NetworkRule> redirectRules) {
        for (NetworkRule networkRule : redirectRules) {
            InetSocketAddress redirectAddress = networkRule.getRedirectAddress();
            if (redirectAddress != null) {
                int port = redirectAddress.getPort();
                String destinationAddress = networkRule.getDestinationAddress();
                if (destinationAddress == null) {
                    destinationAddress = "::0/0";
                }
                String strM28749a = PortRangeExtensions.m28749a(networkRule.getDestinationPortRange());
                int i10 = a.f32941a[networkRule.getProtocol().ordinal()];
                if (i10 == 1) {
                    this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -p tcp -d " + destinationAddress + " --dport " + strM28749a + " -j REDIRECT --to " + port);
                } else if (i10 == 2) {
                    this.runCommand.invoke(ip6tables + " -t nat -A ADGUARD_OUTPUT -p udp -d " + destinationAddress + " --dport " + strM28749a + " -j REDIRECT --to " + port);
                }
            }
        }
    }
}
