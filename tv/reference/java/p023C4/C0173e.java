package p023C4;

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
import p003A2.CollectionExtensions;
import p003A2.NetworkCapabilitiesExtensions;
import p197V7.Regex4;
import p197V7.StringsJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p382n2.AndroidVersion;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Arrays;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C4.e */
/* JADX INFO: compiled from: Networker.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\u00020\u0006*\u00020\u00182\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020\u0006*\u00020#2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010(\u001a\u00020\u001d*\u00020#H\u0002¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u0006*\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u0006*\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b,\u0010+J\u0015\u0010-\u001a\u00020\u0006*\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b-\u0010+J\u0013\u0010/\u001a\u00020\u0006*\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\u00020\u0006*\u00020.H\u0002¢\u0006\u0004\b1\u00100J\u001b\u00102\u001a\u00020\u0006*\u00020\f2\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J#\u00107\u001a\u000604j\u0002`5*\u000604j\u0002`52\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b7\u00108J+\u0010;\u001a\u000604j\u0002`5*\u000604j\u0002`52\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020.H\u0002¢\u0006\u0004\b;\u0010<J+\u0010=\u001a\u000604j\u0002`5*\u000604j\u0002`52\u0006\u00109\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b=\u0010>J3\u0010A\u001a\u000604j\u0002`5*\u000604j\u0002`52\u0006\u0010?\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00112\u0006\u0010:\u001a\u00020.H\u0002¢\u0006\u0004\bA\u0010B¨\u0006C"}, m19802d2 = {"LC4/e;", "LC4/f;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "w", "(Landroid/content/Context;)Z", "", "address", "log", "Ljava/net/InetAddress;", "r", "([BZ)Ljava/net/InetAddress;", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "", "t", "(Ljava/net/InetSocketAddress;)Ljava/lang/String;", "D", "()Z", "v", "", "Ljava/net/NetworkInterface;", "u", "()Ljava/util/List;", "B", "(Ljava/net/NetworkInterface;)Z", "Lm6/E;", "F", "(Ljava/net/NetworkInterface;)V", "ipv6Only", "C", "(Ljava/net/NetworkInterface;Z)Z", "Landroid/net/ConnectivityManager;", "Landroid/net/Network;", "network", "x", "(Landroid/net/ConnectivityManager;Landroid/net/Network;)Z", "G", "(Landroid/net/ConnectivityManager;)V", "E", "(Ljava/lang/String;)Z", "I", "H", "Landroid/net/LinkProperties;", "y", "(Landroid/net/LinkProperties;)Z", "z", "A", "(Ljava/net/InetAddress;Z)Z", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "networkInterface", "p", "(Ljava/lang/StringBuilder;Ljava/net/NetworkInterface;)Ljava/lang/StringBuilder;", "prefix", "linkProperties", "o", "(Ljava/lang/StringBuilder;Ljava/lang/String;Landroid/net/LinkProperties;)Ljava/lang/StringBuilder;", "n", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/net/NetworkInterface;)Ljava/lang/StringBuilder;", "prefixForDns", "prefixForDnsActive", "q", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Landroid/net/LinkProperties;)Ljava/lang/StringBuilder;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C0173e extends NetworkerCommonPart {

    /* JADX INFO: renamed from: n */
    public static final C0173e f493n = new C0173e();

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ InetAddress m636s(C0173e c0173e, byte[] bArr, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return c0173e.m650r(bArr, z9);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m637A(InetAddress inetAddress, boolean z9) {
        return ((z9 && !(inetAddress instanceof Inet6Address)) || inetAddress.isLinkLocalAddress() || inetAddress.isSiteLocalAddress() || inetAddress.isLoopbackAddress()) ? false : true;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m638B(NetworkInterface networkInterface) {
        Logger2 logger2M662b = getLOG();
        try {
            return networkInterface.isUp();
        } catch (Throwable th) {
            logger2M662b.error("The error occurred while check is network interface is up and running", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m639C(NetworkInterface networkInterface, boolean z9) {
        if (networkInterface.isLoopback() || networkInterface.getInterfaceAddresses() == null) {
            return false;
        }
        Iterator<InterfaceAddress> it = networkInterface.getInterfaceAddresses().iterator();
        while (it.hasNext()) {
            InetAddress address = it.next().getAddress();
            if (!m645I(networkInterface.getDisplayName())) {
                Intrinsics.m19856c(address);
                if (m637A(address, z9) && m638B(networkInterface)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m640D() throws SocketException {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        Intrinsics.m19858e(networkInterfaces, "getNetworkInterfaces(...)");
        ArrayList<NetworkInterface> list = Collections.list(networkInterfaces);
        Intrinsics.m19858e(list, "list(...)");
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (NetworkInterface networkInterface : list) {
            C0173e c0173e = f493n;
            Intrinsics.m19856c(networkInterface);
            if (c0173e.m638B(networkInterface) && (c0173e.m645I(networkInterface.getDisplayName()) || c0173e.m644H(networkInterface.getDisplayName()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m641E(String str) {
        return m645I(str) || m644H(str);
    }

    /* JADX INFO: renamed from: F */
    public final void m642F(NetworkInterface networkInterface) {
        boolean zM638B = m638B(networkInterface);
        StringBuilder sb = new StringBuilder();
        sb.append(networkInterface.getDisplayName());
        sb.append(" (");
        sb.append(networkInterface.getName());
        sb.append(")");
        sb.append(" mtu=");
        Intrinsics.m19858e(sb, "append(...)");
        StringBuilder sbM648p = m648p(sb, networkInterface);
        sbM648p.append(" isUp=");
        sbM648p.append(zM638B);
        Intrinsics.m19858e(sbM648p, "append(...)");
        StringBuilder sbM646n = m646n(sbM648p, " addresses=", networkInterface);
        getLOG().info("Interface data: " + ((Object) sbM646n));
    }

    /* JADX INFO: renamed from: G */
    public final void m643G(ConnectivityManager connectivityManager) {
        try {
            Network[] allNetworks = connectivityManager.getAllNetworks();
            Intrinsics.m19856c(allNetworks);
            getLOG().info("Networks count: " + allNetworks.length);
            int length = allNetworks.length;
            for (int i9 = 0; i9 < length; i9++) {
                Network network = allNetworks[i9];
                LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                if (linkProperties == null) {
                    f493n.getLOG().info("Can't get link properties for the network: " + network);
                } else {
                    Intrinsics.m19856c(linkProperties);
                    C0173e c0173e = f493n;
                    StringBuilder sb = new StringBuilder();
                    sb.append("id=");
                    sb.append(network);
                    Intrinsics.m19858e(sb, "append(...)");
                    sb.append('\n');
                    Intrinsics.m19858e(sb, "append(...)");
                    sb.append("name=");
                    sb.append(linkProperties.getInterfaceName());
                    Intrinsics.m19858e(sb, "append(...)");
                    sb.append('\n');
                    Intrinsics.m19858e(sb, "append(...)");
                    StringBuilder sbM647o = c0173e.m647o(sb, " mtu=", linkProperties);
                    sbM647o.append('\n');
                    Intrinsics.m19858e(sbM647o, "append(...)");
                    sbM647o.append(" domains=[");
                    sbM647o.append(linkProperties.getDomains());
                    sbM647o.append("]");
                    Intrinsics.m19858e(sbM647o, "append(...)");
                    sbM647o.append('\n');
                    Intrinsics.m19858e(sbM647o, "append(...)");
                    StringBuilder sbM649q = c0173e.m649q(sbM647o, " privateDns=", " privateDnsActive=", linkProperties);
                    sbM649q.append('\n');
                    Intrinsics.m19858e(sbM649q, "append(...)");
                    sbM649q.append(" dnsServers=[");
                    List<InetAddress> dnsServers = linkProperties.getDnsServers();
                    Intrinsics.m19858e(dnsServers, "getDnsServers(...)");
                    sbM649q.append(_Arrays.m22195b0(dnsServers.toArray(new InetAddress[0]), "; ", null, null, 0, null, null, 62, null));
                    sbM649q.append("]");
                    Intrinsics.m19858e(sbM649q, "append(...)");
                    sbM649q.append('\n');
                    Intrinsics.m19858e(sbM649q, "append(...)");
                    sbM649q.append(" routes=[");
                    List<RouteInfo> routes = linkProperties.getRoutes();
                    Intrinsics.m19858e(routes, "getRoutes(...)");
                    sbM649q.append(_Arrays.m22195b0(routes.toArray(new RouteInfo[0]), "; ", null, null, 0, null, null, 62, null));
                    sbM649q.append("]");
                    Intrinsics.m19858e(sbM649q, "append(...)");
                    sbM649q.append('\n');
                    Intrinsics.m19858e(sbM649q, "append(...)");
                    sbM649q.append(" httpProxy=");
                    sbM649q.append(linkProperties.getHttpProxy());
                    Intrinsics.m19858e(sbM649q, "append(...)");
                    sbM649q.append('\n');
                    Intrinsics.m19858e(sbM649q, "append(...)");
                    sbM649q.append(" addresses=[");
                    List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
                    Intrinsics.m19858e(linkAddresses, "getLinkAddresses(...)");
                    sbM649q.append(_Arrays.m22195b0(linkAddresses.toArray(new LinkAddress[0]), "; ", null, null, 0, null, null, 62, null));
                    sbM649q.append("]");
                    Intrinsics.m19858e(sbM649q, "append(...)");
                    sbM649q.append('\n');
                    Intrinsics.m19858e(sbM649q, "append(...)");
                    c0173e.getLOG().info("Network: " + ((Object) sbM649q));
                }
            }
        } catch (Throwable unused) {
            getLOG().warn("No networks from Connectivity Manager, nothing to log");
        }
    }

    /* JADX INFO: renamed from: H */
    public final boolean m644H(String str) {
        if (str != null) {
            return StringsJVM.m7132I(str, "ppp", true);
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m645I(String str) {
        if (str != null) {
            return StringsJVM.m7132I(str, "tun", true);
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final StringBuilder m646n(StringBuilder sb, String str, NetworkInterface networkInterface) {
        List<InterfaceAddress> interfaceAddresses = networkInterface.getInterfaceAddresses();
        if (interfaceAddresses != null && !interfaceAddresses.isEmpty()) {
            sb.append(str);
            List<InterfaceAddress> interfaceAddresses2 = networkInterface.getInterfaceAddresses();
            Intrinsics.m19858e(interfaceAddresses2, "getInterfaceAddresses(...)");
            sb.append(_Arrays.m22195b0(interfaceAddresses2.toArray(new InterfaceAddress[0]), "; ", null, null, 0, null, null, 62, null));
        }
        return sb;
    }

    /* JADX INFO: renamed from: o */
    public final StringBuilder m647o(StringBuilder sb, String str, LinkProperties linkProperties) {
        if (AndroidVersion.f18740a.m21832e()) {
            sb.append(str);
            sb.append(linkProperties.getMtu());
        }
        return sb;
    }

    /* JADX INFO: renamed from: p */
    public final StringBuilder m648p(StringBuilder sb, NetworkInterface networkInterface) {
        try {
            sb.append(networkInterface.getMTU());
            Intrinsics.m19856c(sb);
        } catch (SocketException unused) {
        }
        return sb;
    }

    /* JADX INFO: renamed from: q */
    public final StringBuilder m649q(StringBuilder sb, String str, String str2, LinkProperties linkProperties) {
        sb.append(str);
        sb.append(linkProperties.getPrivateDnsServerName());
        sb.append(str2);
        sb.append(linkProperties.isPrivateDnsActive());
        return sb;
    }

    /* JADX INFO: renamed from: r */
    public final InetAddress m650r(byte[] address, boolean log) {
        Intrinsics.m19859f(address, "address");
        try {
            return InetAddress.getByAddress(address);
        } catch (Exception unused) {
            if (log) {
                Logger2 logger2M662b = getLOG();
                String string = Arrays.toString(address);
                Intrinsics.m19858e(string, "toString(...)");
                logger2M662b.error("Can't create InetAddress for " + string);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final String m651t(InetSocketAddress inetSocketAddress) {
        Intrinsics.m19859f(inetSocketAddress, "inetSocketAddress");
        String hostAddress = inetSocketAddress.getAddress().getHostAddress();
        int port = inetSocketAddress.getPort();
        if (inetSocketAddress.getAddress() instanceof Inet6Address) {
            Intrinsics.m19856c(hostAddress);
            hostAddress = "[" + new Regex4("((?::0\\b){2,}):?(?!\\S*\\b\\1:0\\b)(\\S*)").m7022f(hostAddress, "::$2") + "]";
        }
        return hostAddress + ":" + port;
    }

    /* JADX INFO: renamed from: u */
    public final List<NetworkInterface> m652u() throws SocketException {
        getLOG().info("Request 'log network interfaces' received");
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        if (networkInterfaces != null) {
            ArrayList<NetworkInterface> list = Collections.list(networkInterfaces);
            Intrinsics.m19858e(list, "list(...)");
            if (list != null) {
                for (NetworkInterface networkInterface : list) {
                    C0173e c0173e = f493n;
                    Intrinsics.m19856c(networkInterface);
                    c0173e.m642F(networkInterface);
                }
                return list;
            }
        }
        List<NetworkInterface> listM22325m = Collections5.m22325m();
        f493n.getLOG().warn("There are no network interfaces");
        return listM22325m;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m653v() {
        getLOG().debug("Active IPv6 network interface is searching by network interfaces");
        List<NetworkInterface> list = (List) CollectionExtensions.m86b(m652u());
        if (list == null) {
            f493n.getLOG().debug("No network interfaces available");
            return false;
        }
        for (NetworkInterface networkInterface : list) {
            C0173e c0173e = f493n;
            if (c0173e.m639C(networkInterface, true)) {
                c0173e.getLOG().debug("Valid IPv6 network interface has been found: " + networkInterface);
                return true;
            }
        }
        f493n.getLOG().debug("No valid IPv6 network interfaces available");
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m654w(Context context) {
        Intrinsics.m19859f(context, "context");
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, ConnectivityManager.class);
        if (connectivityManager == null) {
            getLOG().debug("Failed to get ConnectivityManager to check if there are any active IPv6 network interfaces");
            return m653v();
        }
        Network[] allNetworks = connectivityManager.getAllNetworks();
        Intrinsics.m19858e(allNetworks, "getAllNetworks(...)");
        Network network = null;
        if (allNetworks.length == 0) {
            return m655x(connectivityManager, null);
        }
        for (Network network2 : allNetworks) {
            if (f493n.m655x(connectivityManager, network2)) {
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
    /* JADX INFO: renamed from: x */
    public final boolean m655x(ConnectivityManager connectivityManager, Network network) {
        boolean z9;
        String str;
        getLOG().debug("Active IPv6 network interface is searching by ConnectivityManager");
        if (getLOG().mo1492d()) {
            m643G(connectivityManager);
        }
        Network activeNetwork = network == null ? connectivityManager.getActiveNetwork() : network;
        Tuples tuplesM21624a = Tuples3.m21624a(connectivityManager.getNetworkCapabilities(activeNetwork), connectivityManager.getLinkProperties(activeNetwork));
        NetworkCapabilities networkCapabilities = (NetworkCapabilities) tuplesM21624a.m21608a();
        LinkProperties linkProperties = (LinkProperties) tuplesM21624a.m21609b();
        if (linkProperties == null) {
            f493n.getLOG().debug("Failed to get link properties for active network");
        } else if (networkCapabilities == null) {
            f493n.getLOG().debug("Failed to get network capabilities for active network");
        } else {
            if (NetworkCapabilitiesExtensions.m99a(networkCapabilities)) {
                C0173e c0173e = f493n;
                if (c0173e.m641E(linkProperties.getInterfaceName())) {
                    c0173e.getLOG().debug("Ignore result for VPN interface " + linkProperties.getInterfaceName());
                }
                z9 = false;
                if (linkProperties != null) {
                    C0173e c0173e2 = f493n;
                    z9 = !c0173e2.m656y(linkProperties) || c0173e2.m657z(linkProperties);
                    Logger2 logger2M662b = c0173e2.getLOG();
                    if (z9) {
                        str = "has";
                    } else {
                        str = "does not have";
                    }
                    logger2M662b.debug("The network " + network + " " + str + " an IPv6 interface");
                }
                return z9;
            }
            f493n.getLOG().debug("Active network is not connected to the internet");
        }
        linkProperties = null;
        z9 = false;
        if (linkProperties != null) {
            C0173e c0173e3 = f493n;
            if (c0173e3.m656y(linkProperties)) {
            }
            Logger2 logger2M662b2 = c0173e3.getLOG();
            if (z9) {
                str = "has";
            } else {
                str = "does not have";
            }
            logger2M662b2.debug("The network " + network + " " + str + " an IPv6 interface");
        }
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    public final boolean m656y(LinkProperties linkProperties) {
        List<InetAddress> dnsServers = linkProperties.getDnsServers();
        Intrinsics.m19858e(dnsServers, "getDnsServers(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dnsServers.iterator();
        while (it.hasNext()) {
            String hostAddress = ((InetAddress) it.next()).getHostAddress();
            if (hostAddress != null) {
                arrayList.add(hostAddress);
            }
        }
        for (Object obj : arrayList) {
            if (f493n.m666h((String) obj, true)) {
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
    /* JADX INFO: renamed from: z */
    public final boolean m657z(LinkProperties linkProperties) {
        List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
        Intrinsics.m19858e(linkAddresses, "getLinkAddresses(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(linkAddresses, 10));
        Iterator<T> it = linkAddresses.iterator();
        while (it.hasNext()) {
            arrayList.add(((LinkAddress) it.next()).getAddress());
        }
        for (Object obj : arrayList) {
            InetAddress inetAddress = (InetAddress) obj;
            C0173e c0173e = f493n;
            Intrinsics.m19856c(inetAddress);
            if (c0173e.m637A(inetAddress, true)) {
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
}
