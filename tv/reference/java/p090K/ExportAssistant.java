package p090K;

import android.net.Uri;
import p081J.DataToImpEx;
import p117N.AutomationSettingsImpexParamsProvider;
import p126O.ConflictCaseImpexParamsProvider;
import p135P.DnsSettingsImpexParamsProvider;
import p144Q.ExtensionsSettingsImpexParamsProvider;
import p153R.FilteringSettingsImpexParamsProvider;
import p162S.FilteringLogImpexParamsProvider;
import p171T.FirewallSettingsImpexParamsProvider;
import p180U.HttpsFilteringSettingsImpexParamsProvider;
import p189V.IntegrationSettingsImpexParamsProvider;
import p198W.LocalizationSettingsImpexParamsProvider;
import p207X.OutboundProxySettingsImpexParamsProvider;
import p216Y.PlusSettingsImpexParamsProvider;
import p225Z.PrivateBrowserImpexParamsProvider;
import p235a0.ProtectionSettingsImpexParamsProvider;
import p249b0.SamsungPaySettingsImpexParamsProvider;
import p259c0.SettingsImpexParamsProvider;
import p280d0.UiSettingsImpexParamsProvider;
import p290e0.VpnSettingsImpexParamsProvider;
import p300f0.ExportState;
import p310g0.TimelineTerminal;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: K.c, reason: use source file name */
/* JADX INFO: compiled from: ExportAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u009f\u0001\u0010/\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H&¢\u0006\u0004\b/\u00100¨\u00061"}, m19802d2 = {"LK/c;", "", "Landroid/net/Uri;", "uri", "Lg0/b;", "terminal", "LJ/c;", "dataToExport", "Lf0/b;", "b", "(Landroid/net/Uri;Lg0/b;LJ/c;)Lf0/b;", "Lc0/b;", "settingsImpexParamsProvider", "LY/b;", "plusSettingsImpexParamsProvider", "LN/b;", "automationSettingsImpexParamsProvider", "LO/a;", "conflictCaseImpexParamsProvider", "LT/b;", "firewallSettingsImpexParamsProvider", "LU/b;", "httpsFilteringSettingsImpexParamsProvider", "LV/b;", "integrationSettingsImpexParamsProvider", "LW/b;", "localizationSettingsImpexParamsProvider", "LX/b;", "outboundProxySettingsImpexParamsProvider", "La0/b;", "protectionSettingsImpexParamsProvider", "Lb0/b;", "samsungPaySettingsImpexParamsProvider", "LQ/d;", "extensionsSettingsImpexParamsProvider", "LR/d;", "filteringSettingsImpexParamsProvider", "LP/d;", "dnsSettingsImpexParamsProvider", "Ld0/b;", "uiSettingsImpexParamsProvider", "Le0/b;", "vpnSettingsImpexParamsProvider", "LZ/a;", "privateBrowserImpexParamsProvider", "LS/c;", "filteringLogImpexParamsProvider", "a", "(Lc0/b;LY/b;LN/b;LO/a;LT/b;LU/b;LV/b;LW/b;LX/b;La0/b;Lb0/b;LQ/d;LR/d;LP/d;Ld0/b;Le0/b;LZ/a;LS/c;)LJ/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ExportAssistant {
    /* JADX INFO: renamed from: a */
    DataToImpEx mo3206a(SettingsImpexParamsProvider settingsImpexParamsProvider, PlusSettingsImpexParamsProvider plusSettingsImpexParamsProvider, AutomationSettingsImpexParamsProvider automationSettingsImpexParamsProvider, ConflictCaseImpexParamsProvider conflictCaseImpexParamsProvider, FirewallSettingsImpexParamsProvider firewallSettingsImpexParamsProvider, HttpsFilteringSettingsImpexParamsProvider httpsFilteringSettingsImpexParamsProvider, IntegrationSettingsImpexParamsProvider integrationSettingsImpexParamsProvider, LocalizationSettingsImpexParamsProvider localizationSettingsImpexParamsProvider, OutboundProxySettingsImpexParamsProvider outboundProxySettingsImpexParamsProvider, ProtectionSettingsImpexParamsProvider protectionSettingsImpexParamsProvider, SamsungPaySettingsImpexParamsProvider samsungPaySettingsImpexParamsProvider, ExtensionsSettingsImpexParamsProvider extensionsSettingsImpexParamsProvider, FilteringSettingsImpexParamsProvider filteringSettingsImpexParamsProvider, DnsSettingsImpexParamsProvider dnsSettingsImpexParamsProvider, UiSettingsImpexParamsProvider uiSettingsImpexParamsProvider, VpnSettingsImpexParamsProvider vpnSettingsImpexParamsProvider, PrivateBrowserImpexParamsProvider privateBrowserImpexParamsProvider, FilteringLogImpexParamsProvider filteringLogImpexParamsProvider);

    /* JADX INFO: renamed from: b */
    ExportState mo3207b(Uri uri, TimelineTerminal terminal, DataToImpEx dataToExport);
}
