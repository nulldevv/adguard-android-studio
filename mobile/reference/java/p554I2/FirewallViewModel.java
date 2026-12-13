package p554I2;

import androidx.p562lifecycle.MutableLiveData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p026C5.OptionalHolder;
import p032D1.Links;
import p070H.FirewallManager;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p161Q0.ProcessManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p362i2.FirewallIconsState;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.F, reason: use source file name */
/* JADX INFO: compiled from: FirewallViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u00022 B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0010J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R#\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&8\u0006¢\u0006\f\n\u0004\b\u0017\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00100¨\u00063"}, m34209d2 = {"LI2/F;", "LM5/a;", "LH/x;", "firewallManager", "LQ0/a;", "processManager", "LD1/h;", "links", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LH/x;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V", "Le7/E;", "h", "()V", "", "usageAccessProvided", "firewallEnabled", "globalEnabled", "functionEnabled", "Li2/j;", "e", "(ZZZZ)Li2/j;", "g", "enabled", "j", "(Z)V", "k", IntegerTokenConverter.CONVERTER_KEY, "l", "b", "LH/x;", "c", "LQ0/a;", DateTokenConverter.CONVERTER_KEY, "LD1/h;", "Landroidx/lifecycle/MutableLiveData;", "LC5/b;", "LI2/F$b;", "Landroidx/lifecycle/MutableLiveData;", "f", "()Landroidx/lifecycle/MutableLiveData;", "liveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData<OptionalHolder<Configuration>> liveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.F$b, reason: from toString */
    /* JADX INFO: compiled from: FirewallViewModel.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b+\u0010(R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b.\u0010(R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b/\u0010(R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b1\u0010(R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b%\u0010(R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010&\u001a\u0004\b)\u0010(R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b5\u0010(R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010&\u001a\u0004\b7\u0010(R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001eR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\b0\u0010<R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b=\u0010;\u001a\u0004\b-\u0010<R\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b>\u0010<R\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b=\u0010<R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b5\u0010?\u001a\u0004\b6\u0010@R\u0017\u0010\u0017\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b'\u0010?\u001a\u0004\b2\u0010@R\u0017\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b/\u0010?\u001a\u0004\b8\u0010@R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b1\u0010?\u001a\u0004\b3\u0010@R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bA\u0010?\u001a\u0004\b4\u0010@¨\u0006B"}, m34209d2 = {"LI2/F$b;", "", "", "usageStatsAccess", "firewallEnabled", "globalFirewallRuleEnabled", "customFirewallRuleEnabled", "notificationEnabled", "wifiInternetAccessAllowed", "wifiInternetAccessAllowedWhenDeviceScreenTurnedOff", "cellularInternetAccessAllowed", "cellularInternetAccessAllowedWhenDeviceScreenTurnedOff", "roamingInternetState", "customFirewallRulesExists", "", "privacyUrl", "LX4/a;", "globalRulesColorStrategy", "customRulesColorStrategy", "quickActionColorStrategy", "notificationsColorStrategy", "Li2/j;", "iconForWifiInternetAccessState", "iconForCellularInternetAccessState", "iconForWifiInternetAccessWhenScreenTurnedOffState", "iconForCellularInternetAccessWhenScreenTurnedOffState", "iconForRoamingInternetState", "<init>", "(ZZZZZZZZZZZLjava/lang/String;LX4/a;LX4/a;LX4/a;LX4/a;Li2/j;Li2/j;Li2/j;Li2/j;Li2/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "r", "()Z", "b", "e", "c", "f", DateTokenConverter.CONVERTER_KEY, "m", "s", "g", "t", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "q", "k", "getCustomFirewallRulesExists", "l", "Ljava/lang/String;", "o", "LX4/a;", "()LX4/a;", "n", "p", "Li2/j;", "()Li2/j;", "u", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean usageStatsAccess;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean firewallEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean globalFirewallRuleEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean customFirewallRuleEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean notificationEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean wifiInternetAccessAllowed;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean wifiInternetAccessAllowedWhenDeviceScreenTurnedOff;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean cellularInternetAccessAllowed;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean cellularInternetAccessAllowedWhenDeviceScreenTurnedOff;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final boolean roamingInternetState;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final boolean customFirewallRulesExists;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final String privacyUrl;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final ColorStrategy globalRulesColorStrategy;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final ColorStrategy customRulesColorStrategy;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final ColorStrategy quickActionColorStrategy;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final ColorStrategy notificationsColorStrategy;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForWifiInternetAccessState;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForCellularInternetAccessState;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForWifiInternetAccessWhenScreenTurnedOffState;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForCellularInternetAccessWhenScreenTurnedOffState;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
        public final FirewallIconsState iconForRoamingInternetState;

        public Configuration(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, String privacyUrl, ColorStrategy globalRulesColorStrategy, ColorStrategy customRulesColorStrategy, ColorStrategy quickActionColorStrategy, ColorStrategy notificationsColorStrategy, FirewallIconsState iconForWifiInternetAccessState, FirewallIconsState iconForCellularInternetAccessState, FirewallIconsState iconForWifiInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForCellularInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForRoamingInternetState) {
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            Intrinsics3.m34267g(globalRulesColorStrategy, "globalRulesColorStrategy");
            Intrinsics3.m34267g(customRulesColorStrategy, "customRulesColorStrategy");
            Intrinsics3.m34267g(quickActionColorStrategy, "quickActionColorStrategy");
            Intrinsics3.m34267g(notificationsColorStrategy, "notificationsColorStrategy");
            Intrinsics3.m34267g(iconForWifiInternetAccessState, "iconForWifiInternetAccessState");
            Intrinsics3.m34267g(iconForCellularInternetAccessState, "iconForCellularInternetAccessState");
            Intrinsics3.m34267g(iconForWifiInternetAccessWhenScreenTurnedOffState, "iconForWifiInternetAccessWhenScreenTurnedOffState");
            Intrinsics3.m34267g(iconForCellularInternetAccessWhenScreenTurnedOffState, "iconForCellularInternetAccessWhenScreenTurnedOffState");
            Intrinsics3.m34267g(iconForRoamingInternetState, "iconForRoamingInternetState");
            this.usageStatsAccess = z9;
            this.firewallEnabled = z10;
            this.globalFirewallRuleEnabled = z11;
            this.customFirewallRuleEnabled = z12;
            this.notificationEnabled = z13;
            this.wifiInternetAccessAllowed = z14;
            this.wifiInternetAccessAllowedWhenDeviceScreenTurnedOff = z15;
            this.cellularInternetAccessAllowed = z16;
            this.cellularInternetAccessAllowedWhenDeviceScreenTurnedOff = z17;
            this.roamingInternetState = z18;
            this.customFirewallRulesExists = z19;
            this.privacyUrl = privacyUrl;
            this.globalRulesColorStrategy = globalRulesColorStrategy;
            this.customRulesColorStrategy = customRulesColorStrategy;
            this.quickActionColorStrategy = quickActionColorStrategy;
            this.notificationsColorStrategy = notificationsColorStrategy;
            this.iconForWifiInternetAccessState = iconForWifiInternetAccessState;
            this.iconForCellularInternetAccessState = iconForCellularInternetAccessState;
            this.iconForWifiInternetAccessWhenScreenTurnedOffState = iconForWifiInternetAccessWhenScreenTurnedOffState;
            this.iconForCellularInternetAccessWhenScreenTurnedOffState = iconForCellularInternetAccessWhenScreenTurnedOffState;
            this.iconForRoamingInternetState = iconForRoamingInternetState;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getCellularInternetAccessAllowed() {
            return this.cellularInternetAccessAllowed;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getCellularInternetAccessAllowedWhenDeviceScreenTurnedOff() {
            return this.cellularInternetAccessAllowedWhenDeviceScreenTurnedOff;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getCustomFirewallRuleEnabled() {
            return this.customFirewallRuleEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final ColorStrategy getCustomRulesColorStrategy() {
            return this.customRulesColorStrategy;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFirewallEnabled() {
            return this.firewallEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.usageStatsAccess == configuration.usageStatsAccess && this.firewallEnabled == configuration.firewallEnabled && this.globalFirewallRuleEnabled == configuration.globalFirewallRuleEnabled && this.customFirewallRuleEnabled == configuration.customFirewallRuleEnabled && this.notificationEnabled == configuration.notificationEnabled && this.wifiInternetAccessAllowed == configuration.wifiInternetAccessAllowed && this.wifiInternetAccessAllowedWhenDeviceScreenTurnedOff == configuration.wifiInternetAccessAllowedWhenDeviceScreenTurnedOff && this.cellularInternetAccessAllowed == configuration.cellularInternetAccessAllowed && this.cellularInternetAccessAllowedWhenDeviceScreenTurnedOff == configuration.cellularInternetAccessAllowedWhenDeviceScreenTurnedOff && this.roamingInternetState == configuration.roamingInternetState && this.customFirewallRulesExists == configuration.customFirewallRulesExists && Intrinsics3.m34262b(this.privacyUrl, configuration.privacyUrl) && this.globalRulesColorStrategy == configuration.globalRulesColorStrategy && this.customRulesColorStrategy == configuration.customRulesColorStrategy && this.quickActionColorStrategy == configuration.quickActionColorStrategy && this.notificationsColorStrategy == configuration.notificationsColorStrategy && this.iconForWifiInternetAccessState == configuration.iconForWifiInternetAccessState && this.iconForCellularInternetAccessState == configuration.iconForCellularInternetAccessState && this.iconForWifiInternetAccessWhenScreenTurnedOffState == configuration.iconForWifiInternetAccessWhenScreenTurnedOffState && this.iconForCellularInternetAccessWhenScreenTurnedOffState == configuration.iconForCellularInternetAccessWhenScreenTurnedOffState && this.iconForRoamingInternetState == configuration.iconForRoamingInternetState;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getGlobalFirewallRuleEnabled() {
            return this.globalFirewallRuleEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final ColorStrategy getGlobalRulesColorStrategy() {
            return this.globalRulesColorStrategy;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final FirewallIconsState getIconForCellularInternetAccessState() {
            return this.iconForCellularInternetAccessState;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.usageStatsAccess) * 31) + Boolean.hashCode(this.firewallEnabled)) * 31) + Boolean.hashCode(this.globalFirewallRuleEnabled)) * 31) + Boolean.hashCode(this.customFirewallRuleEnabled)) * 31) + Boolean.hashCode(this.notificationEnabled)) * 31) + Boolean.hashCode(this.wifiInternetAccessAllowed)) * 31) + Boolean.hashCode(this.wifiInternetAccessAllowedWhenDeviceScreenTurnedOff)) * 31) + Boolean.hashCode(this.cellularInternetAccessAllowed)) * 31) + Boolean.hashCode(this.cellularInternetAccessAllowedWhenDeviceScreenTurnedOff)) * 31) + Boolean.hashCode(this.roamingInternetState)) * 31) + Boolean.hashCode(this.customFirewallRulesExists)) * 31) + this.privacyUrl.hashCode()) * 31) + this.globalRulesColorStrategy.hashCode()) * 31) + this.customRulesColorStrategy.hashCode()) * 31) + this.quickActionColorStrategy.hashCode()) * 31) + this.notificationsColorStrategy.hashCode()) * 31) + this.iconForWifiInternetAccessState.hashCode()) * 31) + this.iconForCellularInternetAccessState.hashCode()) * 31) + this.iconForWifiInternetAccessWhenScreenTurnedOffState.hashCode()) * 31) + this.iconForCellularInternetAccessWhenScreenTurnedOffState.hashCode()) * 31) + this.iconForRoamingInternetState.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final FirewallIconsState getIconForCellularInternetAccessWhenScreenTurnedOffState() {
            return this.iconForCellularInternetAccessWhenScreenTurnedOffState;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final FirewallIconsState getIconForRoamingInternetState() {
            return this.iconForRoamingInternetState;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final FirewallIconsState getIconForWifiInternetAccessState() {
            return this.iconForWifiInternetAccessState;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final FirewallIconsState getIconForWifiInternetAccessWhenScreenTurnedOffState() {
            return this.iconForWifiInternetAccessWhenScreenTurnedOffState;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getNotificationEnabled() {
            return this.notificationEnabled;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final ColorStrategy getNotificationsColorStrategy() {
            return this.notificationsColorStrategy;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final ColorStrategy getQuickActionColorStrategy() {
            return this.quickActionColorStrategy;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getRoamingInternetState() {
            return this.roamingInternetState;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final boolean getUsageStatsAccess() {
            return this.usageStatsAccess;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final boolean getWifiInternetAccessAllowed() {
            return this.wifiInternetAccessAllowed;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final boolean getWifiInternetAccessAllowedWhenDeviceScreenTurnedOff() {
            return this.wifiInternetAccessAllowedWhenDeviceScreenTurnedOff;
        }

        public String toString() {
            return "Configuration(usageStatsAccess=" + this.usageStatsAccess + ", firewallEnabled=" + this.firewallEnabled + ", globalFirewallRuleEnabled=" + this.globalFirewallRuleEnabled + ", customFirewallRuleEnabled=" + this.customFirewallRuleEnabled + ", notificationEnabled=" + this.notificationEnabled + ", wifiInternetAccessAllowed=" + this.wifiInternetAccessAllowed + ", wifiInternetAccessAllowedWhenDeviceScreenTurnedOff=" + this.wifiInternetAccessAllowedWhenDeviceScreenTurnedOff + ", cellularInternetAccessAllowed=" + this.cellularInternetAccessAllowed + ", cellularInternetAccessAllowedWhenDeviceScreenTurnedOff=" + this.cellularInternetAccessAllowedWhenDeviceScreenTurnedOff + ", roamingInternetState=" + this.roamingInternetState + ", customFirewallRulesExists=" + this.customFirewallRulesExists + ", privacyUrl=" + this.privacyUrl + ", globalRulesColorStrategy=" + this.globalRulesColorStrategy + ", customRulesColorStrategy=" + this.customRulesColorStrategy + ", quickActionColorStrategy=" + this.quickActionColorStrategy + ", notificationsColorStrategy=" + this.notificationsColorStrategy + ", iconForWifiInternetAccessState=" + this.iconForWifiInternetAccessState + ", iconForCellularInternetAccessState=" + this.iconForCellularInternetAccessState + ", iconForWifiInternetAccessWhenScreenTurnedOffState=" + this.iconForWifiInternetAccessWhenScreenTurnedOffState + ", iconForCellularInternetAccessWhenScreenTurnedOffState=" + this.iconForCellularInternetAccessWhenScreenTurnedOffState + ", iconForRoamingInternetState=" + this.iconForRoamingInternetState + ")";
        }
    }

    /* JADX INFO: renamed from: I2.F$c */
    /* JADX INFO: compiled from: FirewallViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallViewModel.this.m4822h();
        }
    }

    /* JADX INFO: renamed from: I2.F$d */
    /* JADX INFO: compiled from: FirewallViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3732i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(0);
            this.f3732i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallViewModel.this.firewallManager.mo4122ua(this.f3732i);
            FirewallViewModel.this.m4822h();
        }
    }

    /* JADX INFO: renamed from: I2.F$e */
    /* JADX INFO: compiled from: FirewallViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3734i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f3734i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallViewModel.this.firewallManager.setEnabled(this.f3734i);
            FirewallViewModel.this.m4822h();
        }
    }

    /* JADX INFO: renamed from: I2.F$f */
    /* JADX INFO: compiled from: FirewallViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3736i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z9) {
            super(0);
            this.f3736i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallViewModel.this.firewallManager.mo4113e8(this.f3736i);
            FirewallViewModel.this.m4822h();
        }
    }

    /* JADX INFO: renamed from: I2.F$g */
    /* JADX INFO: compiled from: FirewallViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3738i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f3738i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallViewModel.this.firewallManager.mo4120pa(this.f3738i);
            FirewallViewModel.this.m4822h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirewallViewModel(FirewallManager firewallManager, ProcessManager processManager, Links links, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.firewallManager = firewallManager;
        this.processManager = processManager;
        this.links = links;
        this.liveData = new RealTimeLiveData();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("firewall_view_model");
    }

    /* JADX INFO: renamed from: e */
    private final FirewallIconsState m4821e(boolean usageAccessProvided, boolean firewallEnabled, boolean globalEnabled, boolean functionEnabled) {
        if (usageAccessProvided && firewallEnabled && globalEnabled && functionEnabled) {
            return FirewallIconsState.On;
        }
        if (usageAccessProvided && firewallEnabled && globalEnabled && !functionEnabled) {
            return FirewallIconsState.Off;
        }
        if (!(usageAccessProvided && firewallEnabled && globalEnabled) && functionEnabled) {
            return FirewallIconsState.OnNeutral;
        }
        return ((usageAccessProvided && firewallEnabled && globalEnabled) || functionEnabled) ? FirewallIconsState.On : FirewallIconsState.OffNeutral;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m4822h() {
        Configuration configurationM1363a;
        boolean zMo10118b = this.processManager.mo10118b();
        boolean zMo4088G2 = this.firewallManager.mo4088G2();
        boolean zMo4095O1 = this.firewallManager.mo4095O1();
        boolean zMo4106Y2 = this.firewallManager.mo4106Y2();
        boolean zMo4097R5 = this.firewallManager.mo4097R5();
        boolean zMo4125z4 = this.firewallManager.mo4125z4();
        boolean zMo4117lb = this.firewallManager.mo4117lb();
        boolean zMo4086D9 = this.firewallManager.mo4086D9();
        boolean zMo4121u5 = this.firewallManager.mo4121u5();
        boolean zMo4084D2 = this.firewallManager.mo4084D2();
        OptionalHolder<Configuration> value = this.liveData.getValue();
        if (value != null && (configurationM1363a = value.m1363a()) != null && !configurationM1363a.getUsageStatsAccess() && zMo10118b) {
            m7880a(EventName2.FirewallActivated, EventRefererPage.FirewallScreen);
        }
        this.configurationHolder.m1367e(new Configuration(zMo10118b, zMo10118b && zMo4088G2, zMo4095O1, zMo4106Y2, zMo4084D2, zMo4097R5 && zMo10118b, zMo4125z4 && zMo10118b, zMo4117lb && zMo10118b, zMo4086D9 && zMo10118b, zMo4121u5 && zMo10118b, !this.firewallManager.mo4126z8().isEmpty(), this.links.mo1656m("firewall_view_model"), ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2 && zMo4095O1), ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2 && zMo4106Y2), ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2), ViewColorStrategyExtensions.m13529j(zMo10118b && zMo4088G2 && zMo4084D2), m4821e(zMo10118b, zMo4088G2, zMo4095O1, zMo4097R5), m4821e(zMo10118b, zMo4088G2, zMo4095O1, zMo4117lb), m4821e(zMo10118b, zMo4088G2, zMo4095O1, zMo4125z4), m4821e(zMo10118b, zMo4088G2, zMo4095O1, zMo4086D9), m4821e(zMo10118b, zMo4088G2, zMo4095O1, zMo4121u5)));
        this.liveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: f */
    public final MutableLiveData<OptionalHolder<Configuration>> m4823f() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: g */
    public final void m4824g() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: i */
    public final void m4825i(boolean enabled) {
        this.singleThread.mo34931d(new d(enabled));
    }

    /* JADX INFO: renamed from: j */
    public final void m4826j(boolean enabled) {
        this.singleThread.mo34931d(new e(enabled));
    }

    /* JADX INFO: renamed from: k */
    public final void m4827k(boolean enabled) {
        this.singleThread.mo34931d(new f(enabled));
    }

    /* JADX INFO: renamed from: l */
    public final void m4828l(boolean enabled) {
        this.singleThread.mo34931d(new g(enabled));
    }
}
