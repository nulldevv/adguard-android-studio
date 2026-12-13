package p066G5;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.RouteInfo;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import p139N8.Regex4;
import p139N8.StringsJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Arrays;
import p385k3.AndroidVersion;
import p528x3.CollectionExtensions;
import p528x3.NetworkCapabilitiesExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G5.e */
/* JADX INFO: compiled from: Networker.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\u00020\u0006*\u00020\u00182\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020\u0006*\u00020#2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010(\u001a\u00020\u001d*\u00020#H\u0002¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u0006*\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u0006*\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b,\u0010+J\u0015\u0010-\u001a\u00020\u0006*\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b-\u0010+J\u0013\u0010/\u001a\u00020\u0006*\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\u00020\u0006*\u00020.H\u0002¢\u0006\u0004\b1\u00100J\u001b\u00102\u001a\u00020\u0006*\u00020\f2\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J#\u00107\u001a\u000604j\u0002`5*\u000604j\u0002`52\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b7\u00108J+\u0010;\u001a\u000604j\u0002`5*\u000604j\u0002`52\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020.H\u0002¢\u0006\u0004\b;\u0010<J+\u0010=\u001a\u000604j\u0002`5*\u000604j\u0002`52\u0006\u00109\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b=\u0010>J3\u0010A\u001a\u000604j\u0002`5*\u000604j\u0002`52\u0006\u0010?\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00112\u0006\u0010:\u001a\u00020.H\u0002¢\u0006\u0004\bA\u0010B¨\u0006C"}, m34209d2 = {"LG5/e;", "LG5/f;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "C", "(Landroid/content/Context;)Z", "", "address", "log", "Ljava/net/InetAddress;", "x", "([BZ)Ljava/net/InetAddress;", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "", "z", "(Ljava/net/InetSocketAddress;)Ljava/lang/String;", "J", "()Z", "B", "", "Ljava/net/NetworkInterface;", "A", "()Ljava/util/List;", "H", "(Ljava/net/NetworkInterface;)Z", "Le7/E;", "L", "(Ljava/net/NetworkInterface;)V", "ipv6Only", "I", "(Ljava/net/NetworkInterface;Z)Z", "Landroid/net/ConnectivityManager;", "Landroid/net/Network;", "network", "D", "(Landroid/net/ConnectivityManager;Landroid/net/Network;)Z", "M", "(Landroid/net/ConnectivityManager;)V", "K", "(Ljava/lang/String;)Z", "O", "N", "Landroid/net/LinkProperties;", "E", "(Landroid/net/LinkProperties;)Z", "F", "G", "(Ljava/net/InetAddress;Z)Z", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "networkInterface", "v", "(Ljava/lang/StringBuilder;Ljava/net/NetworkInterface;)Ljava/lang/StringBuilder;", "prefix", "linkProperties", "u", "(Ljava/lang/StringBuilder;Ljava/lang/String;Landroid/net/LinkProperties;)Ljava/lang/StringBuilder;", "t", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/net/NetworkInterface;)Ljava/lang/StringBuilder;", "prefixForDns", "prefixForDnsActive", "w", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Landroid/net/LinkProperties;)Ljava/lang/StringBuilder;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0661e extends NetworkerCommonPart {

    /* JADX INFO: renamed from: n */
    public static final C0661e f2609n = new C0661e();

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ InetAddress m3762y(C0661e c0661e, byte[] bArr, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return c0661e.m3782x(bArr, z9);
    }

    /* JADX INFO: renamed from: A */
    public final List<NetworkInterface> m3763A() throws SocketException {
        getLOG().info("Request 'log network interfaces' received");
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        if (networkInterfaces != null) {
            ArrayList<NetworkInterface> list = Collections.list(networkInterfaces);
            Intrinsics3.m34266f(list, "list(...)");
            if (list != null) {
                for (NetworkInterface networkInterface : list) {
                    C0661e c0661e = f2609n;
                    Intrinsics3.m34264d(networkInterface);
                    c0661e.m3774L(networkInterface);
                }
                return list;
            }
        }
        List<NetworkInterface> listM28624m = Collections4.m28624m();
        f2609n.getLOG().warn("There are no network interfaces");
        return listM28624m;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m3764B() {
        getLOG().debug("Active IPv6 network interface is searching by network interfaces");
        List<NetworkInterface> list = (List) CollectionExtensions.m39815b(m3763A());
        if (list == null) {
            f2609n.getLOG().debug("No network interfaces available");
            return false;
        }
        for (NetworkInterface networkInterface : list) {
            C0661e c0661e = f2609n;
            if (c0661e.m3771I(networkInterface, true)) {
                c0661e.getLOG().debug("Valid IPv6 network interface has been found: " + networkInterface);
                return true;
            }
        }
        f2609n.getLOG().debug("No valid IPv6 network interfaces available");
        return false;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m3765C(Context context) {
        Intrinsics3.m34267g(context, "context");
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, ConnectivityManager.class);
        if (connectivityManager == null) {
            getLOG().debug("Failed to get ConnectivityManager to check if there are any active IPv6 network interfaces");
            return m3764B();
        }
        Network[] allNetworks = connectivityManager.getAllNetworks();
        Intrinsics3.m34266f(allNetworks, "getAllNetworks(...)");
        Network network = null;
        if (allNetworks.length == 0) {
            return m3766D(connectivityManager, null);
        }
        for (Network network2 : allNetworks) {
            if (f2609n.m3766D(connectivityManager, network2)) {
                network = network2;
                break;
            }
        }
        return network != null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX INFO: renamed from: D */
    public final boolean m3766D(ConnectivityManager connectivityManager, Network network) {
        boolean z9;
        String str;
        getLOG().debug("Active IPv6 network interface is searching by ConnectivityManager");
        if (getLOG().mo1122c()) {
            m3775M(connectivityManager);
        }
        Network activeNetwork = network == null ? connectivityManager.getActiveNetwork() : network;
        Tuples tuplesM27680a = Tuples3.m27680a(connectivityManager.getNetworkCapabilities(activeNetwork), connectivityManager.getLinkProperties(activeNetwork));
        NetworkCapabilities networkCapabilities = (NetworkCapabilities) tuplesM27680a.m27664a();
        LinkProperties linkProperties = (LinkProperties) tuplesM27680a.m27665b();
        if (linkProperties == null) {
            f2609n.getLOG().debug("Failed to get link properties for active network");
        } else if (networkCapabilities == null) {
            f2609n.getLOG().debug("Failed to get network capabilities for active network");
        } else {
            if (NetworkCapabilitiesExtensions.m39830a(networkCapabilities)) {
                C0661e c0661e = f2609n;
                if (c0661e.m3773K(linkProperties.getInterfaceName())) {
                    c0661e.getLOG().debug("Ignore result for VPN interface " + linkProperties.getInterfaceName());
                }
                z9 = false;
                if (linkProperties != null) {
                    C0661e c0661e2 = f2609n;
                    z9 = !c0661e2.m3767E(linkProperties) || c0661e2.m3768F(linkProperties);
                    Logger2 logger2M3790b = c0661e2.getLOG();
                    if (z9) {
                        str = "has";
                    } else {
                        str = "does not have";
                    }
                    logger2M3790b.debug("The network " + network + " " + str + " an IPv6 interface");
                }
                return z9;
            }
            f2609n.getLOG().debug("Active network is not connected to the internet");
        }
        linkProperties = null;
        z9 = false;
        if (linkProperties != null) {
            C0661e c0661e3 = f2609n;
            if (c0661e3.m3767E(linkProperties)) {
            }
            Logger2 logger2M3790b2 = c0661e3.getLOG();
            if (z9) {
                str = "has";
            } else {
                str = "does not have";
            }
            logger2M3790b2.debug("The network " + network + " " + str + " an IPv6 interface");
        }
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: E */
    public final boolean m3767E(LinkProperties linkProperties) {
        List<InetAddress> dnsServers = linkProperties.getDnsServers();
        Intrinsics3.m34266f(dnsServers, "getDnsServers(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dnsServers.iterator();
        while (it.hasNext()) {
            String hostAddress = ((InetAddress) it.next()).getHostAddress();
            if (hostAddress != null) {
                arrayList.add(hostAddress);
            }
        }
        for (Object obj : arrayList) {
            if (f2609n.m3796k((String) obj, true)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: F */
    public final boolean m3768F(LinkProperties linkProperties) {
        List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
        Intrinsics3.m34266f(linkAddresses, "getLinkAddresses(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(linkAddresses, 10));
        Iterator<T> it = linkAddresses.iterator();
        while (it.hasNext()) {
            arrayList.add(((LinkAddress) it.next()).getAddress());
        }
        for (Object obj : arrayList) {
            InetAddress inetAddress = (InetAddress) obj;
            C0661e c0661e = f2609n;
            Intrinsics3.m34264d(inetAddress);
            if (c0661e.m3769G(inetAddress, true)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m3769G(InetAddress inetAddress, boolean z9) {
        return ((z9 && !(inetAddress instanceof Inet6Address)) || inetAddress.isLinkLocalAddress() || inetAddress.isSiteLocalAddress() || inetAddress.isLoopbackAddress()) ? false : true;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m3770H(NetworkInterface networkInterface) {
        Logger2 logger2M3790b = getLOG();
        try {
            return networkInterface.isUp();
        } catch (Throwable th) {
            logger2M3790b.error("The error occurred while check is network interface is up and running", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: I */
    public final boolean m3771I(NetworkInterface networkInterface, boolean z9) {
        if (networkInterface.isLoopback() || networkInterface.getInterfaceAddresses() == null) {
            return false;
        }
        Iterator<InterfaceAddress> it = networkInterface.getInterfaceAddresses().iterator();
        while (it.hasNext()) {
            InetAddress address = it.next().getAddress();
            if (!m3777O(networkInterface.getDisplayName())) {
                Intrinsics3.m34264d(address);
                if (m3769G(address, z9) && m3770H(networkInterface)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m3772J() throws SocketException {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        Intrinsics3.m34266f(networkInterfaces, "getNetworkInterfaces(...)");
        ArrayList<NetworkInterface> list = Collections.list(networkInterfaces);
        Intrinsics3.m34266f(list, "list(...)");
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (NetworkInterface networkInterface : list) {
            C0661e c0661e = f2609n;
            Intrinsics3.m34264d(networkInterface);
            if (c0661e.m3770H(networkInterface) && (c0661e.m3777O(networkInterface.getDisplayName()) || c0661e.m3776N(networkInterface.getDisplayName()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m3773K(String str) {
        return m3777O(str) || m3776N(str);
    }

    /* JADX INFO: renamed from: L */
    public final void m3774L(NetworkInterface networkInterface) {
        boolean zM3770H = m3770H(networkInterface);
        StringBuilder sb = new StringBuilder();
        sb.append(networkInterface.getDisplayName());
        sb.append(" (");
        sb.append(networkInterface.getName());
        sb.append(")");
        sb.append(" mtu=");
        Intrinsics3.m34266f(sb, "append(...)");
        StringBuilder sbM3780v = m3780v(sb, networkInterface);
        sbM3780v.append(" isUp=");
        sbM3780v.append(zM3770H);
        Intrinsics3.m34266f(sbM3780v, "append(...)");
        StringBuilder sbM3778t = m3778t(sbM3780v, " addresses=", networkInterface);
        getLOG().info("Interface data: " + ((Object) sbM3778t));
    }

    /* JADX INFO: renamed from: M */
    public final void m3775M(ConnectivityManager connectivityManager) {
        try {
            Network[] allNetworks = connectivityManager.getAllNetworks();
            Intrinsics3.m34264d(allNetworks);
            getLOG().info("Networks count: " + allNetworks.length);
            int length = allNetworks.length;
            for (int i10 = 0; i10 < length; i10++) {
                Network network = allNetworks[i10];
                LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                if (linkProperties == null) {
                    f2609n.getLOG().info("Can't get link properties for the network: " + network);
                } else {
                    Intrinsics3.m34264d(linkProperties);
                    C0661e c0661e = f2609n;
                    StringBuilder sb = new StringBuilder();
                    sb.append("id=");
                    sb.append(network);
                    Intrinsics3.m34266f(sb, "append(...)");
                    sb.append('\n');
                    Intrinsics3.m34266f(sb, "append(...)");
                    sb.append("name=");
                    sb.append(linkProperties.getInterfaceName());
                    Intrinsics3.m34266f(sb, "append(...)");
                    sb.append('\n');
                    Intrinsics3.m34266f(sb, "append(...)");
                    StringBuilder sbM3779u = c0661e.m3779u(sb, " mtu=", linkProperties);
                    sbM3779u.append('\n');
                    Intrinsics3.m34266f(sbM3779u, "append(...)");
                    sbM3779u.append(" domains=[");
                    sbM3779u.append(linkProperties.getDomains());
                    sbM3779u.append("]");
                    Intrinsics3.m34266f(sbM3779u, "append(...)");
                    sbM3779u.append('\n');
                    Intrinsics3.m34266f(sbM3779u, "append(...)");
                    StringBuilder sbM3781w = c0661e.m3781w(sbM3779u, " privateDns=", " privateDnsActive=", linkProperties);
                    sbM3781w.append('\n');
                    Intrinsics3.m34266f(sbM3781w, "append(...)");
                    sbM3781w.append(" dnsServers=[");
                    List<InetAddress> dnsServers = linkProperties.getDnsServers();
                    Intrinsics3.m34266f(dnsServers, "getDnsServers(...)");
                    sbM3781w.append(_Arrays.m28497e0(dnsServers.toArray(new InetAddress[0]), "; ", null, null, 0, null, null, 62, null));
                    sbM3781w.append("]");
                    Intrinsics3.m34266f(sbM3781w, "append(...)");
                    sbM3781w.append('\n');
                    Intrinsics3.m34266f(sbM3781w, "append(...)");
                    sbM3781w.append(" routes=[");
                    List<RouteInfo> routes = linkProperties.getRoutes();
                    Intrinsics3.m34266f(routes, "getRoutes(...)");
                    sbM3781w.append(_Arrays.m28497e0(routes.toArray(new RouteInfo[0]), "; ", null, null, 0, null, null, 62, null));
                    sbM3781w.append("]");
                    Intrinsics3.m34266f(sbM3781w, "append(...)");
                    sbM3781w.append('\n');
                    Intrinsics3.m34266f(sbM3781w, "append(...)");
                    sbM3781w.append(" httpProxy=");
                    sbM3781w.append(linkProperties.getHttpProxy());
                    Intrinsics3.m34266f(sbM3781w, "append(...)");
                    sbM3781w.append('\n');
                    Intrinsics3.m34266f(sbM3781w, "append(...)");
                    sbM3781w.append(" addresses=[");
                    List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
                    Intrinsics3.m34266f(linkAddresses, "getLinkAddresses(...)");
                    sbM3781w.append(_Arrays.m28497e0(linkAddresses.toArray(new LinkAddress[0]), "; ", null, null, 0, null, null, 62, null));
                    sbM3781w.append("]");
                    Intrinsics3.m34266f(sbM3781w, "append(...)");
                    sbM3781w.append('\n');
                    Intrinsics3.m34266f(sbM3781w, "append(...)");
                    c0661e.getLOG().info("Network: " + ((Object) sbM3781w));
                }
            }
        } catch (Throwable unused) {
            getLOG().warn("No networks from Connectivity Manager, nothing to log");
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m3776N(String str) {
        if (str != null) {
            return StringsJVM.m8986I(str, "ppp", true);
        }
        return false;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m3777O(String str) {
        if (str != null) {
            return StringsJVM.m8986I(str, "tun", true);
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final StringBuilder m3778t(StringBuilder sb, String str, NetworkInterface networkInterface) {
        List<InterfaceAddress> interfaceAddresses = networkInterface.getInterfaceAddresses();
        if (interfaceAddresses != null && !interfaceAddresses.isEmpty()) {
            sb.append(str);
            List<InterfaceAddress> interfaceAddresses2 = networkInterface.getInterfaceAddresses();
            Intrinsics3.m34266f(interfaceAddresses2, "getInterfaceAddresses(...)");
            sb.append(_Arrays.m28497e0(interfaceAddresses2.toArray(new InterfaceAddress[0]), "; ", null, null, 0, null, null, 62, null));
        }
        return sb;
    }

    /* JADX INFO: renamed from: u */
    public final StringBuilder m3779u(StringBuilder sb, String str, LinkProperties linkProperties) {
        if (AndroidVersion.f36465a.m33748e()) {
            sb.append(str);
            sb.append(linkProperties.getMtu());
        }
        return sb;
    }

    /* JADX INFO: renamed from: v */
    public final StringBuilder m3780v(StringBuilder sb, NetworkInterface networkInterface) {
        try {
            sb.append(networkInterface.getMTU());
            Intrinsics3.m34264d(sb);
        } catch (SocketException unused) {
        }
        return sb;
    }

    /* JADX INFO: renamed from: w */
    public final StringBuilder m3781w(StringBuilder sb, String str, String str2, LinkProperties linkProperties) {
        sb.append(str);
        sb.append(linkProperties.getPrivateDnsServerName());
        sb.append(str2);
        sb.append(linkProperties.isPrivateDnsActive());
        return sb;
    }

    /* JADX INFO: renamed from: x */
    public final InetAddress m3782x(byte[] address, boolean log) {
        Intrinsics3.m34267g(address, "address");
        try {
            return InetAddress.getByAddress(address);
        } catch (Exception unused) {
            if (log) {
                Logger2 logger2M3790b = getLOG();
                String string = Arrays.toString(address);
                Intrinsics3.m34266f(string, "toString(...)");
                logger2M3790b.error("Can't create InetAddress for " + string);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final String m3783z(InetSocketAddress inetSocketAddress) {
        Intrinsics3.m34267g(inetSocketAddress, "inetSocketAddress");
        String hostAddress = inetSocketAddress.getAddress().getHostAddress();
        int port = inetSocketAddress.getPort();
        if (inetSocketAddress.getAddress() instanceof Inet6Address) {
            Intrinsics3.m34264d(hostAddress);
            hostAddress = "[" + new Regex4("((?::0\\b){2,}):?(?!\\S*\\b\\1:0\\b)(\\S*)").m8872f(hostAddress, "::$2") + "]";
        }
        return hostAddress + ":" + port;
    }
}
