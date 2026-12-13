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

/* JADX INFO: renamed from: I2.C, reason: use source file name */
/* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u00026$B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u0016J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u0016J\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u0016J/\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0*8\u0006¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00104¨\u00067"}, m34209d2 = {"LI2/C;", "LM5/a;", "LH/x;", "firewallManager", "LQ0/a;", "processManager", "LD1/h;", "links", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LH/x;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V", "Le7/E;", "h", "()V", "g", "k", "", "allowed", "n", "(Z)V", "o", IntegerTokenConverter.CONVERTER_KEY, "j", "enabled", "m", "l", "usageAccessProvided", "firewallEnabled", "globalEnabled", "functionEnabled", "Li2/j;", "e", "(ZZZZ)Li2/j;", "b", "LH/x;", "c", "LQ0/a;", DateTokenConverter.CONVERTER_KEY, "LD1/h;", "Landroidx/lifecycle/MutableLiveData;", "LC5/b;", "LI2/C$b;", "Landroidx/lifecycle/MutableLiveData;", "f", "()Landroidx/lifecycle/MutableLiveData;", "liveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallGlobalRuleViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData<OptionalHolder<b>> liveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<b> configurationHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.C$b */
    /* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b \u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b!\u0010\u001bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001e\u0010-R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b)\u0010.\u001a\u0004\b'\u0010/R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b#\u0010/R\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001a\u0010.\u001a\u0004\b+\u0010/R\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b \u0010.\u001a\u0004\b$\u0010/R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b&\u0010/¨\u00060"}, m34209d2 = {"LI2/C$b;", "", "", "usageStatsAccess", "firewallEnabled", "globalFirewallRuleEnabled", "wifiInternetAccessAllowed", "wifiInternetAccessAllowedWhenDeviceScreenTurnedOff", "cellularInternetAccessAllowed", "cellularInternetAccessAllowedWhenDeviceScreenTurnedOff", "roamingInternetState", "firewallProtectionEnabled", "", "privacyUrl", "LX4/a;", "colorStrategy", "Li2/j;", "iconForWifiInternetAccessState", "iconForCellularInternetAccessState", "iconForWifiInternetAccessWhenScreenTurnedOffState", "iconForCellularInternetAccessWhenScreenTurnedOffState", "iconForRoamingInternetState", "<init>", "(ZZZZZZZZZLjava/lang/String;LX4/a;Li2/j;Li2/j;Li2/j;Li2/j;Li2/j;)V", "a", "Z", "n", "()Z", "b", DateTokenConverter.CONVERTER_KEY, "c", "f", "o", "e", "p", "g", "h", "m", IntegerTokenConverter.CONVERTER_KEY, "j", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "k", "LX4/a;", "()LX4/a;", "Li2/j;", "()Li2/j;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean usageStatsAccess;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean firewallEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean globalFirewallRuleEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean wifiInternetAccessAllowed;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean wifiInternetAccessAllowedWhenDeviceScreenTurnedOff;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean cellularInternetAccessAllowed;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean cellularInternetAccessAllowedWhenDeviceScreenTurnedOff;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean roamingInternetState;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean firewallProtectionEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final String privacyUrl;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final FirewallIconsState iconForWifiInternetAccessState;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final FirewallIconsState iconForCellularInternetAccessState;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final FirewallIconsState iconForWifiInternetAccessWhenScreenTurnedOffState;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final FirewallIconsState iconForCellularInternetAccessWhenScreenTurnedOffState;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final FirewallIconsState iconForRoamingInternetState;

        public b(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String privacyUrl, ColorStrategy colorStrategy, FirewallIconsState iconForWifiInternetAccessState, FirewallIconsState iconForCellularInternetAccessState, FirewallIconsState iconForWifiInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForCellularInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForRoamingInternetState) {
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(iconForWifiInternetAccessState, "iconForWifiInternetAccessState");
            Intrinsics3.m34267g(iconForCellularInternetAccessState, "iconForCellularInternetAccessState");
            Intrinsics3.m34267g(iconForWifiInternetAccessWhenScreenTurnedOffState, "iconForWifiInternetAccessWhenScreenTurnedOffState");
            Intrinsics3.m34267g(iconForCellularInternetAccessWhenScreenTurnedOffState, "iconForCellularInternetAccessWhenScreenTurnedOffState");
            Intrinsics3.m34267g(iconForRoamingInternetState, "iconForRoamingInternetState");
            this.usageStatsAccess = z9;
            this.firewallEnabled = z10;
            this.globalFirewallRuleEnabled = z11;
            this.wifiInternetAccessAllowed = z12;
            this.wifiInternetAccessAllowedWhenDeviceScreenTurnedOff = z13;
            this.cellularInternetAccessAllowed = z14;
            this.cellularInternetAccessAllowedWhenDeviceScreenTurnedOff = z15;
            this.roamingInternetState = z16;
            this.firewallProtectionEnabled = z17;
            this.privacyUrl = privacyUrl;
            this.colorStrategy = colorStrategy;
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
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFirewallEnabled() {
            return this.firewallEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFirewallProtectionEnabled() {
            return this.firewallProtectionEnabled;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getGlobalFirewallRuleEnabled() {
            return this.globalFirewallRuleEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final FirewallIconsState getIconForCellularInternetAccessState() {
            return this.iconForCellularInternetAccessState;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final FirewallIconsState getIconForCellularInternetAccessWhenScreenTurnedOffState() {
            return this.iconForCellularInternetAccessWhenScreenTurnedOffState;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final FirewallIconsState getIconForRoamingInternetState() {
            return this.iconForRoamingInternetState;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final FirewallIconsState getIconForWifiInternetAccessState() {
            return this.iconForWifiInternetAccessState;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final FirewallIconsState getIconForWifiInternetAccessWhenScreenTurnedOffState() {
            return this.iconForWifiInternetAccessWhenScreenTurnedOffState;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getRoamingInternetState() {
            return this.roamingInternetState;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getUsageStatsAccess() {
            return this.usageStatsAccess;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getWifiInternetAccessAllowed() {
            return this.wifiInternetAccessAllowed;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getWifiInternetAccessAllowedWhenDeviceScreenTurnedOff() {
            return this.wifiInternetAccessAllowedWhenDeviceScreenTurnedOff;
        }
    }

    /* JADX INFO: renamed from: I2.C$c */
    /* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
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
            FirewallGlobalRuleViewModel.this.m4705h();
        }
    }

    /* JADX INFO: renamed from: I2.C$d */
    /* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3566i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(0);
            this.f3566i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallGlobalRuleViewModel.this.firewallManager.mo4111da(this.f3566i);
            FirewallGlobalRuleViewModel.this.m4705h();
        }
    }

    /* JADX INFO: renamed from: I2.C$e */
    /* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3568i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f3568i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallGlobalRuleViewModel.this.firewallManager.mo4102U5(this.f3568i);
            FirewallGlobalRuleViewModel.this.m4705h();
        }
    }

    /* JADX INFO: renamed from: I2.C$f */
    /* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallGlobalRuleViewModel.this.firewallManager.setEnabled(true);
            FirewallGlobalRuleViewModel.this.m4705h();
        }
    }

    /* JADX INFO: renamed from: I2.C$g */
    /* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3571i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f3571i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallGlobalRuleViewModel.this.firewallManager.mo4113e8(this.f3571i);
            FirewallGlobalRuleViewModel.this.m4705h();
        }
    }

    /* JADX INFO: renamed from: I2.C$h */
    /* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3573i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z9) {
            super(0);
            this.f3573i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallGlobalRuleViewModel.this.firewallManager.mo4094N5(this.f3573i);
            FirewallGlobalRuleViewModel.this.m4705h();
        }
    }

    /* JADX INFO: renamed from: I2.C$i */
    /* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3575i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z9) {
            super(0);
            this.f3575i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallGlobalRuleViewModel.this.firewallManager.mo4105W8(this.f3575i);
            FirewallGlobalRuleViewModel.this.m4705h();
        }
    }

    /* JADX INFO: renamed from: I2.C$j */
    /* JADX INFO: compiled from: FirewallGlobalRuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3577i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z9) {
            super(0);
            this.f3577i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallGlobalRuleViewModel.this.firewallManager.mo4101U3(this.f3577i);
            FirewallGlobalRuleViewModel.this.m4705h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirewallGlobalRuleViewModel(FirewallManager firewallManager, ProcessManager processManager, Links links, EventsManager eventsManager, Threading threading) {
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
        this.singleThread = threading.mo34954b("global_firewall_rules_view_model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m4705h() {
        b bVarM1363a;
        boolean zMo10118b = this.processManager.mo10118b();
        boolean zMo4088G2 = this.firewallManager.mo4088G2();
        boolean zMo4095O1 = this.firewallManager.mo4095O1();
        boolean zMo4097R5 = this.firewallManager.mo4097R5();
        boolean zMo4125z4 = this.firewallManager.mo4125z4();
        boolean zMo4117lb = this.firewallManager.mo4117lb();
        boolean zMo4086D9 = this.firewallManager.mo4086D9();
        boolean zMo4121u5 = this.firewallManager.mo4121u5();
        OptionalHolder<b> value = this.liveData.getValue();
        if (value != null && (bVarM1363a = value.m1363a()) != null && !bVarM1363a.getUsageStatsAccess() && zMo10118b) {
            m7880a(EventName2.FirewallActivated, EventRefererPage.GlobalFirewallRulesScreen);
        }
        OptionalHolder<b> optionalHolder = this.configurationHolder;
        boolean z9 = false;
        boolean z10 = zMo4088G2 && zMo10118b;
        String strMo1656m = this.links.mo1656m("global_firewall_rules_view_model");
        if (zMo10118b && zMo4088G2 && zMo4095O1) {
            z9 = true;
        }
        optionalHolder.m1367e(new b(zMo10118b, z10, zMo4095O1, zMo4097R5, zMo4125z4, zMo4117lb, zMo4086D9, zMo4121u5, zMo4088G2, strMo1656m, ViewColorStrategyExtensions.m13529j(z9), m4706e(zMo10118b, zMo4088G2, zMo4095O1, zMo4097R5), m4706e(zMo10118b, zMo4088G2, zMo4095O1, zMo4117lb), m4706e(zMo10118b, zMo4088G2, zMo4095O1, zMo4125z4), m4706e(zMo10118b, zMo4088G2, zMo4095O1, zMo4086D9), m4706e(zMo10118b, zMo4088G2, zMo4095O1, zMo4121u5)));
        this.liveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: e */
    public final FirewallIconsState m4706e(boolean usageAccessProvided, boolean firewallEnabled, boolean globalEnabled, boolean functionEnabled) {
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

    /* JADX INFO: renamed from: f */
    public final MutableLiveData<OptionalHolder<b>> m4707f() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: g */
    public final void m4708g() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: i */
    public final void m4709i(boolean allowed) {
        this.singleThread.mo34931d(new d(allowed));
    }

    /* JADX INFO: renamed from: j */
    public final void m4710j(boolean allowed) {
        this.singleThread.mo34931d(new e(allowed));
    }

    /* JADX INFO: renamed from: k */
    public final void m4711k() {
        this.singleThread.mo34931d(new f());
    }

    /* JADX INFO: renamed from: l */
    public final void m4712l(boolean enabled) {
        this.singleThread.mo34931d(new g(enabled));
    }

    /* JADX INFO: renamed from: m */
    public final void m4713m(boolean enabled) {
        this.singleThread.mo34931d(new h(enabled));
    }

    /* JADX INFO: renamed from: n */
    public final void m4714n(boolean allowed) {
        this.singleThread.mo34931d(new i(allowed));
    }

    /* JADX INFO: renamed from: o */
    public final void m4715o(boolean allowed) {
        this.singleThread.mo34931d(new j(allowed));
    }
}
