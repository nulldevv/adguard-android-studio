package p120M;

import p110L.DataToImpEx;
import p110L.ImpExMigrationStorage;
import p170R.AutomationSettingsImpexParamsApplier;
import p180S.ConflictCaseImpexParamsApplier;
import p190T.DnsSettingsImpexParamsApplier;
import p200U.ExtensionsSettingsImpexParamsApplier;
import p210V.FilteringSettingsImpexParamsApplier;
import p220W.FilteringLogImpexParamsApplier;
import p230X.FirewallSettingsImpexParamsApplier;
import p240Y.HttpsFilteringSettingsImpexParamsApplier;
import p250Z.IntegrationSettingsImpexParamsApplier;
import p261a0.LocalizationSettingsImpexParamsApplier;
import p276b0.OutboundProxySettingsImpexParamsApplier;
import p287c0.PlusSettingsImpexParamsApplier;
import p305d0.PrivateBrowserImpexParamsApplier;
import p316e0.ProtectionSettingsImpexParamsApplier;
import p327f0.SamsungPaySettingsImpexParamsApplier;
import p338g0.SettingsImpexParamsApplier;
import p349h0.UiSettingsImpexParamsApplier;
import p360i0.VpnSettingsImpexParamsApplier;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: M.e, reason: use source file name */
/* JADX INFO: compiled from: ImportAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J§\u0001\u0010-\u001a\u00020,2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b-\u0010.¨\u0006/"}, m34209d2 = {"LM/e;", "", "LL/j;", "impexStorage", "LL/d;", "a", "(LL/j;)LL/d;", "data", "Lg0/b;", "settingsImpexParamsApplier", "Lc0/b;", "plusSettingsImpexParamsApplier", "LR/b;", "automationSettingsImpexParamsApplier", "LS/a;", "conflictCaseImpexParamsApplier", "LX/b;", "firewallSettingsImpexParamsApplier", "LY/b;", "httpsFilteringSettingsImpexParamsApplier", "LZ/b;", "integrationSettingsImpexParamsApplier", "La0/b;", "localizationSettingsImpexParamsApplier", "Lb0/b;", "outboundProxySettingsImpexParamsApplier", "Le0/b;", "protectionSettingsImpexParamsApplier", "Lf0/b;", "samsungPaySettingsImpexParamsApplier", "LU/d;", "extensionsSettingsImpexParamsApplier", "LV/d;", "filteringSettingsImpexParamsApplier", "LT/d;", "dnsSettingsImpexParamsApplier", "Li0/b;", "vpnSettingsImpexParamsApplier", "Lh0/b;", "uiSettingsImpexParamsApplier", "Ld0/a;", "privateBrowserImpexParamsApplier", "LW/b;", "filteringLogImpexParamsApplier", "Le7/E;", "b", "(LL/d;Lg0/b;Lc0/b;LR/b;LS/a;LX/b;LY/b;LZ/b;La0/b;Lb0/b;Le0/b;Lf0/b;LU/d;LV/d;LT/d;Li0/b;Lh0/b;Ld0/a;LW/b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ImportAssistant {
    /* JADX INFO: renamed from: a */
    DataToImpEx mo7772a(ImpExMigrationStorage impexStorage);

    /* JADX INFO: renamed from: b */
    void mo7773b(DataToImpEx data, SettingsImpexParamsApplier settingsImpexParamsApplier, PlusSettingsImpexParamsApplier plusSettingsImpexParamsApplier, AutomationSettingsImpexParamsApplier automationSettingsImpexParamsApplier, ConflictCaseImpexParamsApplier conflictCaseImpexParamsApplier, FirewallSettingsImpexParamsApplier firewallSettingsImpexParamsApplier, HttpsFilteringSettingsImpexParamsApplier httpsFilteringSettingsImpexParamsApplier, IntegrationSettingsImpexParamsApplier integrationSettingsImpexParamsApplier, LocalizationSettingsImpexParamsApplier localizationSettingsImpexParamsApplier, OutboundProxySettingsImpexParamsApplier outboundProxySettingsImpexParamsApplier, ProtectionSettingsImpexParamsApplier protectionSettingsImpexParamsApplier, SamsungPaySettingsImpexParamsApplier samsungPaySettingsImpexParamsApplier, ExtensionsSettingsImpexParamsApplier extensionsSettingsImpexParamsApplier, FilteringSettingsImpexParamsApplier filteringSettingsImpexParamsApplier, DnsSettingsImpexParamsApplier dnsSettingsImpexParamsApplier, VpnSettingsImpexParamsApplier vpnSettingsImpexParamsApplier, UiSettingsImpexParamsApplier uiSettingsImpexParamsApplier, PrivateBrowserImpexParamsApplier privateBrowserImpexParamsApplier, FilteringLogImpexParamsApplier filteringLogImpexParamsApplier);
}
