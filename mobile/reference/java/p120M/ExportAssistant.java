package p120M;

import android.net.Uri;
import p110L.DataToImpEx;
import p170R.AutomationSettingsImpexParamsProvider;
import p180S.ConflictCaseImpexParamsProvider;
import p190T.DnsSettingsImpexParamsProvider;
import p200U.ExtensionsSettingsImpexParamsProvider;
import p210V.FilteringSettingsImpexParamsProvider;
import p220W.FilteringLogImpexParamsProvider;
import p230X.FirewallSettingsImpexParamsProvider;
import p240Y.HttpsFilteringSettingsImpexParamsProvider;
import p250Z.IntegrationSettingsImpexParamsProvider;
import p261a0.LocalizationSettingsImpexParamsProvider;
import p276b0.OutboundProxySettingsImpexParamsProvider;
import p287c0.PlusSettingsImpexParamsProvider;
import p305d0.PrivateBrowserImpexParamsProvider;
import p316e0.ProtectionSettingsImpexParamsProvider;
import p327f0.SamsungPaySettingsImpexParamsProvider;
import p338g0.SettingsImpexParamsProvider;
import p349h0.UiSettingsImpexParamsProvider;
import p360i0.VpnSettingsImpexParamsProvider;
import p371j0.ExportState;
import p382k0.TimelineTerminal;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: M.c, reason: use source file name */
/* JADX INFO: compiled from: ExportAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u009f\u0001\u0010/\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H&¢\u0006\u0004\b/\u00100¨\u00061"}, m34209d2 = {"LM/c;", "", "Landroid/net/Uri;", "uri", "Lk0/b;", "terminal", "LL/d;", "dataToExport", "Lj0/c;", "a", "(Landroid/net/Uri;Lk0/b;LL/d;)Lj0/c;", "Lg0/c;", "settingsImpexParamsProvider", "Lc0/c;", "plusSettingsImpexParamsProvider", "LR/c;", "automationSettingsImpexParamsProvider", "LS/b;", "conflictCaseImpexParamsProvider", "LX/c;", "firewallSettingsImpexParamsProvider", "LY/c;", "httpsFilteringSettingsImpexParamsProvider", "LZ/c;", "integrationSettingsImpexParamsProvider", "La0/c;", "localizationSettingsImpexParamsProvider", "Lb0/c;", "outboundProxySettingsImpexParamsProvider", "Le0/c;", "protectionSettingsImpexParamsProvider", "Lf0/c;", "samsungPaySettingsImpexParamsProvider", "LU/e;", "extensionsSettingsImpexParamsProvider", "LV/e;", "filteringSettingsImpexParamsProvider", "LT/e;", "dnsSettingsImpexParamsProvider", "Lh0/c;", "uiSettingsImpexParamsProvider", "Li0/c;", "vpnSettingsImpexParamsProvider", "Ld0/b;", "privateBrowserImpexParamsProvider", "LW/c;", "filteringLogImpexParamsProvider", "b", "(Lg0/c;Lc0/c;LR/c;LS/b;LX/c;LY/c;LZ/c;La0/c;Lb0/c;Le0/c;Lf0/c;LU/e;LV/e;LT/e;Lh0/c;Li0/c;Ld0/b;LW/c;)LL/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ExportAssistant {
    /* JADX INFO: renamed from: a */
    ExportState mo7761a(Uri uri, TimelineTerminal terminal, DataToImpEx dataToExport);

    /* JADX INFO: renamed from: b */
    DataToImpEx mo7762b(SettingsImpexParamsProvider settingsImpexParamsProvider, PlusSettingsImpexParamsProvider plusSettingsImpexParamsProvider, AutomationSettingsImpexParamsProvider automationSettingsImpexParamsProvider, ConflictCaseImpexParamsProvider conflictCaseImpexParamsProvider, FirewallSettingsImpexParamsProvider firewallSettingsImpexParamsProvider, HttpsFilteringSettingsImpexParamsProvider httpsFilteringSettingsImpexParamsProvider, IntegrationSettingsImpexParamsProvider integrationSettingsImpexParamsProvider, LocalizationSettingsImpexParamsProvider localizationSettingsImpexParamsProvider, OutboundProxySettingsImpexParamsProvider outboundProxySettingsImpexParamsProvider, ProtectionSettingsImpexParamsProvider protectionSettingsImpexParamsProvider, SamsungPaySettingsImpexParamsProvider samsungPaySettingsImpexParamsProvider, ExtensionsSettingsImpexParamsProvider extensionsSettingsImpexParamsProvider, FilteringSettingsImpexParamsProvider filteringSettingsImpexParamsProvider, DnsSettingsImpexParamsProvider dnsSettingsImpexParamsProvider, UiSettingsImpexParamsProvider uiSettingsImpexParamsProvider, VpnSettingsImpexParamsProvider vpnSettingsImpexParamsProvider, PrivateBrowserImpexParamsProvider privateBrowserImpexParamsProvider, FilteringLogImpexParamsProvider filteringLogImpexParamsProvider);
}
