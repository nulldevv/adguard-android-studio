package lowered.com.adguard.android.ui.viewmodel.onboarding;

/** OnboardingViewModel.kt (com.adguard.android.ui.viewmodel.onboarding.a) */
public final class OnboardingViewModel {
    public String privacyPolicyLink;
    /** Lm3/L; */
    public Object singleThread;
    /** LD1/h; */
    public Object links;
    /** La1/a; */
    public Object settingsManager;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** LK0/a; */
    public Object plusManager;
    /** Lx/a; */
    public Object distributionManager;
    /** LJ3/t; */
    public Object eventsManager;
    /** Lm3/N; */
    public Object threading;
    /** Lcom/adguard/android/ui/viewmodel/onboarding/a$c; */
    public Object privacyLevel;
    public boolean socialProtection;
    public boolean filterSearchAds;
    public boolean blockAnnoyances;
    public boolean browsingSecurity;
    public boolean functionalityAvailable;
    /** Lg5/l; */
    public Object welcomeLiveData;
    /** Lg5/l; */
    public Object vpnLiveData;
    /** Lg5/l; */
    public Object annoyancesLiveData;
    /** Lg5/l; */
    public Object functionalityAvailableLiveData;
    /** Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public Object strategy;
    public boolean navigatedFromGeneralSettings;
    public boolean disableYoutubePlayer;
    public String eulaLink;

    /** <init>(LD1/h;La1/a;Lj1/c;LJ/i;Lcom/adguard/android/management/filtering/a;Ly/c;LY0/c;LK0/a;Lx/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object links, Object settingsManager, Object uiSettingsManager, Object httpsFilteringManager, Object filteringManager, Object dnsFilteringManager, Object protectionSettingsManager, Object plusManager, Object distributionManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.Intrinsics.g(distributionManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).links = links;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).settingsManager = settingsManager;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).httpsFilteringManager = httpsFilteringManager;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager = filteringManager;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).plusManager = plusManager;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).distributionManager = distributionManager;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).eventsManager = eventsManager;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).threading = threading;
        settingsManager = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$c.Standard;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).privacyLevel = settingsManager;
        iA2 = 1;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).socialProtection = iA2;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filterSearchAds = iA2;
        settingsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) settingsManager).$init();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).welcomeLiveData = settingsManager;
        settingsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) settingsManager).$init();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).vpnLiveData = settingsManager;
        settingsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) settingsManager).$init();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).annoyancesLiveData = settingsManager;
        settingsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) settingsManager).$init();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).functionalityAvailableLiveData = settingsManager;
        settingsManager = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).strategy = settingsManager;
        iA2 = ((api.x.DistributionManager) distributionManager).e();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).disableYoutubePlayer = iA2;
        settingsManager = "onboarding";
        uiSettingsManager = ((api.D1.Links) links).f0(settingsManager);
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).eulaLink = uiSettingsManager;
        links = ((api.D1.Links) links).m(settingsManager);
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).privacyPolicyLink = links;
        links = "onboarding-view-model";
        links = ((api.m3.Threading) threading).b(links);
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).singleThread = links;
        return;
    }

    /** c(Lcom/adguard/android/ui/viewmodel/onboarding/a;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).filteringManager;
        return arg1;
    }

    /** d(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LJ/i; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).httpsFilteringManager;
        return arg1;
    }

    /** e(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LD1/h; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).links;
        return arg1;
    }

    /** f(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LK0/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).plusManager;
        return arg1;
    }

    /** g(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LY0/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).protectionSettingsManager;
        return arg1;
    }

    /** h(Lcom/adguard/android/ui/viewmodel/onboarding/a;Z)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).functionalityAvailable = arg2;
        return;
    }

    /** A(Landroid/content/Context;)Z */
    public static int A(Object self, Object context) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
        iA1 = ((api.com.adguard.android.service.vpn.LocalVpnService$a) o0).o(context);
        return iA1;
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).singleThread;
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$e.$allocate();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$e) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).singleThread;
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$f.$allocate();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$f) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** D(Landroid/content/Context;)V */
    public static void D(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$g.$allocate();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$g) o1).$init(self, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** E(Landroid/content/Context;)V */
    public static void E(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$h.$allocate();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$h) o1).$init(self, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).vpnLiveData;
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
        return;
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).welcomeLiveData;
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
        return;
    }

    /** H(I)Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object H(Object self, int code) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Companion;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    oA1 = api.x5.Countable$a.ofOrNull$default(o0, code, o1, i2, o1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base;
                case 2:
                    return oA1;
            }
        }
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).settingsManager;
        i1 = 1;
        ((api.a1.SettingsManager) o0).setOnboardingFirstShown(i1);
        return;
    }

    /** J(Z)V */
    public static void setBlockAnnoyances(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).blockAnnoyances = arg1;
        return;
    }

    /** K(Z)V */
    public static void setBrowsingSecurity(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).browsingSecurity = arg1;
        return;
    }

    /** L(Z)V */
    public static void setCrashReporting(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).settingsManager;
        ((api.a1.SettingsManager) o0).setAutomaticCrashReporting(arg1);
        return;
    }

    /** M(Z)V */
    public static void setFilterSearchAds(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filterSearchAds = arg1;
        return;
    }

    /** N(Z)V */
    public static void setNavigatedFromGeneralSettings(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).navigatedFromGeneralSettings = arg1;
        return;
    }

    /** O(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V */
    public static void setPrivacyLevel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).privacyLevel = arg1;
        return;
    }

    /** P(Z)V */
    public static void setPrivacyPolicy(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).settingsManager;
        ((api.a1.SettingsManager) o0).setPrivacyPolicy(arg1);
        return;
    }

    /** Q(Z)V */
    public static void setSocialProtection(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).socialProtection = arg1;
        return;
    }

    /** R(Z)V */
    public static void setTechnicalAndInteractionData(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).settingsManager;
                    ((api.a1.SettingsManager) o0).setTechnicalAndInteractionData(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).eventsManager;
                    ((api.J3.EventsManager) oA1).a();
                case 2:
                    return;
            }
        }
    }

    /** S(I)V */
    public static void S(Object self, int code) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).H(code);
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).strategy = oA1;
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
        o1 = api.com.adguard.android.management.filtering.FilteringManager.b;
        o1 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o1).d();
        ((api.com.adguard.android.management.filtering.FilteringManager) o0).L9(o1);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    i1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filterSearchAds;
                    i2 = 1;
                    i1 = i1 ^ i2;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setUsefulAdsEnabled(i1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    i1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).socialProtection;
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).blockAnnoyances;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = i3;
                    block = 5; continue;
                case 4:
                    i1 = i2;
                case 5:
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setAnnoyancesBlockingEnabled(i1);
                    o0 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o0).c();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.model.filter.FilterGroup.class);
                    o4 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o4).ja(o1);
                    block = 6; continue;
                case 8:
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).blockAnnoyances;
                    i1 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).socialProtection;
                    if (i0 != i1) { block = 15; continue; }
                case 9:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o0).d();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).l(i1);
                    block = 10; continue;
                case 12:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o0).e();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 13:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 14:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).l(i1);
                    block = 13; continue;
                case 15:
                    if (i0 == 0) { block = 19; continue; }
                case 16:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o0).d();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 17:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 18:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).l(i1);
                    block = 17; continue;
                case 19:
                    if (i1 == 0) { block = 23; continue; }
                case 20:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o0).e();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 21:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).l(i1);
                    block = 21; continue;
                case 23:
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).browsingSecurity;
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setBrowsingSecurityEnabled(i2);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Security;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).Q4(o1);
                    block = 26; continue;
                case 25:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setBrowsingSecurityEnabled(i3);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Security;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).ja(o1);
                case 26:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).privacyLevel;
                    o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$d.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    if (i0 == i2) { block = 32; continue; }
                case 27:
                    i1 = 2;
                    if (i0 == i1) { block = 31; continue; }
                case 28:
                    i1 = 3;
                    if (i0 == i1) { block = 30; continue; }
                case 29:
                    block = 33; continue;
                case 30:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).Q4(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    o1 = api.com.adguard.android.management.filtering.StealthModeLevel.High;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setStealthModeLevel(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setStealthModeEnabled(i2);
                    block = 33; continue;
                case 31:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).Q4(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    o1 = api.com.adguard.android.management.filtering.StealthModeLevel.Standard;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setStealthModeLevel(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setStealthModeEnabled(i2);
                    block = 33; continue;
                case 32:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setStealthModeEnabled(i3);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).ja(o1);
                case 33:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).privacyLevel;
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).k(o0);
                    return;
            }
        }
    }

    /** k(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V */
    public static void k(Object self, Object privacyLevel) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$c.None;
                    if (privacyLevel == o0) { block = 20; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$c.Standard;
                    if (privacyLevel != o0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    privacyLevel = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).dnsFilteringManager;
                    i0 = 1;
                    ((api.y.DnsFilteringManager) privacyLevel).L6(i0);
                    privacyLevel = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).dnsFilteringManager;
                    ((api.y.DnsFilteringManager) privacyLevel).m5(i0);
                    privacyLevel = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).dnsFilteringManager;
                    privacyLevel = ((api.y.DnsFilteringManager) privacyLevel).u3();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    privacyLevel = ((api.java.lang.Iterable) privacyLevel).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) privacyLevel).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) privacyLevel).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsProvider.class);
                    o2 = ((api.I3.DnsProvider) o2).getServers();
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o2 = api.f7.q.m();
                case 7:
                    api.f7.q.C(o1, o2);
                    block = 4; continue;
                case 8:
                    privacyLevel = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) privacyLevel).hasNext();
                    if (i1 == 0) { block = 17; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) privacyLevel).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    o2 = ((api.I3.DnsServer) o2).getUpstreams();
                    if (o2 == null) { block = 14; continue; }
                case 11:
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i2 = 0;
                    o2 = null;
                    block = 15; continue;
                case 14:
                    i2 = i0;
                case 15:
                    i2 = i2 ^ i0;
                    if (i2 == 0) { block = 9; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i1 = 0;
                    o1 = null;
                case 18:
                    o1 = bridge.Runtime.cast(o1, api.I3.FeaturedDnsServer.class);
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    privacyLevel = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).dnsFilteringManager;
                    ((api.y.DnsFilteringManager) privacyLevel).Z9(o1);
                case 20:
                    return;
            }
        }
    }

    /** l(I)V */
    public static void l(Object self, int id) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    oA1 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).L3(id);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).filteringManager;
                    i1 = 1;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).Y9(oA1, i1);
                case 2:
                    return;
            }
        }
    }

    /** m()Lg5/l; */
    public static Object getAnnoyancesLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).annoyancesLiveData;
        return o0;
    }

    /** n()Z */
    public static int getCrashReporting(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).settingsManager;
        i0 = ((api.a1.SettingsManager) o0).getAutomaticCrashReporting();
        return i0;
    }

    /** o()Z */
    public static int getDisableYoutubePlayer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).disableYoutubePlayer;
        return i0;
    }

    /** p()Ljava/lang/String; */
    public static Object getEulaLink(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).eulaLink;
        return o0;
    }

    /** q()Z */
    public static int getFunctionalityAvailable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).functionalityAvailable;
        return i0;
    }

    /** r()Lg5/l; */
    public static Object getFunctionalityAvailableLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).functionalityAvailableLiveData;
        return o0;
    }

    /** s()Z */
    public static int getNavigatedFromGeneralSettings(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).navigatedFromGeneralSettings;
        return i0;
    }

    /** t()Z */
    public static int getPrivacyPolicy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).settingsManager;
        i0 = ((api.a1.SettingsManager) o0).getPrivacyPolicy();
        return i0;
    }

    /** u()Ljava/lang/String; */
    public static Object getPrivacyPolicyLink(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).privacyPolicyLink;
        return o0;
    }

    /** v()Z */
    public static int getPromoScreenShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).uiSettingsManager;
        i0 = ((api.j1.UiSettingsManager) o0).Y0();
        return i0;
    }

    /** w()Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object getStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).strategy;
        return o0;
    }

    /** x()Z */
    public static int getTechnicalAndInteractionData(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).settingsManager;
        i0 = ((api.a1.SettingsManager) o0).getTechnicalAndInteractionData();
        return i0;
    }

    /** y()Lg5/l; */
    public static Object getVpnLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).vpnLiveData;
        return o0;
    }

    /** z()Lg5/l; */
    public static Object getWelcomeLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) self).welcomeLiveData;
        return o0;
    }
}
