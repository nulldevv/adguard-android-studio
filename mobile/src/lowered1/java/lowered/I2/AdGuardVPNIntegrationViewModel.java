package lowered.I2;

/** AdGuardVPNIntegrationViewModel.kt (I2.e) */
public final class AdGuardVPNIntegrationViewModel {
    /** LI2/e$a; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** Ln0/b; */
    public Object integrationManager;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** La1/a; */
    public Object settingsManager;
    /** LD1/h; */
    public Object links;
    /** LY2/c; */
    public Object appStoreDetector;
    /** Lg5/l; */
    public Object integrationStateLiveData;
    /** Lg5/l; */
    public Object uiEffectLiveData;
    /** LC5/b; */
    public Object holder;
    /** Lm3/L; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.AdGuardVPNIntegrationViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.AdGuardVPNIntegrationViewModel$a) o0).$init(o1);
        api.I2.AdGuardVPNIntegrationViewModel.k = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.I2.AdGuardVPNIntegrationViewModel.l = o0;
        return;
    }

    /** <init>(Ln0/b;Lj1/c;La1/a;LD1/h;LY2/c;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object integrationManager, Object uiSettingsManager, Object settingsManager, Object links, Object appStoreDetector, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.g(integrationManager, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "appStoreDetector";
        api.kotlin.jvm.internal.Intrinsics.g(appStoreDetector, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.AdGuardVPNIntegrationViewModel) self).integrationManager = integrationManager;
        ((api.I2.AdGuardVPNIntegrationViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.I2.AdGuardVPNIntegrationViewModel) self).settingsManager = settingsManager;
        ((api.I2.AdGuardVPNIntegrationViewModel) self).links = links;
        ((api.I2.AdGuardVPNIntegrationViewModel) self).appStoreDetector = appStoreDetector;
        integrationManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) integrationManager).$init();
        ((api.I2.AdGuardVPNIntegrationViewModel) self).integrationStateLiveData = integrationManager;
        integrationManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) integrationManager).$init();
        ((api.I2.AdGuardVPNIntegrationViewModel) self).uiEffectLiveData = integrationManager;
        integrationManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        uiSettingsManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) integrationManager).$init(uiSettingsManager, iA3, uiSettingsManager);
        ((api.I2.AdGuardVPNIntegrationViewModel) self).holder = integrationManager;
        integrationManager = "adguard-vpn-integration-view-model";
        integrationManager = ((api.m3.Threading) threading).b(integrationManager);
        ((api.I2.AdGuardVPNIntegrationViewModel) self).singleThread = integrationManager;
        return;
    }

    /** c(LI2/e;)LC5/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.AdGuardVPNIntegrationViewModel) arg1).holder;
        return arg1;
    }

    /** d(LI2/e;)Ln0/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.AdGuardVPNIntegrationViewModel) arg1).integrationManager;
        return arg1;
    }

    /** e()LC3/n; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.I2.AdGuardVPNIntegrationViewModel.l;
        return o0;
    }

    /** f(LI2/e;)La1/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.AdGuardVPNIntegrationViewModel) arg1).settingsManager;
        return arg1;
    }

    /** g(LI2/e;)Lj1/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.AdGuardVPNIntegrationViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object channelName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.I2.AdGuardVPNIntegrationViewModel) self).links;
        o1 = ((api.I2.AdGuardVPNIntegrationViewModel) self).appStoreDetector;
        i1 = ((api.Y2.AppStoreDetector) o1).a();
        o1 = api.java.lang.String.valueOf$3(i1);
        o2 = "adguard_vpn_integration_screen";
        channelName = ((api.D1.Links) o0).b0(o2, channelName, o1);
        return channelName;
    }

    /** i()LI2/e$c; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AdGuardVPNIntegrationViewModel) self).settingsManager;
                    o0 = ((api.a1.SettingsManager) o0).getUpdateChannel();
                    o1 = api.I2.AdGuardVPNIntegrationViewModel$d.a;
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
                    o1 = api.I2.AdGuardVPNIntegrationViewModel$c$b.$allocate();
                    o0 = ((api.com.adguard.android.storage.UpdateChannel) o0).getChannelName();
                    o0 = ((api.I2.AdGuardVPNIntegrationViewModel) self).h(o0);
                    ((api.I2.AdGuardVPNIntegrationViewModel$c$b) o1).$init(o0);
                    block = 6; continue;
                case 4:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o1 = api.I2.AdGuardVPNIntegrationViewModel$c$a.$allocate();
                    o8 = api.g5.MarketRedirectFallback$a.$allocate();
                    o0 = ((api.com.adguard.android.storage.UpdateChannel) o0).getChannelName();
                    o3 = ((api.I2.AdGuardVPNIntegrationViewModel) self).h(o0);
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
                    ((api.I2.AdGuardVPNIntegrationViewModel$c$a) o1).$init(o0, o8);
                case 6:
                    return o1;
            }
        }
    }

    /** j()Lg5/l; */
    public static Object getIntegrationStateLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AdGuardVPNIntegrationViewModel) self).integrationStateLiveData;
        return o0;
    }

    /** k()Lg5/l; */
    public static Object getUiEffectLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AdGuardVPNIntegrationViewModel) self).uiEffectLiveData;
        return o0;
    }

    /** l(Lz/e;)V */
    public static void l(Object self, Object currentPage) throws Throwable {
        Object o0 = null;
        o0 = "currentPage";
        api.kotlin.jvm.internal.Intrinsics.g(currentPage, o0);
        o0 = api.z.EventName.InstallVpnClick;
        ((api.M5.TelemetryViewModel) self).a(o0, currentPage);
        currentPage = ((api.I2.AdGuardVPNIntegrationViewModel) self).uiEffectLiveData;
        o0 = ((api.I2.AdGuardVPNIntegrationViewModel) self).i();
        ((api.androidx.lifecycle.MutableLiveData) currentPage).postValue(o0);
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AdGuardVPNIntegrationViewModel) self).uiEffectLiveData;
        o1 = ((api.I2.AdGuardVPNIntegrationViewModel) self).i();
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AdGuardVPNIntegrationViewModel) self).singleThread;
        o1 = api.I2.AdGuardVPNIntegrationViewModel$e.$allocate();
        ((api.I2.AdGuardVPNIntegrationViewModel$e) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AdGuardVPNIntegrationViewModel) self).singleThread;
        o1 = api.I2.AdGuardVPNIntegrationViewModel$f.$allocate();
        ((api.I2.AdGuardVPNIntegrationViewModel$f) o1).$init(self, state);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
