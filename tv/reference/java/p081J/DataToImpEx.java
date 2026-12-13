package p081J;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p117N.AutomationSettingsImpExData;
import p126O.ConflictCaseSettingsImpExData;
import p135P.DnsSettingsImpExData;
import p144Q.ExtensionsSettingsImpExData;
import p153R.FilteringSettingsImpExData;
import p162S.FilteringLogImpExData;
import p171T.FirewallSettingsImpExData;
import p180U.HttpsFilteringSettingsImpExData;
import p189V.IntegrationSettingsImpExData;
import p198W.LocalizationSettingsImpExData;
import p207X.OutboundProxySettingsImpExData;
import p216Y.PlusSettingsImpExData;
import p225Z.PrivateBrowserSettingsImpExData;
import p235a0.ProtectionSettingsImpExData;
import p249b0.SamsungPaySettingsImpExData;
import p259c0.SettingsImpExData;
import p280d0.UiSettingsImpExData;
import p290e0.VpnSettingsImpExData;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J.c, reason: use source file name */
/* JADX INFO: compiled from: DataToImpEx.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00101\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010?\u001a\u00020:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010;\u001a\u0004\b\u001d\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010N\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\b3\u0010K\"\u0004\bL\u0010MR\"\u0010U\u001a\u00020O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010\\\u001a\u00020V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\b\r\u0010Y\"\u0004\bZ\u0010[R\"\u0010c\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b\u0005\u0010`\"\u0004\ba\u0010bR\"\u0010i\u001a\u00020d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010e\u001a\u0004\bW\u0010f\"\u0004\bg\u0010hR\"\u0010o\u001a\u00020j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010k\u001a\u0004\bA\u0010l\"\u0004\bm\u0010nR\"\u0010u\u001a\u00020p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010q\u001a\u0004\bI\u0010r\"\u0004\bs\u0010tR\"\u0010{\u001a\u00020v8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010w\u001a\u0004\b^\u0010x\"\u0004\by\u0010zR$\u0010\u0081\u0001\u001a\u00020|8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bC\u0010}\u001a\u0004\b$\u0010~\"\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0082\u0001"}, m19802d2 = {"LJ/c;", "", "<init>", "()V", "Lc0/a;", "a", "Lc0/a;", "p", "()Lc0/a;", "H", "(Lc0/a;)V", "settings", "Ld0/a;", "b", "Ld0/a;", "q", "()Ld0/a;", "I", "(Ld0/a;)V", "uiSettings", "LR/c;", "c", "LR/c;", "f", "()LR/c;", "x", "(LR/c;)V", "filteringSettings", "LP/c;", DateTokenConverter.CONVERTER_KEY, "LP/c;", "()LP/c;", "u", "(LP/c;)V", "dnsSettings", "LU/a;", "e", "LU/a;", "h", "()LU/a;", "z", "(LU/a;)V", "httpsFilteringSettings", "LX/a;", "LX/a;", "k", "()LX/a;", "C", "(LX/a;)V", "outboundProxySettings", "La0/a;", "g", "La0/a;", "n", "()La0/a;", "F", "(La0/a;)V", "protectionSettings", "LQ/c;", "LQ/c;", "()LQ/c;", "v", "(LQ/c;)V", "extensionsSettings", "Le0/a;", IntegerTokenConverter.CONVERTER_KEY, "Le0/a;", "r", "()Le0/a;", "J", "(Le0/a;)V", "vpnServiceSettings", "LT/a;", "j", "LT/a;", "()LT/a;", "y", "(LT/a;)V", "firewallSettings", "Lb0/a;", "Lb0/a;", "o", "()Lb0/a;", "G", "(Lb0/a;)V", "samsungPaySettings", "LO/b;", "l", "LO/b;", "()LO/b;", "t", "(LO/b;)V", "conflictCaseSettings", "LN/a;", "m", "LN/a;", "()LN/a;", "s", "(LN/a;)V", "automationSettings", "LY/a;", "LY/a;", "()LY/a;", "D", "(LY/a;)V", "plusSettings", "LV/a;", "LV/a;", "()LV/a;", "A", "(LV/a;)V", "integrationSettings", "LW/a;", "LW/a;", "()LW/a;", "B", "(LW/a;)V", "localizationsSettings", "LZ/b;", "LZ/b;", "()LZ/b;", "E", "(LZ/b;)V", "privateBrowserSettings", "LS/a;", "LS/a;", "()LS/a;", "w", "(LS/a;)V", "filteringLogSettings", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DataToImpEx {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public SettingsImpExData settings = SettingsImpExData.INSTANCE.m10126c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public UiSettingsImpExData uiSettings = UiSettingsImpExData.INSTANCE.m14270a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FilteringSettingsImpExData filteringSettings = FilteringSettingsImpExData.INSTANCE.m5685c();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DnsSettingsImpExData dnsSettings = DnsSettingsImpExData.INSTANCE.m5035a();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public HttpsFilteringSettingsImpExData httpsFilteringSettings = HttpsFilteringSettingsImpExData.INSTANCE.m6407c();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public OutboundProxySettingsImpExData outboundProxySettings = OutboundProxySettingsImpExData.INSTANCE.m7453c();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ProtectionSettingsImpExData protectionSettings = ProtectionSettingsImpExData.INSTANCE.m8680c();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ExtensionsSettingsImpExData extensionsSettings = ExtensionsSettingsImpExData.INSTANCE.m5314c();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public VpnSettingsImpExData vpnServiceSettings = VpnSettingsImpExData.INSTANCE.m14448c();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FirewallSettingsImpExData firewallSettings = FirewallSettingsImpExData.INSTANCE.m6211c();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public SamsungPaySettingsImpExData samsungPaySettings = SamsungPaySettingsImpExData.INSTANCE.m9582c();

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ConflictCaseSettingsImpExData conflictCaseSettings = ConflictCaseSettingsImpExData.INSTANCE.m4697c();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public AutomationSettingsImpExData automationSettings = AutomationSettingsImpExData.INSTANCE.m4266c();

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public PlusSettingsImpExData plusSettings = PlusSettingsImpExData.INSTANCE.m8097c();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public IntegrationSettingsImpExData integrationSettings = IntegrationSettingsImpExData.INSTANCE.m6940c();

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public LocalizationSettingsImpExData localizationsSettings = LocalizationSettingsImpExData.INSTANCE.m7226c();

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public PrivateBrowserSettingsImpExData privateBrowserSettings = PrivateBrowserSettingsImpExData.INSTANCE.m8315c();

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public FilteringLogImpExData filteringLogSettings = new FilteringLogImpExData();

    /* JADX INFO: renamed from: A */
    public final void m2839A(IntegrationSettingsImpExData integrationSettingsImpExData) {
        Intrinsics.m19859f(integrationSettingsImpExData, "<set-?>");
        this.integrationSettings = integrationSettingsImpExData;
    }

    /* JADX INFO: renamed from: B */
    public final void m2840B(LocalizationSettingsImpExData localizationSettingsImpExData) {
        Intrinsics.m19859f(localizationSettingsImpExData, "<set-?>");
        this.localizationsSettings = localizationSettingsImpExData;
    }

    /* JADX INFO: renamed from: C */
    public final void m2841C(OutboundProxySettingsImpExData outboundProxySettingsImpExData) {
        Intrinsics.m19859f(outboundProxySettingsImpExData, "<set-?>");
        this.outboundProxySettings = outboundProxySettingsImpExData;
    }

    /* JADX INFO: renamed from: D */
    public final void m2842D(PlusSettingsImpExData plusSettingsImpExData) {
        Intrinsics.m19859f(plusSettingsImpExData, "<set-?>");
        this.plusSettings = plusSettingsImpExData;
    }

    /* JADX INFO: renamed from: E */
    public final void m2843E(PrivateBrowserSettingsImpExData privateBrowserSettingsImpExData) {
        Intrinsics.m19859f(privateBrowserSettingsImpExData, "<set-?>");
        this.privateBrowserSettings = privateBrowserSettingsImpExData;
    }

    /* JADX INFO: renamed from: F */
    public final void m2844F(ProtectionSettingsImpExData protectionSettingsImpExData) {
        Intrinsics.m19859f(protectionSettingsImpExData, "<set-?>");
        this.protectionSettings = protectionSettingsImpExData;
    }

    /* JADX INFO: renamed from: G */
    public final void m2845G(SamsungPaySettingsImpExData samsungPaySettingsImpExData) {
        Intrinsics.m19859f(samsungPaySettingsImpExData, "<set-?>");
        this.samsungPaySettings = samsungPaySettingsImpExData;
    }

    /* JADX INFO: renamed from: H */
    public final void m2846H(SettingsImpExData settingsImpExData) {
        Intrinsics.m19859f(settingsImpExData, "<set-?>");
        this.settings = settingsImpExData;
    }

    /* JADX INFO: renamed from: I */
    public final void m2847I(UiSettingsImpExData uiSettingsImpExData) {
        Intrinsics.m19859f(uiSettingsImpExData, "<set-?>");
        this.uiSettings = uiSettingsImpExData;
    }

    /* JADX INFO: renamed from: J */
    public final void m2848J(VpnSettingsImpExData vpnSettingsImpExData) {
        Intrinsics.m19859f(vpnSettingsImpExData, "<set-?>");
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
    public final void m2867s(AutomationSettingsImpExData automationSettingsImpExData) {
        Intrinsics.m19859f(automationSettingsImpExData, "<set-?>");
        this.automationSettings = automationSettingsImpExData;
    }

    /* JADX INFO: renamed from: t */
    public final void m2868t(ConflictCaseSettingsImpExData conflictCaseSettingsImpExData) {
        Intrinsics.m19859f(conflictCaseSettingsImpExData, "<set-?>");
        this.conflictCaseSettings = conflictCaseSettingsImpExData;
    }

    /* JADX INFO: renamed from: u */
    public final void m2869u(DnsSettingsImpExData dnsSettingsImpExData) {
        Intrinsics.m19859f(dnsSettingsImpExData, "<set-?>");
        this.dnsSettings = dnsSettingsImpExData;
    }

    /* JADX INFO: renamed from: v */
    public final void m2870v(ExtensionsSettingsImpExData extensionsSettingsImpExData) {
        Intrinsics.m19859f(extensionsSettingsImpExData, "<set-?>");
        this.extensionsSettings = extensionsSettingsImpExData;
    }

    /* JADX INFO: renamed from: w */
    public final void m2871w(FilteringLogImpExData filteringLogImpExData) {
        Intrinsics.m19859f(filteringLogImpExData, "<set-?>");
        this.filteringLogSettings = filteringLogImpExData;
    }

    /* JADX INFO: renamed from: x */
    public final void m2872x(FilteringSettingsImpExData filteringSettingsImpExData) {
        Intrinsics.m19859f(filteringSettingsImpExData, "<set-?>");
        this.filteringSettings = filteringSettingsImpExData;
    }

    /* JADX INFO: renamed from: y */
    public final void m2873y(FirewallSettingsImpExData firewallSettingsImpExData) {
        Intrinsics.m19859f(firewallSettingsImpExData, "<set-?>");
        this.firewallSettings = firewallSettingsImpExData;
    }

    /* JADX INFO: renamed from: z */
    public final void m2874z(HttpsFilteringSettingsImpExData httpsFilteringSettingsImpExData) {
        Intrinsics.m19859f(httpsFilteringSettingsImpExData, "<set-?>");
        this.httpsFilteringSettings = httpsFilteringSettingsImpExData;
    }
}
