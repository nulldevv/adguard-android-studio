package p260c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.util.Native;
import com.adguard.corelibs.network.Protocol;
import java.io.File;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p041E4.Scp343;
import p041E4.ShellResult;
import p118N0.NetworkRule;
import p197V7.Strings2;
import p309g.PortRangeExtensions;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Unit;
import p443t3.InterfaceC7168a;
import p494y4.Holder;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c1.e, reason: use source file name */
/* JADX INFO: compiled from: IPv6RoutingOverTransparentProxySupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0087\u0001\u0010\u001c\u001a\u00020\u001b2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00120\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00120\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010$J1\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\t2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00120\u0010H\u0002¢\u0006\u0004\b%\u0010&JG\u0010,\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\"\u001a\u00020\t2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110(2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110*H\u0002¢\u0006\u0004\b,\u0010-J%\u0010.\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0002¢\u0006\u0004\b.\u0010/J?\u00100\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\t2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00120\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b0\u00101J%\u00102\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b2\u0010/J%\u00103\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b3\u0010/J\u001f\u00106\u001a\u00020\f2\u0006\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020\u0011H\u0002¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00020\u00112\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110*H\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010@R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010AR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\t0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010D¨\u0006F"}, m19802d2 = {"Lc1/e;", "", "Lc1/i;", "kit", "LF2/n;", "log", "Lt3/a;", "fsAdapter", "Lkotlin/Function0;", "", "initSocketBinaryFilePath", "Lkotlin/Function1;", "Lm6/E;", "runCommand", "<init>", "(Lc1/i;LF2/n;Lt3/a;LB6/a;Lkotlin/jvm/functions/Function1;)V", "", "", "", "excludedUidsWithPackageNames", "LN0/b;", "dnsRedirectRules", "networksToExclude", "excludedForQuicUidsWithPackageNames", "quicPorts", "redirectPorts", "suitableRedirectRulesExceptDns", "", "h", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z", "fd", "processBeforeMakeSocketTransparent", "l", "(ILB6/a;)Z", "ip6tables", "j", "(Ljava/lang/String;)V", "e", "(Ljava/lang/String;Ljava/util/Map;)V", "redirectRules", "", "portsWithOffsets", "Ly4/a;", "offsetCounterHolder", "o", "(Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Ly4/a;)V", "g", "(Ljava/lang/String;Ljava/util/List;)V", "f", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "c", DateTokenConverter.CONVERTER_KEY, "iproute", "offsetCounter", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;I)V", "n", "()Ljava/lang/String;", "k", "(Ly4/a;)I", "a", "Lc1/i;", "b", "LF2/n;", "Lt3/a;", "LB6/a;", "Lkotlin/jvm/functions/Function1;", "Lm2/a;", "Lm2/a;", "initSocketBinaryFilePathBox", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IPv6RoutingOverTransparentProxySupporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SupporterKit kit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC7168a fsAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC0107a<String> initSocketBinaryFilePath;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<String, Unit> runCommand;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final CacheBox<String> initSocketBinaryFilePathBox;

    /* JADX INFO: renamed from: c1.e$a */
    /* JADX INFO: compiled from: IPv6RoutingOverTransparentProxySupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8460a;

        static {
            int[] iArr = new int[Protocol.values().length];
            try {
                iArr[Protocol.TCP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f8460a = iArr;
        }
    }

    /* JADX INFO: renamed from: c1.e$b */
    /* JADX INFO: compiled from: IPv6RoutingOverTransparentProxySupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements InterfaceC0107a<String> {
        public b(Object obj) {
            super(0, obj, IPv6RoutingOverTransparentProxySupporter.class, "provideInitSocketFilePathSync", "provideInitSocketFilePathSync()Ljava/lang/String;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ((IPv6RoutingOverTransparentProxySupporter) this.receiver).m10161n();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IPv6RoutingOverTransparentProxySupporter(SupporterKit kit, Logger2 log, InterfaceC7168a fsAdapter, InterfaceC0107a<String> initSocketBinaryFilePath, Function1<? super String, Unit> runCommand) {
        Intrinsics.m19859f(kit, "kit");
        Intrinsics.m19859f(log, "log");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(initSocketBinaryFilePath, "initSocketBinaryFilePath");
        Intrinsics.m19859f(runCommand, "runCommand");
        this.kit = kit;
        this.log = log;
        this.fsAdapter = fsAdapter;
        this.initSocketBinaryFilePath = initSocketBinaryFilePath;
        this.runCommand = runCommand;
        this.initSocketBinaryFilePathBox = new CacheBox<>(CacheExpire.b.f18368b, false, false, new b(this), 6, null);
    }

    /* JADX INFO: renamed from: m */
    public static final void m10150m(IPv6RoutingOverTransparentProxySupporter this$0, int i9, String transparentSocketPath, String output) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(transparentSocketPath, "$transparentSocketPath");
        Intrinsics.m19859f(output, "output");
        Logger2 logger2 = this$0.log;
        try {
            logger2.info("Output ::: " + output);
            if (Strings2.m7164P(output, "Waiting for", false, 2, null)) {
                Native.sendFdToSocket(i9, transparentSocketPath);
            }
        } catch (Throwable th) {
            logger2.error("The error occurred while making socket transparent", th);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10151c(String ip6tables, List<Integer> quicPorts) {
        Iterator<T> it = quicPorts.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.runCommand.invoke(ip6tables + " -A ADGUARD_OUTPUT -p udp --dport " + iIntValue + " -j REJECT");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10152d(String ip6tables, List<Integer> redirectPorts) {
        Iterator<T> it = redirectPorts.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.runCommand.invoke(ip6tables + " -A ADGUARD_INPUT -p tcp --dport " + iIntValue + " '!' -i lo -j REJECT --reject-with tcp-reset");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m10153e(String ip6tables, Map<Integer, ? extends List<String>> excludedUidsWithPackageNames) {
        Iterator<Map.Entry<Integer, ? extends List<String>>> it = excludedUidsWithPackageNames.entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().getKey().intValue();
            this.runCommand.invoke(ip6tables + " -t mangle -A ADGUARD_OUTPUT -m owner --uid-owner " + iIntValue + " -j RETURN");
            this.runCommand.invoke(ip6tables + " -A ADGUARD_OUTPUT -m owner --uid-owner " + iIntValue + " -j RETURN");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m10154f(String ip6tables, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts) {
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

    /* JADX INFO: renamed from: g */
    public final void m10155g(String ip6tables, List<String> networksToExclude) {
        for (String str : networksToExclude) {
            this.runCommand.invoke(ip6tables + " -t mangle -A ADGUARD_OUTPUT -d " + str + " -j RETURN");
        }
        this.runCommand.invoke(ip6tables + " -t mangle -A ADGUARD_OUTPUT -d ::1 -j RETURN");
    }

    /* JADX INFO: renamed from: h */
    public final boolean m10156h(Map<Integer, ? extends List<String>> excludedUidsWithPackageNames, List<NetworkRule> dnsRedirectRules, List<String> networksToExclude, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts, List<Integer> redirectPorts, List<NetworkRule> suitableRedirectRulesExceptDns) {
        Intrinsics.m19859f(excludedUidsWithPackageNames, "excludedUidsWithPackageNames");
        Intrinsics.m19859f(dnsRedirectRules, "dnsRedirectRules");
        Intrinsics.m19859f(networksToExclude, "networksToExclude");
        Intrinsics.m19859f(excludedForQuicUidsWithPackageNames, "excludedForQuicUidsWithPackageNames");
        Intrinsics.m19859f(quicPorts, "quicPorts");
        Intrinsics.m19859f(redirectPorts, "redirectPorts");
        Intrinsics.m19859f(suitableRedirectRulesExceptDns, "suitableRedirectRulesExceptDns");
        this.log.info("Request 'configure system IPv6 routes using transparent proxy' received");
        HashMap map = new HashMap();
        Holder<Integer> holder = new Holder<>(0);
        String strM21424b = this.kit.m10197d().m21424b();
        if (strM21424b == null) {
            this.log.error("The 'ip6tables' file is not found, can't configure routes");
            return false;
        }
        String strM21424b2 = this.kit.m10199f().m21424b();
        if (strM21424b2 == null) {
            this.log.error("The 'iproute' file is not found, can't configure routes");
            return false;
        }
        if (this.initSocketBinaryFilePathBox.m21424b() == null) {
            this.log.error("The executable file to initialize transparent socket is not found, can't configure routes");
            return false;
        }
        m10158j(strM21424b);
        m10153e(strM21424b, excludedUidsWithPackageNames);
        this.runCommand.invoke(strM21424b + " -t mangle -A ADGUARD_OUTPUT -p tcp -s fe80::/10 -j RETURN");
        this.runCommand.invoke(strM21424b + " -t mangle -A ADGUARD_PREROUTING -p tcp -m socket -j RETURN");
        m10162o(dnsRedirectRules, strM21424b, map, holder);
        m10155g(strM21424b, networksToExclude);
        m10154f(strM21424b, excludedForQuicUidsWithPackageNames, quicPorts);
        m10151c(strM21424b, quicPorts);
        m10152d(strM21424b, redirectPorts);
        m10162o(suitableRedirectRulesExceptDns, strM21424b, map, holder);
        m10157i(strM21424b2, holder.m26194a().intValue());
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m10157i(String iproute, int offsetCounter) {
        for (int i9 = 0; i9 < offsetCounter; i9++) {
            this.runCommand.invoke(iproute + " -6 rule add prio " + (i9 + 8000) + " from all fwmark " + (i9 + 26) + " lookup 800");
        }
        this.runCommand.invoke(iproute + " -6 route add local default dev lo table 800");
    }

    /* JADX INFO: renamed from: j */
    public final void m10158j(String ip6tables) {
        this.runCommand.invoke(ip6tables + " -t mangle -N ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -t mangle -A OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -N ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -I OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(ip6tables + " -t mangle -N ADGUARD_PREROUTING");
        this.runCommand.invoke(ip6tables + " -t mangle -A PREROUTING -j ADGUARD_PREROUTING");
        this.runCommand.invoke(ip6tables + " -N ADGUARD_INPUT");
        this.runCommand.invoke(ip6tables + " -I INPUT -j ADGUARD_INPUT");
    }

    /* JADX INFO: renamed from: k */
    public final int m10159k(Holder<Integer> offsetCounterHolder) {
        int iIntValue = offsetCounterHolder.m26194a().intValue();
        if (iIntValue >= 8) {
            this.log.warn("Offset for fwmark and iproute rules is more than 8, it's dangerous! Contact developers or support.");
        }
        offsetCounterHolder.m26195b(Integer.valueOf(offsetCounterHolder.m26194a().intValue() + 1));
        return iIntValue;
    }

    /* JADX INFO: renamed from: l */
    public final synchronized boolean m10160l(final int fd, InterfaceC0107a<Unit> processBeforeMakeSocketTransparent) {
        Intrinsics.m19859f(processBeforeMakeSocketTransparent, "processBeforeMakeSocketTransparent");
        String strM21424b = this.initSocketBinaryFilePathBox.m21424b();
        if (strM21424b == null) {
            this.log.error("The executable file to initialize transparent socket is not found, can't make the '" + fd + "' socket transparent");
            return false;
        }
        processBeforeMakeSocketTransparent.invoke();
        final String str = this.fsAdapter.mo18832q().mo22545a() + "/ipv6_proxy_init.sock";
        String str2 = strM21424b + " " + str;
        this.log.info("Running the '" + str2 + "' command synchronously");
        Scp343.f979a.m1164c(new String[]{str2}, new ShellResult.c() { // from class: c1.d
            @Override // p041E4.ShellResult.c
            /* JADX INFO: renamed from: a */
            public final void mo1174a(String str3) {
                IPv6RoutingOverTransparentProxySupporter.m10150m(this.f8451a, fd, str, str3);
            }
        });
        boolean zIsSocketTransparent0 = Native.isSocketTransparent0(fd);
        this.log.info("The socket transparent make is finished, isOk=" + zIsSocketTransparent0);
        return zIsSocketTransparent0;
    }

    /* JADX INFO: renamed from: n */
    public final String m10161n() {
        String strInvoke = this.initSocketBinaryFilePath.invoke();
        if (strInvoke == null || !new File(strInvoke).exists()) {
            return null;
        }
        this.runCommand.invoke("chmod 0755 " + strInvoke);
        return strInvoke;
    }

    /* JADX INFO: renamed from: o */
    public final void m10162o(List<NetworkRule> redirectRules, String ip6tables, Map<Integer, Integer> portsWithOffsets, Holder<Integer> offsetCounterHolder) {
        for (NetworkRule networkRule : redirectRules) {
            InetSocketAddress redirectAddress = networkRule.getRedirectAddress();
            if (redirectAddress != null) {
                int port = redirectAddress.getPort();
                Integer numValueOf = Integer.valueOf(port);
                Integer numValueOf2 = portsWithOffsets.get(numValueOf);
                if (numValueOf2 == null) {
                    numValueOf2 = Integer.valueOf(m10159k(offsetCounterHolder));
                    portsWithOffsets.put(numValueOf, numValueOf2);
                }
                int iIntValue = numValueOf2.intValue() + 26;
                String destinationAddress = networkRule.getDestinationAddress();
                if (destinationAddress == null) {
                    destinationAddress = "::0/0";
                }
                String strM15000a = PortRangeExtensions.m15000a(networkRule.getDestinationPortRange());
                if (a.f8460a[networkRule.getProtocol().ordinal()] == 1) {
                    this.runCommand.invoke(ip6tables + " -A ADGUARD_INPUT -m mark --mark " + iIntValue + " -p tcp -d " + destinationAddress + " --dport " + strM15000a + " -j ACCEPT");
                    this.runCommand.invoke(ip6tables + " -t mangle -A ADGUARD_OUTPUT -p tcp -d " + destinationAddress + " --dport " + strM15000a + " -j MARK --set-mark " + iIntValue);
                    this.runCommand.invoke(ip6tables + " -t mangle -A ADGUARD_PREROUTING -p tcp -m mark --mark " + iIntValue + " -j TPROXY --on-port " + port + " --on-ip ::1");
                }
            }
        }
    }
}
