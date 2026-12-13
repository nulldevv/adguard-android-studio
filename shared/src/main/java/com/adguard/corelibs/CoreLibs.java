package com.adguard.corelibs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.network.CoreNetworkUtils;
import com.adguard.corelibs.proxy.ProxyUtils;
import com.adguard.corelibs.utils.IOUtils;
import java.io.Closeable;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CoreLibs {
    public static final String LIBNAME = "adguard-core";
    private static final NativeLogger.Facade LOG = NativeLogger.getFacade(CoreLibs.class);
    private static NetworkReceiver networkReceiver;

    public enum DeveloperModeFlag {
        PAGE_DEBUG_COMMENTS(1),
        SCRIPTLETS_DEBUG(2),
        HTML_ELEMENT_IN_REMOVED_EVENT(4),
        CONTENTSCRIPT_DEBUG(8),
        CALLBACKS_PROFILING(16);

        final int value;

        DeveloperModeFlag(int i) {
            this.value = i;
        }
    }

    public static class NetworkReceiver extends BroadcastReceiver implements Closeable {
        private final ExecutorService service = Executors.newSingleThreadExecutor();

        @Override
        public void close() {
            this.service.shutdown();
        }

        @Override
        public void onReceive(final Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                this.service.execute(new Runnable() {
                    @Override
                    public void run() {
                        CoreLibs.LOG.debug("Handling connectivity change event", new Object[0]);
                        NetworkInfo currentConnection = CoreNetworkUtils.getCurrentConnection(context);
                        if (currentConnection == null || !currentConnection.isConnected()) {
                            return;
                        }
                        CoreLibs.refreshNetworkParams(context);
                    }
                });
            } else {
                CoreLibs.LOG.warn("Invalid action received {}", action);
            }
        }
    }

    public static class UpdateResult {
        public long timeToNextUpdateSeconds;
        public boolean updated;

        public UpdateResult(long timeToNextUpdateSeconds, boolean updated) {
            this.timeToNextUpdateSeconds = timeToNextUpdateSeconds;
            this.updated = updated;
        }
    }

    public static class Versions {
        public final String adBlockedPage;
        public final String contentScript;
        public final String core;
        public final String extendedCss;
        public final String scriptletsLibrary;
        public final String stealthScript;
        public final String userScriptWrapper;

        public Versions(String core, String contentScript, String extendedCss, String stealthScript, String userScriptWrapper, String scriptletsLibrary, String adBlockedPage) {
            this.core = core;
            this.contentScript = contentScript;
            this.extendedCss = extendedCss;
            this.stealthScript = stealthScript;
            this.userScriptWrapper = userScriptWrapper;
            this.scriptletsLibrary = scriptletsLibrary;
            this.adBlockedPage = adBlockedPage;
        }
    }

    static {
        load();
    }

    public static native void checkCoreLibs();

    public static native void deinitNative();

    public static native long getCallbacksProfilingThresholdNanos();

    public static native Versions getCoreLibsVersions();

    public static native long getDebugContext();

    public static EnumSet<DeveloperModeFlag> getDeveloperModeFlags() {
        EnumSet<DeveloperModeFlag> enumSetAllOf = EnumSet.allOf(DeveloperModeFlag.class);
        int developerModeFlags0 = getDeveloperModeFlags0();
        for (DeveloperModeFlag developerModeFlag : DeveloperModeFlag.values()) {
            if ((developerModeFlag.value & developerModeFlags0) == 0) {
                enumSetAllOf.remove(developerModeFlag);
            }
        }
        return enumSetAllOf;
    }

    private static native int getDeveloperModeFlags0();

    public static native long getOpenDescriptorsLimit();

    public static synchronized boolean init(Context context, CoreLibsConfig coreLibsConfig) {
        boolean zInitNative;
        Context applicationContext = context.getApplicationContext();
        zInitNative = initNative(coreLibsConfig);
        if (zInitNative) {
            NetworkReceiver networkReceiver2 = new NetworkReceiver();
            networkReceiver = networkReceiver2;
            applicationContext.registerReceiver(networkReceiver2, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        return zInitNative;
    }

    public static native boolean initNative(CoreLibsConfig coreLibsConfig);

    public static void load() {
        System.loadLibrary("adguard-core");
    }

    @NonNull
    public static native UpdateResult performCRLiteDBUpdate(HttpRequestHelper httpRequestHelper);

    public static native UpdateResult performSafeBrowsingUpdate(HttpRequestHelper httpRequestHelper);

    public static void refreshNetworkParams(Context context) {
        NativeLogger.Facade facade = LOG;
        facade.info("Refreshing network parameters (reachability cache and DNS servers)", new Object[0]);
        ProxyUtils.flushReachabilityCache();
        ProxyUtils.dnsChangedNotify();
        facade.info("Finished refreshing network parameters", new Object[0]);
    }

    private static native void setDeveloperModeFlags(int i);

    public static void setDeveloperModeFlags(EnumSet<DeveloperModeFlag> enumSet) {
        Iterator<DeveloperModeFlag> it = enumSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= it.next().value;
        }
        setDeveloperModeFlags(i);
    }

    public synchronized void deinit(Context context) {
        Context applicationContext = context.getApplicationContext();
        NetworkReceiver networkReceiver2 = networkReceiver;
        if (networkReceiver2 == null) {
            throw new IllegalStateException("CoreLibs are already deinitialized");
        }
        applicationContext.unregisterReceiver(networkReceiver2);
        IOUtils.closeQuietly(networkReceiver);
        networkReceiver = null;
        deinitNative();
    }
}
