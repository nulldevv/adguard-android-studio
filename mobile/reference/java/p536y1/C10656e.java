package p536y1;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p066G5.C0661e;
import p134N3.CidrRange;
import p194T3.ExcludedApps;
import p243Y2.AndroidWorkaroundUtils;
import p334f7.Collections4;
import p334f7._Collections;
import p385k3.AndroidVersion;
import p528x3.PendingIntentExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y1.e */
/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0002\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u0001H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0004\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a#\u0010\u0007\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\r\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u000f\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0015\u001a\u00020\u0014*\u00060\u0000R\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\tH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001c\u001a\u00060\u0000R\u00020\u0001*\u00060\u0000R\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a)\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120$*\b\u0012\u0004\u0012\u00020#0\u0011H\u0002¢\u0006\u0004\b%\u0010&\"\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010(¨\u0006*"}, m34209d2 = {"Landroid/net/VpnService$Builder;", "Landroid/net/VpnService;", "j", "(Landroid/net/VpnService$Builder;)Landroid/net/VpnService$Builder;", "k", "", "dnsModuleEnabled", "b", "(Landroid/net/VpnService$Builder;Z)Landroid/net/VpnService$Builder;", "Landroid/content/Context;", "applicationContext", "Ly1/g;", "configuration", "c", "(Landroid/net/VpnService$Builder;Landroid/content/Context;Ly1/g;)Landroid/net/VpnService$Builder;", DateTokenConverter.CONVERTER_KEY, "(Landroid/net/VpnService$Builder;Ly1/g;)Landroid/net/VpnService$Builder;", "", "LN3/b;", "routes", "Le7/E;", "e", "(Landroid/net/VpnService$Builder;Ljava/util/List;)V", "Landroid/app/PendingIntent;", "f", "(Landroid/content/Context;)Landroid/app/PendingIntent;", "LT3/a;", "excludedApps", "a", "(Landroid/net/VpnService$Builder;LT3/a;)Landroid/net/VpnService$Builder;", "gatewayAddress", "g", "(Ly1/g;LN3/b;)Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "(Ly1/g;)Ljava/util/List;", "", "", "l", "(Ljava/util/List;)Ljava/util/List;", "LC3/n;", "LC3/n;", "LOG", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C10656e {

    /* JADX INFO: renamed from: a */
    public static final Logger2 f41974a = LoggerFactory.f756a.m1214a("VpnBuilder");

    /* JADX INFO: renamed from: a */
    public static final VpnService.Builder m40285a(VpnService.Builder builder, ExcludedApps excludedApps) {
        Intrinsics3.m34267g(builder, "<this>");
        Intrinsics3.m34267g(excludedApps, "excludedApps");
        for (Map.Entry<String, Integer> entry : excludedApps.m11477a().entrySet()) {
            String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            try {
                f41974a.info("Excluding app from VPN: name=" + key + " uid=" + iIntValue);
                builder.addDisallowedApplication(key);
            } catch (PackageManager.NameNotFoundException e10) {
                f41974a.warn("Cannot exclude app with name=" + key + " uid=" + iIntValue + " due to error", e10);
            }
        }
        return builder;
    }

    /* JADX INFO: renamed from: b */
    public static final VpnService.Builder m40286b(VpnService.Builder builder, boolean z9) {
        Intrinsics3.m34267g(builder, "<this>");
        if (!z9) {
            return builder;
        }
        builder.addDnsServer(DnsConstants.FAKE_DNS_SERVER);
        VpnService.Builder builderAddRoute = builder.addRoute(DnsConstants.FAKE_DNS_SERVER, 32);
        Intrinsics3.m34264d(builderAddRoute);
        return builderAddRoute;
    }

    @SuppressLint({"WifiManagerPotentialLeak"})
    /* JADX INFO: renamed from: c */
    public static final VpnService.Builder m40287c(VpnService.Builder builder, Context applicationContext, SupportClasses3 configuration) {
        String strM3789a;
        DhcpInfo dhcpInfo;
        Intrinsics3.m34267g(builder, "<this>");
        Intrinsics3.m34267g(applicationContext, "applicationContext");
        Intrinsics3.m34267g(configuration, "configuration");
        builder.addAddress(configuration.getIpv4Address(), 32);
        if (configuration.getForceIPv4DefaultRoute()) {
            f41974a.info("VPN is configured to use the default IPv4 route 0.0.0.0/0 ");
            VpnService.Builder builderAddRoute = builder.addRoute("0.0.0.0", 0);
            Intrinsics3.m34266f(builderAddRoute, "addRoute(...)");
            return builderAddRoute;
        }
        if (!configuration.getForceIPv4ComplexRoute() && AndroidWorkaroundUtils.f12365a.m13789a(applicationContext)) {
            f41974a.info("Using default IPv4 routes in the Maxima Telecom Wi-Fi network");
            VpnService.Builder builderAddRoute2 = builder.addRoute("0.0.0.0", 0);
            Intrinsics3.m34266f(builderAddRoute2, "addRoute(...)");
            return builderAddRoute2;
        }
        if (configuration.getIncludeGateway()) {
            Object systemService = applicationContext.getSystemService("wifi");
            WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
            if (wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) {
                strM3789a = null;
            } else {
                Intrinsics3.m34264d(dhcpInfo);
                strM3789a = C0661e.f2609n.m3789a(dhcpInfo.gateway);
            }
            f41974a.info("VPN is configured to use the complex IPv4 route " + strM3789a + "/32");
            m40289e(builder, m40291g(configuration, strM3789a != null ? CidrRange.INSTANCE.m8544d(strM3789a, 32) : null));
        } else {
            m40289e(builder, m40292h(configuration, null, 2, null));
        }
        f41974a.info("Network routes added successfully");
        return builder;
    }

    @SuppressLint({"WifiManagerPotentialLeak"})
    /* JADX INFO: renamed from: d */
    public static final VpnService.Builder m40288d(VpnService.Builder builder, SupportClasses3 configuration) {
        Intrinsics3.m34267g(builder, "<this>");
        Intrinsics3.m34267g(configuration, "configuration");
        if (!configuration.getIpv6FilteringEnabled()) {
            f41974a.info("IPv6 filtering is disabled by the VPN configuration");
        } else if (configuration.getActiveIPv6InterfaceExists()) {
            f41974a.info("VPN is configured to use the following IPv6 address: " + configuration.getIpv6Address() + "/64");
            builder.addAddress(configuration.getIpv6Address(), 64);
            m40289e(builder, m40293i(configuration));
        } else {
            f41974a.info("No active IPv6 interfaces, do nothing");
        }
        return builder;
    }

    /* JADX INFO: renamed from: e */
    public static final void m40289e(VpnService.Builder builder, List<CidrRange> routes) {
        Intrinsics3.m34267g(builder, "<this>");
        Intrinsics3.m34267g(routes, "routes");
        f41974a.info("Adding " + routes.size() + " routes to the VPN");
        for (CidrRange cidrRange : routes) {
            Logger2 logger2 = f41974a;
            logger2.debug("Adding route " + cidrRange);
            String strM8537f = cidrRange.m8537f();
            if (strM8537f == null) {
                logger2.warn("Routs '" + cidrRange + "' is null");
            } else {
                try {
                    builder.addRoute(strM8537f, cidrRange.getPrefixLen());
                } catch (Exception e10) {
                    f41974a.error("Cannot add route " + cidrRange, e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final PendingIntent m40290f(Context context) {
        Intrinsics3.m34267g(context, "<this>");
        PendingIntent activity = PendingIntent.getActivity(context.getApplicationContext(), 0, context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), PendingIntentExtensions.m39833a(0));
        Intrinsics3.m34266f(activity, "getActivity(...)");
        return activity;
    }

    /* JADX INFO: renamed from: g */
    public static final List<CidrRange> m40291g(SupportClasses3 supportClasses3, CidrRange cidrRange) {
        CidrRange.Companion companion = CidrRange.INSTANCE;
        CidrRange cidrRangeM8544d = companion.m8544d("0.0.0.0", 0);
        if (cidrRangeM8544d == null) {
            List<CidrRange> listM28624m = Collections4.m28624m();
            f41974a.warn("Can't create CIDR range by '0.0.0.0:0'");
            return listM28624m;
        }
        List<CidrRange> listM28198b1 = _Collections.m28198b1(companion.m8545e(cidrRangeM8544d, m40296l(supportClasses3.m40304g())));
        if (cidrRange != null) {
            Iterator<T> it = listM28198b1.iterator();
            while (it.hasNext()) {
                if (((CidrRange) it.next()).m8536e(cidrRange)) {
                    return listM28198b1;
                }
            }
            listM28198b1.add(cidrRange);
        }
        return listM28198b1;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ List m40292h(SupportClasses3 supportClasses3, CidrRange cidrRange, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cidrRange = null;
        }
        return m40291g(supportClasses3, cidrRange);
    }

    /* JADX INFO: renamed from: i */
    public static final List<CidrRange> m40293i(SupportClasses3 supportClasses3) {
        CidrRange.Companion companion = CidrRange.INSTANCE;
        CidrRange cidrRangeM8544d = companion.m8544d("::0", 0);
        if (cidrRangeM8544d == null) {
            List<CidrRange> listM28624m = Collections4.m28624m();
            f41974a.warn("Can't create CIDR range with '::0:0'");
            return listM28624m;
        }
        CidrRange cidrRangeM8544d2 = companion.m8544d("64:ff9b::", 96);
        if (cidrRangeM8544d2 != null) {
            return companion.m8546f(Collections4.m28627p(cidrRangeM8544d, cidrRangeM8544d2), m40296l(supportClasses3.m40305h()));
        }
        List<CidrRange> listM28624m2 = Collections4.m28624m();
        f41974a.warn("Can't create CIDR range with '64:ff9b:::96'");
        return listM28624m2;
    }

    /* JADX INFO: renamed from: j */
    public static final VpnService.Builder m40294j(VpnService.Builder builder) {
        Intrinsics3.m34267g(builder, "<this>");
        VpnService.Builder underlyingNetworks = builder.setUnderlyingNetworks(null);
        Intrinsics3.m34266f(underlyingNetworks, "setUnderlyingNetworks(...)");
        return underlyingNetworks;
    }

    /* JADX INFO: renamed from: k */
    public static final VpnService.Builder m40295k(VpnService.Builder builder) {
        Intrinsics3.m34267g(builder, "<this>");
        if (!AndroidVersion.f36465a.m33748e()) {
            return builder;
        }
        VpnService.Builder metered = builder.setMetered(false);
        Intrinsics3.m34264d(metered);
        return metered;
    }

    /* JADX INFO: renamed from: l */
    public static final List<CidrRange> m40296l(List<String> list) {
        CidrRange cidrRangeM8543c;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                cidrRangeM8543c = CidrRange.INSTANCE.m8543c(str);
            } catch (IllegalArgumentException e10) {
                f41974a.warn("Cannot convert line to CidrRange: " + str, e10);
                cidrRangeM8543c = null;
            }
            if (cidrRangeM8543c != null) {
                arrayList.add(cidrRangeM8543c);
            }
        }
        return arrayList;
    }
}
