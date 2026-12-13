package p241Y0;

import android.os.Build;
import androidx.core.internal.view.SupportMenu;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.proxy.DefaultFilteringSettings;
import com.adguard.corelibs.proxy.ProxyUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p139N8.StringsJVM;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.MapsJVM;
import p546z1.PortRange;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Y0.e, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsManagerAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00040\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u001a\u0010'\u001a\u00020#8\u0016X\u0096D¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0013\u0010&R\u001a\u0010*\u001a\u00020#8\u0016X\u0096D¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010&R\u001a\u0010,\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b+\u0010\u001eR\u001a\u0010-\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u001a\u0010.\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001a\u00100\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010\u0018\u001a\u0004\b/\u0010\u001aR\u001a\u00101\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u001a\u00103\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b2\u0010\u001eR\u001a\u00107\u001a\u0002048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00105\u001a\u0004\b \u00106R&\u00109\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00108R&\u0010:\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00108¨\u0006;"}, m34209d2 = {"LY0/e;", "LY0/d;", "<init>", "()V", "", "Lz1/o;", "c", "()Ljava/util/List;", "LY0/f$c;", "k", "()LY0/f$c;", "", "", "problematicDevicesMap", "", "o", "(Ljava/util/Map;)Z", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "kotlin.jvm.PlatformType", "a", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "defaultSettings", "", "b", "I", "g", "()I", "defaultProxyPort", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "defaultRemovedHtmlLogEnabled", DateTokenConverter.CONVERTER_KEY, "h", "defaultScriptletsDebuggingEnabled", "", "e", "J", "()J", "defaultVpnRevocationRecoveryRescheduleDelay", "f", "j", "defaultVpnRevocationRecoveryDelay", "l", "defaultIPv6FilteringEnabled", "defaultTcpKeepAliveProbes", "defaultTcpKeepAliveIdleTimeSeconds", "m", "defaultTcpKeepAliveTimeoutSeconds", "defaultReconfigureAutoProxyOnNetworkChange", "n", "defaultLastTimeProtectionEnabled", "Lcom/adguard/android/storage/RoutingMode;", "Lcom/adguard/android/storage/RoutingMode;", "()Lcom/adguard/android/storage/RoutingMode;", "defaultRoutingMode", "Ljava/util/Map;", "problematicForExcludedRoutesFujitsuModels", "extremelyProblematicForExcludedRoutesFujitsuModels", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtectionSettingsManagerAssistantImpl implements ProtectionSettingsManagerAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DefaultFilteringSettings defaultSettings;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int defaultProxyPort;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean defaultRemovedHtmlLogEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean defaultScriptletsDebuggingEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long defaultVpnRevocationRecoveryRescheduleDelay;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long defaultVpnRevocationRecoveryDelay;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean defaultIPv6FilteringEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean defaultTcpKeepAliveProbes;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int defaultTcpKeepAliveIdleTimeSeconds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int defaultTcpKeepAliveTimeoutSeconds;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean defaultReconfigureAutoProxyOnNetworkChange;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final boolean defaultLastTimeProtectionEnabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final RoutingMode defaultRoutingMode;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Map<String, List<String>> problematicForExcludedRoutesFujitsuModels;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Map<String, List<String>> extremelyProblematicForExcludedRoutesFujitsuModels;

    public ProtectionSettingsManagerAssistantImpl() {
        DefaultFilteringSettings defaultFilteringSettings = ProxyUtils.getDefaultFilteringSettings();
        this.defaultSettings = defaultFilteringSettings;
        this.defaultProxyPort = 8080;
        this.defaultVpnRevocationRecoveryRescheduleDelay = 5000L;
        this.defaultVpnRevocationRecoveryDelay = 5000L;
        this.defaultIPv6FilteringEnabled = true;
        this.defaultTcpKeepAliveProbes = defaultFilteringSettings.isKeepAliveEnabled();
        this.defaultTcpKeepAliveIdleTimeSeconds = defaultFilteringSettings.getKeepAliveIntervalSecs();
        this.defaultTcpKeepAliveTimeoutSeconds = defaultFilteringSettings.getKeepAliveTimeoutSecs();
        this.defaultRoutingMode = RoutingMode.LocalVpn;
        this.problematicForExcludedRoutesFujitsuModels = MapsJVM.m28275e(Tuples3.m27680a("fujitsu", Collections4.m28627p("F-01J", "F-01K", "F-01L", "F-02H", "F-03H", "F-03K", "F-04H", "F-04K")));
        this.extremelyProblematicForExcludedRoutesFujitsuModels = MapsJVM.m28275e(Tuples3.m27680a("fujitsu", Collections4.m28627p("F-02K", "F-05J")));
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getDefaultVpnRevocationRecoveryRescheduleDelay() {
        return this.defaultVpnRevocationRecoveryRescheduleDelay;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getDefaultTcpKeepAliveIdleTimeSeconds() {
        return this.defaultTcpKeepAliveIdleTimeSeconds;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: c */
    public List<PortRange> mo13743c() {
        return Collections4.m28627p(new PortRange(80, 5221), new PortRange(5299, SupportMenu.USER_MASK));
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: d, reason: from getter */
    public RoutingMode getDefaultRoutingMode() {
        return this.defaultRoutingMode;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getDefaultReconfigureAutoProxyOnNetworkChange() {
        return this.defaultReconfigureAutoProxyOnNetworkChange;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getDefaultTcpKeepAliveProbes() {
        return this.defaultTcpKeepAliveProbes;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getDefaultProxyPort() {
        return this.defaultProxyPort;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getDefaultScriptletsDebuggingEnabled() {
        return this.defaultScriptletsDebuggingEnabled;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getDefaultRemovedHtmlLogEnabled() {
        return this.defaultRemovedHtmlLogEnabled;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: j, reason: from getter */
    public long getDefaultVpnRevocationRecoveryDelay() {
        return this.defaultVpnRevocationRecoveryDelay;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: k */
    public ProtectionSettingsManagerImpl.c mo13751k() {
        if (m13755o(this.extremelyProblematicForExcludedRoutesFujitsuModels)) {
            return ProtectionSettingsManagerImpl.c.ExtremelyProblematic;
        }
        return m13755o(this.problematicForExcludedRoutesFujitsuModels) ? ProtectionSettingsManagerImpl.c.Problematic : ProtectionSettingsManagerImpl.c.Default;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: l, reason: from getter */
    public boolean getDefaultIPv6FilteringEnabled() {
        return this.defaultIPv6FilteringEnabled;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: m, reason: from getter */
    public int getDefaultTcpKeepAliveTimeoutSeconds() {
        return this.defaultTcpKeepAliveTimeoutSeconds;
    }

    @Override // p241Y0.ProtectionSettingsManagerAssistant
    /* JADX INFO: renamed from: n, reason: from getter */
    public boolean getDefaultLastTimeProtectionEnabled() {
        return this.defaultLastTimeProtectionEnabled;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m13755o(Map<String, ? extends List<String>> problematicDevicesMap) {
        for (Map.Entry<String, ? extends List<String>> entry : problematicDevicesMap.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (StringsJVM.m8996x(Build.MANUFACTURER, key, true)) {
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    if (StringsJVM.m8996x(Build.MODEL, it.next(), true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
