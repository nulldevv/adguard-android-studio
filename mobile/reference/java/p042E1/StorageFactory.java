package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p074H3.DnsServersStorage;
import p397l4.InterfaceC9494c;
import p430o4.PreferencesAdapter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.U, reason: use source file name */
/* JADX INFO: compiled from: StorageFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020B2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bF\u0010G¨\u0006H"}, m34209d2 = {"LE1/U;", "", "Lo4/b;", "prefsAdapter", "LE1/x;", "b", "(Lo4/b;)LE1/x;", "LE1/g;", "r", "(Lo4/b;)LE1/g;", "LE1/L;", "f", "(Lo4/b;)LE1/L;", "LE1/a;", "q", "(Lo4/b;)LE1/a;", "LE1/c;", "s", "(Lo4/b;)LE1/c;", "LE1/v;", IntegerTokenConverter.CONVERTER_KEY, "(Lo4/b;)LE1/v;", "LE1/B;", "n", "(Lo4/b;)LE1/B;", "LE1/p;", "h", "(Lo4/b;)LE1/p;", "LE1/D;", "j", "(Lo4/b;)LE1/D;", "LE1/F;", "p", "(Lo4/b;)LE1/F;", "LE1/J;", "o", "(Lo4/b;)LE1/J;", "Ll4/c;", "fsAdapter", "LE1/P;", DateTokenConverter.CONVERTER_KEY, "(Lo4/b;Ll4/c;)LE1/P;", "LE1/S;", "c", "(Lo4/b;)LE1/S;", "LE1/n;", "m", "(Lo4/b;Ll4/c;)LE1/n;", "LE1/r;", "g", "(Lo4/b;)LE1/r;", "LE1/t;", "a", "(Lo4/b;)LE1/t;", "LE1/l;", "k", "(Lo4/b;)LE1/l;", "LE1/i;", "t", "(Lo4/b;)LE1/i;", "LH3/f;", "v", "(Lo4/b;)LH3/f;", "LE1/Y;", "u", "(Lo4/b;)LE1/Y;", "LE1/W;", "e", "(Lo4/b;)LE1/W;", "LE1/N;", "l", "(Lo4/b;)LE1/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface StorageFactory {
    /* JADX INFO: renamed from: a */
    FiltersStorage mo2401a(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: b */
    GeneralSettingsStorage mo2402b(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: c */
    SamsungPaySettingsStorage mo2403c(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: d */
    ProtectionSettingsStorage mo2404d(PreferencesAdapter prefsAdapter, InterfaceC9494c fsAdapter);

    /* JADX INFO: renamed from: e */
    UiSettingsStorage mo2405e(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: f */
    PlusSettingsStorage mo2406f(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: g */
    FilteringSettingsStorage mo2407g(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: h */
    FilteringPermissionsStorage mo2408h(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: i */
    FirewallSettingsStorage mo2409i(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: j */
    IntegrationSettingsStorage mo2410j(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: k */
    DnsSettingsStorage mo2411k(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: l */
    PrivateBrowserSettingsStorage mo2412l(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: m */
    ExtensionsSettingsStorage mo2413m(PreferencesAdapter prefsAdapter, InterfaceC9494c fsAdapter);

    /* JADX INFO: renamed from: n */
    HttpsFilteringSettingsStorage mo2414n(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: o */
    OutboundProxySettingsStorage mo2415o(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: p */
    LocalizationSettingsStorage mo2416p(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: q */
    AutomationSettingsStorage mo2417q(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: r */
    DistributionSettingsStorage mo2418r(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: s */
    ConflictCaseSettingsStorage mo2419s(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: t */
    DnsFiltersStorage mo2420t(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: u */
    VpnServiceSettingsStorage mo2421u(PreferencesAdapter prefsAdapter);

    /* JADX INFO: renamed from: v */
    DnsServersStorage mo2422v(PreferencesAdapter prefsAdapter);
}
