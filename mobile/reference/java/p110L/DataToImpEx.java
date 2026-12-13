package p110L;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p170R.AutomationSettingsImpExData;
import p180S.ConflictCaseSettingsImpExData;
import p190T.DnsSettingsImpExData;
import p200U.ExtensionsSettingsImpExData;
import p210V.FilteringSettingsImpExData;
import p220W.FilteringLogImpExData;
import p230X.FirewallSettingsImpExData;
import p240Y.HttpsFilteringSettingsImpExData;
import p250Z.IntegrationSettingsImpExData;
import p261a0.LocalizationSettingsImpExData;
import p276b0.OutboundProxySettingsImpExData;
import p287c0.PlusSettingsImpExData;
import p305d0.PrivateBrowserSettingsImpExData;
import p316e0.ProtectionSettingsImpExData;
import p327f0.SamsungPaySettingsImpExData;
import p338g0.SettingsImpExData;
import p349h0.UiSettingsImpExData;
import p360i0.VpnSettingsImpExData;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L.d, reason: use source file name */
/* JADX INFO: compiled from: DataToImpEx.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00101\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010?\u001a\u00020:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010;\u001a\u0004\b\u001d\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010N\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\b3\u0010K\"\u0004\bL\u0010MR\"\u0010U\u001a\u00020O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010\\\u001a\u00020V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\b\r\u0010Y\"\u0004\bZ\u0010[R\"\u0010c\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b\u0005\u0010`\"\u0004\ba\u0010bR\"\u0010i\u001a\u00020d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010e\u001a\u0004\bW\u0010f\"\u0004\bg\u0010hR\"\u0010o\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010k\u001a\u0004\bA\u0010l\"\u0004\bm\u0010nR\"\u0010u\u001a\u00020p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010q\u001a\u0004\bI\u0010r\"\u0004\bs\u0010tR\"\u0010{\u001a\u00020v8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010w\u001a\u0004\b^\u0010x\"\u0004\by\u0010zR$\u0010\u0081\u0001\u001a\u00020|8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bC\u0010}\u001a\u0004\b$\u0010~\"\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0082\u0001"}, m34209d2 = {"LL/d;", "", "<init>", "()V", "Lg0/a;", "a", "Lg0/a;", "p", "()Lg0/a;", "H", "(Lg0/a;)V", "settings", "Lh0/a;", "b", "Lh0/a;", "q", "()Lh0/a;", "I", "(Lh0/a;)V", "uiSettings", "LV/c;", "c", "LV/c;", "f", "()LV/c;", "x", "(LV/c;)V", "filteringSettings", "LT/c;", DateTokenConverter.CONVERTER_KEY, "LT/c;", "()LT/c;", "u", "(LT/c;)V", "dnsSettings", "LY/a;", "e", "LY/a;", "h", "()LY/a;", "z", "(LY/a;)V", "httpsFilteringSettings", "Lb0/a;", "Lb0/a;", "k", "()Lb0/a;", "C", "(Lb0/a;)V", "outboundProxySettings", "Le0/a;", "g", "Le0/a;", "n", "()Le0/a;", "F", "(Le0/a;)V", "protectionSettings", "LU/c;", "LU/c;", "()LU/c;", "v", "(LU/c;)V", "extensionsSettings", "Li0/a;", IntegerTokenConverter.CONVERTER_KEY, "Li0/a;", "r", "()Li0/a;", "J", "(Li0/a;)V", "vpnServiceSettings", "LX/a;", "j", "LX/a;", "()LX/a;", "y", "(LX/a;)V", "firewallSettings", "Lf0/a;", "Lf0/a;", "o", "()Lf0/a;", "G", "(Lf0/a;)V", "samsungPaySettings", "LS/c;", "l", "LS/c;", "()LS/c;", "t", "(LS/c;)V", "conflictCaseSettings", "LR/a;", "m", "LR/a;", "()LR/a;", "s", "(LR/a;)V", "automationSettings", "Lc0/a;", "Lc0/a;", "()Lc0/a;", "D", "(Lc0/a;)V", "plusSettings", "LZ/a;", "LZ/a;", "()LZ/a;", "A", "(LZ/a;)V", "integrationSettings", "La0/a;", "La0/a;", "()La0/a;", "B", "(La0/a;)V", "localizationsSettings", "Ld0/c;", "Ld0/c;", "()Ld0/c;", "E", "(Ld0/c;)V", "privateBrowserSettings", "LW/a;", "LW/a;", "()LW/a;", "w", "(LW/a;)V", "filteringLogSettings", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DataToImpEx {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public SettingsImpExData settings = SettingsImpExData.INSTANCE.m28795c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public UiSettingsImpExData uiSettings = UiSettingsImpExData.INSTANCE.m29456a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FilteringSettingsImpExData filteringSettings = FilteringSettingsImpExData.INSTANCE.m12076c();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DnsSettingsImpExData dnsSettings = DnsSettingsImpExData.INSTANCE.m11164a();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public HttpsFilteringSettingsImpExData httpsFilteringSettings = HttpsFilteringSettingsImpExData.INSTANCE.m13654c();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public OutboundProxySettingsImpExData outboundProxySettings = OutboundProxySettingsImpExData.INSTANCE.m15237c();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ProtectionSettingsImpExData protectionSettings = ProtectionSettingsImpExData.INSTANCE.m27570c();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ExtensionsSettingsImpExData extensionsSettings = ExtensionsSettingsImpExData.INSTANCE.m11716c();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public VpnSettingsImpExData vpnServiceSettings = VpnSettingsImpExData.INSTANCE.m29714c();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FirewallSettingsImpExData firewallSettings = FirewallSettingsImpExData.INSTANCE.m13392c();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public SamsungPaySettingsImpExData samsungPaySettings = SamsungPaySettingsImpExData.INSTANCE.m27789c();

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ConflictCaseSettingsImpExData conflictCaseSettings = ConflictCaseSettingsImpExData.INSTANCE.m10548c();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public AutomationSettingsImpExData automationSettings = AutomationSettingsImpExData.INSTANCE.m10261c();

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public PlusSettingsImpExData plusSettings = PlusSettingsImpExData.INSTANCE.m16016c();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public IntegrationSettingsImpExData integrationSettings = IntegrationSettingsImpExData.INSTANCE.m13947c();

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public LocalizationSettingsImpExData localizationsSettings = LocalizationSettingsImpExData.INSTANCE.m14233c();

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public PrivateBrowserSettingsImpExData privateBrowserSettings = PrivateBrowserSettingsImpExData.INSTANCE.m26333c();

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public FilteringLogImpExData filteringLogSettings = new FilteringLogImpExData();

    /* JADX INFO: renamed from: A */
    public final void m7280A(IntegrationSettingsImpExData integrationSettingsImpExData) {
        Intrinsics3.m34267g(integrationSettingsImpExData, "<set-?>");
        this.integrationSettings = integrationSettingsImpExData;
    }

    /* JADX INFO: renamed from: B */
    public final void m7281B(LocalizationSettingsImpExData localizationSettingsImpExData) {
        Intrinsics3.m34267g(localizationSettingsImpExData, "<set-?>");
        this.localizationsSettings = localizationSettingsImpExData;
    }

    /* JADX INFO: renamed from: C */
    public final void m7282C(OutboundProxySettingsImpExData outboundProxySettingsImpExData) {
        Intrinsics3.m34267g(outboundProxySettingsImpExData, "<set-?>");
        this.outboundProxySettings = outboundProxySettingsImpExData;
    }

    /* JADX INFO: renamed from: D */
    public final void m7283D(PlusSettingsImpExData plusSettingsImpExData) {
        Intrinsics3.m34267g(plusSettingsImpExData, "<set-?>");
        this.plusSettings = plusSettingsImpExData;
    }

    /* JADX INFO: renamed from: E */
    public final void m7284E(PrivateBrowserSettingsImpExData privateBrowserSettingsImpExData) {
        Intrinsics3.m34267g(privateBrowserSettingsImpExData, "<set-?>");
        this.privateBrowserSettings = privateBrowserSettingsImpExData;
    }

    /* JADX INFO: renamed from: F */
    public final void m7285F(ProtectionSettingsImpExData protectionSettingsImpExData) {
        Intrinsics3.m34267g(protectionSettingsImpExData, "<set-?>");
        this.protectionSettings = protectionSettingsImpExData;
    }

    /* JADX INFO: renamed from: G */
    public final void m7286G(SamsungPaySettingsImpExData samsungPaySettingsImpExData) {
        Intrinsics3.m34267g(samsungPaySettingsImpExData, "<set-?>");
        this.samsungPaySettings = samsungPaySettingsImpExData;
    }

    /* JADX INFO: renamed from: H */
    public final void m7287H(SettingsImpExData settingsImpExData) {
        Intrinsics3.m34267g(settingsImpExData, "<set-?>");
        this.settings = settingsImpExData;
    }

    /* JADX INFO: renamed from: I */
    public final void m7288I(UiSettingsImpExData uiSettingsImpExData) {
        Intrinsics3.m34267g(uiSettingsImpExData, "<set-?>");
        this.uiSettings = uiSettingsImpExData;
    }

    /* JADX INFO: renamed from: J */
    public final void m7289J(VpnSettingsImpExData vpnSettingsImpExData) {
        Intrinsics3.m34267g(vpnSettingsImpExData, "<set-?>");
        this.vpnServiceSettings = vpnSettingsImpExData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AutomationSettingsImpExData getAutomationSettings() {
        return this.automationSettings;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ConflictCaseSettingsImpExData getConflictCaseSettings() {
        return this.conflictCaseSettings;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DnsSettingsImpExData getDnsSettings() {
        return this.dnsSettings;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ExtensionsSettingsImpExData getExtensionsSettings() {
        return this.extensionsSettings;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final FilteringLogImpExData getFilteringLogSettings() {
        return this.filteringLogSettings;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final FilteringSettingsImpExData getFilteringSettings() {
        return this.filteringSettings;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final FirewallSettingsImpExData getFirewallSettings() {
        return this.firewallSettings;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final HttpsFilteringSettingsImpExData getHttpsFilteringSettings() {
        return this.httpsFilteringSettings;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final IntegrationSettingsImpExData getIntegrationSettings() {
        return this.integrationSettings;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final LocalizationSettingsImpExData getLocalizationsSettings() {
        return this.localizationsSettings;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final OutboundProxySettingsImpExData getOutboundProxySettings() {
        return this.outboundProxySettings;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final PlusSettingsImpExData getPlusSettings() {
        return this.plusSettings;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final PrivateBrowserSettingsImpExData getPrivateBrowserSettings() {
        return this.privateBrowserSettings;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final ProtectionSettingsImpExData getProtectionSettings() {
        return this.protectionSettings;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final SamsungPaySettingsImpExData getSamsungPaySettings() {
        return this.samsungPaySettings;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final SettingsImpExData getSettings() {
        return this.settings;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final UiSettingsImpExData getUiSettings() {
        return this.uiSettings;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final VpnSettingsImpExData getVpnServiceSettings() {
        return this.vpnServiceSettings;
    }

    /* JADX INFO: renamed from: s */
    public final void m7308s(AutomationSettingsImpExData automationSettingsImpExData) {
        Intrinsics3.m34267g(automationSettingsImpExData, "<set-?>");
        this.automationSettings = automationSettingsImpExData;
    }

    /* JADX INFO: renamed from: t */
    public final void m7309t(ConflictCaseSettingsImpExData conflictCaseSettingsImpExData) {
        Intrinsics3.m34267g(conflictCaseSettingsImpExData, "<set-?>");
        this.conflictCaseSettings = conflictCaseSettingsImpExData;
    }

    /* JADX INFO: renamed from: u */
    public final void m7310u(DnsSettingsImpExData dnsSettingsImpExData) {
        Intrinsics3.m34267g(dnsSettingsImpExData, "<set-?>");
        this.dnsSettings = dnsSettingsImpExData;
    }

    /* JADX INFO: renamed from: v */
    public final void m7311v(ExtensionsSettingsImpExData extensionsSettingsImpExData) {
        Intrinsics3.m34267g(extensionsSettingsImpExData, "<set-?>");
        this.extensionsSettings = extensionsSettingsImpExData;
    }

    /* JADX INFO: renamed from: w */
    public final void m7312w(FilteringLogImpExData filteringLogImpExData) {
        Intrinsics3.m34267g(filteringLogImpExData, "<set-?>");
        this.filteringLogSettings = filteringLogImpExData;
    }

    /* JADX INFO: renamed from: x */
    public final void m7313x(FilteringSettingsImpExData filteringSettingsImpExData) {
        Intrinsics3.m34267g(filteringSettingsImpExData, "<set-?>");
        this.filteringSettings = filteringSettingsImpExData;
    }

    /* JADX INFO: renamed from: y */
    public final void m7314y(FirewallSettingsImpExData firewallSettingsImpExData) {
        Intrinsics3.m34267g(firewallSettingsImpExData, "<set-?>");
        this.firewallSettings = firewallSettingsImpExData;
    }

    /* JADX INFO: renamed from: z */
    public final void m7315z(HttpsFilteringSettingsImpExData httpsFilteringSettingsImpExData) {
        Intrinsics3.m34267g(httpsFilteringSettingsImpExData, "<set-?>");
        this.httpsFilteringSettings = httpsFilteringSettingsImpExData;
    }
}
