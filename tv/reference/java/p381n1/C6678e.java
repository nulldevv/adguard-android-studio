package p381n1;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.DhcpInfo;
import android.net.VpnService;
import android.net.wifi.WifiManager;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.DnsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p003A2.PendingIntentExtensions;
import p023C4.C0173e;
import p147Q2.CidrRange;
import p201W2.ExcludedApps;
import p282d2.AndroidWorkaroundUtils;
import p382n2.AndroidVersion;
import p386n6.Collections5;
import p386n6._Collections;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n1.e */
/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0002\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u0001H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0004\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a#\u0010\u0007\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\r\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u000f\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0015\u001a\u00020\u0014*\u00060\u0000R\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\tH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001c\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a)\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120$*\b\u0012\u0004\u0012\u00020#0\u0011H\u0002¢\u0006\u0004\b%\u0010&\"\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010(¨\u0006*"}, m19802d2 = {"Landroid/net/VpnService$Builder;", "Landroid/net/VpnService;", "j", "(Landroid/net/VpnService$Builder;)Landroid/net/VpnService$Builder;", "k", "", "dnsModuleEnabled", "b", "(Landroid/net/VpnService$Builder;Z)Landroid/net/VpnService$Builder;", "Landroid/content/Context;", "applicationContext", "Ln1/g;", "configuration", "c", "(Landroid/net/VpnService$Builder;Landroid/content/Context;Ln1/g;)Landroid/net/VpnService$Builder;", DateTokenConverter.CONVERTER_KEY, "(Landroid/net/VpnService$Builder;Ln1/g;)Landroid/net/VpnService$Builder;", "", "LQ2/b;", "routes", "Lm6/E;", "e", "(Landroid/net/VpnService$Builder;Ljava/util/List;)V", "Landroid/app/PendingIntent;", "f", "(Landroid/content/Context;)Landroid/app/PendingIntent;", "LW2/a;", "excludedApps", "a", "(Landroid/net/VpnService$Builder;LW2/a;)Landroid/net/VpnService$Builder;", "gatewayAddress", "g", "(Ln1/g;LQ2/b;)Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "(Ln1/g;)Ljava/util/List;", "", "", "l", "(Ljava/util/List;)Ljava/util/List;", "LF2/n;", "LF2/n;", "LOG", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C6678e {

    /* JADX INFO: renamed from: a */
    public static final Logger2 f18686a = LoggerFactory.f1319a.m1581a("VpnBuilder");

    /* JADX INFO: renamed from: a */
    public static final VpnService.Builder m21770a(VpnService.Builder builder, ExcludedApps excludedApps) {
        Intrinsics.m19859f(builder, "<this>");
        Intrinsics.m19859f(excludedApps, "excludedApps");
        for (Map.Entry<String, Integer> entry : excludedApps.m7306a().entrySet()) {
            String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            try {
                f18686a.info("Excluding app from VPN: name=" + key + " uid=" + iIntValue);
                builder.addDisallowedApplication(key);
            } catch (PackageManager.NameNotFoundException e9) {
                f18686a.warn("Cannot exclude app with name=" + key + " uid=" + iIntValue + " due to error", e9);
            }
        }
        return builder;
    }

    /* JADX INFO: renamed from: b */
    public static final VpnService.Builder m21771b(VpnService.Builder builder, boolean z9) {
        Intrinsics.m19859f(builder, "<this>");
        if (!z9) {
            return builder;
        }
        builder.addDnsServer(DnsConstants.FAKE_DNS_SERVER);
        VpnService.Builder builderAddRoute = builder.addRoute(DnsConstants.FAKE_DNS_SERVER, 32);
        Intrinsics.m19856c(builderAddRoute);
        return builderAddRoute;
    }

    @SuppressLint({"WifiManagerPotentialLeak"})
    /* JADX INFO: renamed from: c */
    public static final VpnService.Builder m21772c(VpnService.Builder builder, Context applicationContext, SupportClasses3 configuration) {
        String strM661a;
        DhcpInfo dhcpInfo;
        Intrinsics.m19859f(builder, "<this>");
        Intrinsics.m19859f(applicationContext, "applicationContext");
        Intrinsics.m19859f(configuration, "configuration");
        builder.addAddress(configuration.getIpv4Address(), 32);
        if (configuration.getForceIPv4DefaultRoute()) {
            f18686a.info("VPN is configured to use the default IPv4 route 0.0.0.0/0 ");
            VpnService.Builder builderAddRoute = builder.addRoute("0.0.0.0", 0);
            Intrinsics.m19858e(builderAddRoute, "addRoute(...)");
            return builderAddRoute;
        }
        if (!configuration.getForceIPv4ComplexRoute() && AndroidWorkaroundUtils.f12104a.m14318a(applicationContext)) {
            f18686a.info("Using default IPv4 routes in the Maxima Telecom Wi-Fi network");
            VpnService.Builder builderAddRoute2 = builder.addRoute("0.0.0.0", 0);
            Intrinsics.m19858e(builderAddRoute2, "addRoute(...)");
            return builderAddRoute2;
        }
        if (configuration.getIncludeGateway()) {
            Object systemService = applicationContext.getSystemService("wifi");
            WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
            if (wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) {
                strM661a = null;
            } else {
                Intrinsics.m19856c(dhcpInfo);
                strM661a = C0173e.f493n.m661a(dhcpInfo.gateway);
            }
            f18686a.info("VPN is configured to use the complex IPv4 route " + strM661a + "/32");
            m21774e(builder, m21776g(configuration, strM661a != null ? CidrRange.INSTANCE.m5384d(strM661a, 32) : null));
        } else {
            m21774e(builder, m21777h(configuration, null, 2, null));
        }
        f18686a.info("Network routes added successfully");
        return builder;
    }

    @SuppressLint({"WifiManagerPotentialLeak"})
    /* JADX INFO: renamed from: d */
    public static final VpnService.Builder m21773d(VpnService.Builder builder, SupportClasses3 configuration) {
        Intrinsics.m19859f(builder, "<this>");
        Intrinsics.m19859f(configuration, "configuration");
        if (!configuration.getIpv6FilteringEnabled()) {
            f18686a.info("IPv6 filtering is disabled by the VPN configuration");
        } else if (configuration.getActiveIPv6InterfaceExists()) {
            f18686a.info("VPN is configured to use the following IPv6 address: " + configuration.getIpv6Address() + "/64");
            builder.addAddress(configuration.getIpv6Address(), 64);
            m21774e(builder, m21778i(configuration));
        } else {
            f18686a.info("No active IPv6 interfaces, do nothing");
        }
        return builder;
    }

    /* JADX INFO: renamed from: e */
    public static final void m21774e(VpnService.Builder builder, List<CidrRange> routes) {
        Intrinsics.m19859f(builder, "<this>");
        Intrinsics.m19859f(routes, "routes");
        f18686a.info("Adding " + routes.size() + " routes to the VPN");
        for (CidrRange cidrRange : routes) {
            Logger2 logger2 = f18686a;
            logger2.debug("Adding route " + cidrRange);
            String strM5377g = cidrRange.m5377g();
            if (strM5377g == null) {
                logger2.warn("Routs '" + cidrRange + "' is null");
            } else {
                try {
                    builder.addRoute(strM5377g, cidrRange.getPrefixLen());
                } catch (Exception e9) {
                    f18686a.error("Cannot add route " + cidrRange, e9);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final PendingIntent m21775f(Context context) {
        Intrinsics.m19859f(context, "<this>");
        PendingIntent activity = PendingIntent.getActivity(context.getApplicationContext(), 0, context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), PendingIntentExtensions.m102a(0));
        Intrinsics.m19858e(activity, "getActivity(...)");
        return activity;
    }

    /* JADX INFO: renamed from: g */
    public static final List<CidrRange> m21776g(SupportClasses3 supportClasses3, CidrRange cidrRange) {
        CidrRange.Companion companion = CidrRange.INSTANCE;
        CidrRange cidrRangeM5384d = companion.m5384d("0.0.0.0", 0);
        if (cidrRangeM5384d == null) {
            List<CidrRange> listM22325m = Collections5.m22325m();
            f18686a.warn("Can't create CIDR range by '0.0.0.0:0'");
            return listM22325m;
        }
        List<CidrRange> listM21906b1 = _Collections.m21906b1(companion.m5385e(cidrRangeM5384d, m21781l(supportClasses3.m21789g())));
        if (cidrRange != null) {
            Iterator<T> it = listM21906b1.iterator();
            while (it.hasNext()) {
                if (((CidrRange) it.next()).m5376f(cidrRange)) {
                    return listM21906b1;
                }
            }
            listM21906b1.add(cidrRange);
        }
        return listM21906b1;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ List m21777h(SupportClasses3 supportClasses3, CidrRange cidrRange, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            cidrRange = null;
        }
        return m21776g(supportClasses3, cidrRange);
    }

    /* JADX INFO: renamed from: i */
    public static final List<CidrRange> m21778i(SupportClasses3 supportClasses3) {
        CidrRange.Companion companion = CidrRange.INSTANCE;
        CidrRange cidrRangeM5384d = companion.m5384d("::0", 0);
        if (cidrRangeM5384d == null) {
            List<CidrRange> listM22325m = Collections5.m22325m();
            f18686a.warn("Can't create CIDR range with '::0:0'");
            return listM22325m;
        }
        CidrRange cidrRangeM5384d2 = companion.m5384d("64:ff9b::", 96);
        if (cidrRangeM5384d2 != null) {
            return companion.m5386f(Collections5.m22328p(cidrRangeM5384d, cidrRangeM5384d2), m21781l(supportClasses3.m21790h()));
        }
        List<CidrRange> listM22325m2 = Collections5.m22325m();
        f18686a.warn("Can't create CIDR range with '64:ff9b:::96'");
        return listM22325m2;
    }

    /* JADX INFO: renamed from: j */
    public static final VpnService.Builder m21779j(VpnService.Builder builder) {
        Intrinsics.m19859f(builder, "<this>");
        VpnService.Builder underlyingNetworks = builder.setUnderlyingNetworks(null);
        Intrinsics.m19858e(underlyingNetworks, "setUnderlyingNetworks(...)");
        return underlyingNetworks;
    }

    /* JADX INFO: renamed from: k */
    public static final VpnService.Builder m21780k(VpnService.Builder builder) {
        Intrinsics.m19859f(builder, "<this>");
        if (!AndroidVersion.f18740a.m21832e()) {
            return builder;
        }
        VpnService.Builder metered = builder.setMetered(false);
        Intrinsics.m19856c(metered);
        return metered;
    }

    /* JADX INFO: renamed from: l */
    public static final List<CidrRange> m21781l(List<String> list) {
        CidrRange cidrRangeM5383c;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                cidrRangeM5383c = CidrRange.INSTANCE.m5383c(str);
            } catch (IllegalArgumentException e9) {
                f18686a.warn("Cannot convert line to CidrRange: " + str, e9);
                cidrRangeM5383c = null;
            }
            if (cidrRangeM5383c != null) {
                arrayList.add(cidrRangeM5383c);
            }
        }
        return arrayList;
    }
}
