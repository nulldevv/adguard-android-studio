package lowered.I2;

/** ProtectionViewModel.kt (I2.U) */
public final class ProtectionViewModel {
    /** LI2/U$a; */
    public static Object q;
    /** LK0/a; */
    public Object plusManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LH/x; */
    public Object firewallManager;
    /** LQ0/a; */
    public Object processManager;
    /** Ln0/b; */
    public Object integrationManager;
    /** La1/a; */
    public Object settingsManager;
    /** Lx/a; */
    public Object distributionManager;
    /** LK3/b; */
    public Object experimentManager;
    /** LB/b; */
    public Object protectionExperiment;
    /** LD1/h; */
    public Object links;
    /** LY2/c; */
    public Object appStoreDetector;
    /** Lm3/L; */
    public Object asyncExecutor;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** Lg5/l; */
    public Object uiEffectLiveData;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.ProtectionViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.ProtectionViewModel$a) o0).$init(o1);
        api.I2.ProtectionViewModel.q = o0;
        return;
    }

    /** <init>(LK0/a;Lcom/adguard/android/management/filtering/a;Ly/c;LH/x;LQ0/a;Ln0/b;La1/a;Lx/a;LK3/b;LB/b;LD1/h;LY2/c;Lm3/L;LJ3/t;)V */
    public static void initialize(Object self, Object plusManager, Object filteringManager, Object dnsFilteringManager, Object firewallManager, Object processManager, Object integrationManager, Object settingsManager, Object distributionManager, Object experimentManager, Object protectionExperiment, Object links, Object appStoreDetector, Object asyncExecutor, Object eventsManager) throws Throwable {
        Object o0 = null;
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.g(processManager, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.g(integrationManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.Intrinsics.g(distributionManager, o0);
        o0 = "experimentManager";
        api.kotlin.jvm.internal.Intrinsics.g(experimentManager, o0);
        o0 = "protectionExperiment";
        api.kotlin.jvm.internal.Intrinsics.g(protectionExperiment, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "appStoreDetector";
        api.kotlin.jvm.internal.Intrinsics.g(appStoreDetector, o0);
        o0 = "asyncExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(asyncExecutor, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.ProtectionViewModel) self).plusManager = plusManager;
        ((api.I2.ProtectionViewModel) self).filteringManager = filteringManager;
        ((api.I2.ProtectionViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.I2.ProtectionViewModel) self).firewallManager = firewallManager;
        ((api.I2.ProtectionViewModel) self).processManager = processManager;
        ((api.I2.ProtectionViewModel) self).integrationManager = integrationManager;
        ((api.I2.ProtectionViewModel) self).settingsManager = settingsManager;
        ((api.I2.ProtectionViewModel) self).distributionManager = distributionManager;
        ((api.I2.ProtectionViewModel) self).experimentManager = experimentManager;
        ((api.I2.ProtectionViewModel) self).protectionExperiment = protectionExperiment;
        ((api.I2.ProtectionViewModel) self).links = links;
        ((api.I2.ProtectionViewModel) self).appStoreDetector = appStoreDetector;
        ((api.I2.ProtectionViewModel) self).asyncExecutor = asyncExecutor;
        plusManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) plusManager).$init();
        ((api.I2.ProtectionViewModel) self).configurationLiveData = plusManager;
        plusManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) plusManager).$init();
        ((api.I2.ProtectionViewModel) self).uiEffectLiveData = plusManager;
        return;
    }

    /** c(LI2/U;)Lx/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.ProtectionViewModel) arg1).distributionManager;
        return arg1;
    }

    /** d(LI2/U;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.ProtectionViewModel) arg1).filteringManager;
        return arg1;
    }

    /** e(LI2/U;)Ln0/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.ProtectionViewModel) arg1).integrationManager;
        return arg1;
    }

    /** f(LI2/U;)LD1/h; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.ProtectionViewModel) arg1).links;
        return arg1;
    }

    /** g(LI2/U;)LK0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.ProtectionViewModel) arg1).plusManager;
        return arg1;
    }

    /** h(LI2/U;)LQ0/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.ProtectionViewModel) arg1).processManager;
        return arg1;
    }

    /** i(LI2/U;)La1/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.I2.ProtectionViewModel) arg1).settingsManager;
        return arg1;
    }

    /** j(LI2/U;)Z */
    public static int j(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.ProtectionViewModel) arg1).w();
        return iA0;
    }

    /** k(Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object self, Object channelName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.I2.ProtectionViewModel) self).links;
        o1 = ((api.I2.ProtectionViewModel) self).appStoreDetector;
        i1 = ((api.Y2.AppStoreDetector) o1).a();
        o1 = api.java.lang.String.valueOf$3(i1);
        o2 = "protection_view_model";
        channelName = ((api.D1.Links) o0).b0(o2, channelName, o1);
        return channelName;
    }

    /** A(Z)V */
    public static void setBrowsingSecurityEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel) self).filteringManager;
        ((api.com.adguard.android.management.filtering.FilteringManager) o0).setBrowsingSecurityEnabled(arg1);
        return;
    }

    /** B(Z)V */
    public static void setDnsModuleEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel) self).dnsFilteringManager;
        ((api.y.DnsFilteringManager) o0).L6(arg1);
        return;
    }

    /** C(Z)V */
    public static void setFirewallEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel) self).firewallManager;
        ((api.H.FirewallManager) o0).setEnabled(arg1);
        return;
    }

    /** D(Z)V */
    public static void setStealthModeEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel) self).filteringManager;
        ((api.com.adguard.android.management.filtering.FilteringManager) o0).setStealthModeEnabled(arg1);
        return;
    }

    /** l()LI2/U$c; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ProtectionViewModel) self).settingsManager;
                    o0 = ((api.a1.SettingsManager) o0).getUpdateChannel();
                    o1 = api.I2.ProtectionViewModel$d.a;
                    i2 = ((api.java.lang.Enum) o0).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 5; continue; }
                case 1:
                    i2 = 2;
                    if (i1 == i2) { block = 5; continue; }
                case 2:
                    i2 = 3;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    o1 = api.I2.ProtectionViewModel$c$b.$allocate();
                    o0 = ((api.com.adguard.android.storage.UpdateChannel) o0).getChannelName();
                    o0 = ((api.I2.ProtectionViewModel) self).k(o0);
                    ((api.I2.ProtectionViewModel$c$b) o1).$init(o0);
                    block = 6; continue;
                case 4:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o1 = api.I2.ProtectionViewModel$c$a.$allocate();
                    o8 = api.g5.MarketRedirectFallback$a.$allocate();
                    o0 = ((api.com.adguard.android.storage.UpdateChannel) o0).getChannelName();
                    o3 = ((api.I2.ProtectionViewModel) self).k(o0);
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = o8;
                    ((api.g5.MarketRedirectFallback$a) o2).$init(o3, o4, i5, i6, o7);
                    o0 = "com.adguard.vpn";
                    ((api.I2.ProtectionViewModel$c$a) o1).$init(o0, o8);
                case 6:
                    return o1;
            }
        }
    }

    /** m()Z */
    public static int getAdBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.ProtectionViewModel) self).filteringManager;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAdBlockingEnabled();
        return i0;
    }

    /** n()Z */
    public static int getAnnoyanceBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.ProtectionViewModel) self).filteringManager;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAnnoyancesBlockingEnabled();
        return i0;
    }

    /** o()Z */
    public static int getBrowsingSecurityEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.ProtectionViewModel) self).filteringManager;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getBrowsingSecurityEnabled();
        return i0;
    }

    /** p()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel) self).configurationLiveData;
        return o0;
    }

    /** q()Z */
    public static int getDnsModuleEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.ProtectionViewModel) self).dnsFilteringManager;
        i0 = ((api.y.DnsFilteringManager) o0).d2();
        return i0;
    }

    /** r()Z */
    public static int getFirewallEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.ProtectionViewModel) self).firewallManager;
        i0 = ((api.H.FirewallManager) o0).G2();
        return i0;
    }

    /** s()Z */
    public static int getStealthModeEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.ProtectionViewModel) self).filteringManager;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getStealthModeEnabled();
        return i0;
    }

    /** t()Lg5/l; */
    public static Object getUiEffectLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel) self).uiEffectLiveData;
        return o0;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.z.EventName.InstallVpnClick;
        o1 = api.z.EventRefererPage.DoubleUpProtectionVpnDialog;
        ((api.M5.TelemetryViewModel) self).a(o0, o1);
        o0 = ((api.I2.ProtectionViewModel) self).uiEffectLiveData;
        o1 = ((api.I2.ProtectionViewModel) self).l();
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** v(Lz/e;)V */
    public static void v(Object self, Object currentPage) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "currentPage";
        api.kotlin.jvm.internal.Intrinsics.g(currentPage, o0);
        o0 = ((api.I2.ProtectionViewModel) self).asyncExecutor;
        o1 = api.I2.ProtectionViewModel$e.$allocate();
        ((api.I2.ProtectionViewModel$e) o1).$init(self, currentPage);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ProtectionViewModel) self).experimentManager;
                    o1 = ((api.I2.ProtectionViewModel) self).protectionExperiment;
                    o1 = ((api.B.ProtectionExperiment) o1).d();
                    o0 = ((api.K3.ExperimentManager) o0).e(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.ProtectionViewModel) self).protectionExperiment;
                    o0 = ((api.B.ProtectionExperiment) o0).a();
                case 2:
                    o1 = api.B.ProtectionExperiment.d;
                    o1 = ((api.B.ProtectionExperiment$a) o1).a();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    return i0;
            }
        }
    }

    /** x(Z)V */
    public static void setAdBlockingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel) self).filteringManager;
        ((api.com.adguard.android.management.filtering.FilteringManager) o0).setAdBlockingEnabled(arg1);
        return;
    }

    /** y(Z)V */
    public static void setAnnoyanceBlockingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ProtectionViewModel) self).filteringManager;
        ((api.com.adguard.android.management.filtering.FilteringManager) o0).setAnnoyancesBlockingEnabled(arg1);
        return;
    }

    /** z(Ljava/util/List;)V */
    public static void z(Object self, Object filterIds) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.Intrinsics.g(filterIds, o0);
        o0 = ((api.I2.ProtectionViewModel) self).asyncExecutor;
        o1 = api.I2.ProtectionViewModel$f.$allocate();
        ((api.I2.ProtectionViewModel$f) o1).$init(self, filterIds);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
