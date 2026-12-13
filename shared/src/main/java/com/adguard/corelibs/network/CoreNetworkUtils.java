package com.adguard.corelibs.network;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.adguard.corelibs.logger.NativeLogger;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class CoreNetworkUtils {
    private static final NativeLogger.Facade LOG = NativeLogger.getFacade(CoreNetworkUtils.class);

    public static NetworkInfo getCurrentConnection(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    @TargetApi(23)
    private static List<String> getDnsServersFromNetworkInfo(Context context, boolean z) {
        LinkProperties linkProperties;
        final ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Network[] allNetworks = connectivityManager.getAllNetworks();
        Arrays.sort(allNetworks, new Comparator<Network>() {
            private boolean isConnectedAndValidated(Network network) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                return networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(13);
            }

            public int getNetworkType(Network network) {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                if (networkInfo != null) {
                    return networkInfo.getType();
                }
                return -1;
            }

            @Override
            public int compare(Network network, Network network2) {
                boolean zIsConnectedAndValidated = isConnectedAndValidated(network);
                boolean zIsConnectedAndValidated2 = isConnectedAndValidated(network2);
                if (zIsConnectedAndValidated == zIsConnectedAndValidated2) {
                    return getNetworkType(network2) - getNetworkType(network);
                }
                return zIsConnectedAndValidated2 ? 1 : -1;
            }
        });
        for (Network network : allNetworks) {
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
            if (networkInfo != null && networkInfo.isConnectedOrConnecting() && ((!z || networkInfo.getType() != 17) && (linkProperties = connectivityManager.getLinkProperties(network)) != null && (!z || linkProperties.getInterfaceName() == null || !linkProperties.getInterfaceName().startsWith("tun")))) {
                Iterator<InetAddress> it = linkProperties.getDnsServers().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (arrayList.isEmpty()) {
                            break;
                        }
                        return arrayList;
                    }
                    InetAddress next = it.next();
                    String hostAddress = next.getHostAddress();
                    if ("198.18.53.53".equals(hostAddress)) {
                        break;
                    }
                    if (!next.isLoopbackAddress() && !next.isLinkLocalAddress()) {
                        arrayList.add(hostAddress);
                    }
                }
            }
        }
        return null;
    }

    private static List<String> getDnsServersFromSystemProperties() {
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            ArrayList arrayList = new ArrayList();
            String[] strArr = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};
            for (int i = 0; i < 4; i++) {
                String str = (String) method.invoke(null, strArr[i]);
                if (str != null && !"".equals(str) && !arrayList.contains(str) && !"198.18.53.53".equals(str)) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            LOG.warn("getDnsServersFromSystemProperties(): ", th);
            return null;
        }
    }

    public static List<String> getSystemDnsServers(Context context, boolean z, boolean z2) {
        List<String> arrayList;
        LOG.debug("getSystemDnsServers(): skipVpn: {}, useFallback: {}", Boolean.valueOf(z), Boolean.valueOf(z2));
        try {
            arrayList = isMarshmallowOrNewer() ? getDnsServersFromNetworkInfo(context, z) : getDnsServersFromSystemProperties();
        } catch (Throwable th) {
            LOG.warn("getSystemDnsServers(): ", th);
            arrayList = null;
        }
        if (z2 && (arrayList == null || arrayList.isEmpty())) {
            arrayList = new ArrayList<>(DnsConstants.FALLBACK_DNS);
        }
        LOG.debug("getSystemDnsServers() result: {}", arrayList);
        return arrayList;
    }

    private static boolean isMarshmallowOrNewer() {
        return true;
    }
}
