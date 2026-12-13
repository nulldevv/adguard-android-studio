package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p032D1.DnsProvidersSource;
import p074H3.DnsServersDataResolver;
import p074H3.DnsServersStorage;
import p234X3.JsonSerializer2;
import p397l4.InterfaceC9494c;
import p430o4.PreferencesAdapter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.V, reason: use source file name */
/* JADX INFO: compiled from: StorageFactoryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u0002022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u0002052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002082\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020;2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020>2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020A2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020G2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020J2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020M2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010R¨\u0006S"}, m34209d2 = {"LE1/V;", "LE1/U;", "LX3/c;", "jsonSerializer", "LD1/e;", "presetDnsProvidersSource", "LH3/b;", "dnsServersDataResolver", "<init>", "(LX3/c;LD1/e;LH3/b;)V", "Lo4/b;", "prefsAdapter", "LE1/x;", "b", "(Lo4/b;)LE1/x;", "LE1/g;", "r", "(Lo4/b;)LE1/g;", "LE1/L;", "f", "(Lo4/b;)LE1/L;", "LE1/a;", "q", "(Lo4/b;)LE1/a;", "LE1/c;", "s", "(Lo4/b;)LE1/c;", "LE1/v;", IntegerTokenConverter.CONVERTER_KEY, "(Lo4/b;)LE1/v;", "LE1/B;", "n", "(Lo4/b;)LE1/B;", "LE1/p;", "h", "(Lo4/b;)LE1/p;", "LE1/D;", "j", "(Lo4/b;)LE1/D;", "LE1/F;", "p", "(Lo4/b;)LE1/F;", "LE1/J;", "o", "(Lo4/b;)LE1/J;", "Ll4/c;", "fsAdapter", "LE1/P;", DateTokenConverter.CONVERTER_KEY, "(Lo4/b;Ll4/c;)LE1/P;", "LE1/S;", "c", "(Lo4/b;)LE1/S;", "LE1/n;", "m", "(Lo4/b;Ll4/c;)LE1/n;", "LE1/r;", "g", "(Lo4/b;)LE1/r;", "LE1/t;", "a", "(Lo4/b;)LE1/t;", "LE1/l;", "k", "(Lo4/b;)LE1/l;", "LE1/i;", "t", "(Lo4/b;)LE1/i;", "LH3/f;", "v", "(Lo4/b;)LH3/f;", "LE1/Y;", "u", "(Lo4/b;)LE1/Y;", "LE1/W;", "e", "(Lo4/b;)LE1/W;", "LE1/N;", "l", "(Lo4/b;)LE1/N;", "LX3/c;", "LD1/e;", "LH3/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StorageFactoryImpl implements StorageFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsProvidersSource presetDnsProvidersSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DnsServersDataResolver dnsServersDataResolver;

    public StorageFactoryImpl(JsonSerializer2 jsonSerializer, DnsProvidersSource presetDnsProvidersSource, DnsServersDataResolver dnsServersDataResolver) {
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(presetDnsProvidersSource, "presetDnsProvidersSource");
        Intrinsics3.m34267g(dnsServersDataResolver, "dnsServersDataResolver");
        this.jsonSerializer = jsonSerializer;
        this.presetDnsProvidersSource = presetDnsProvidersSource;
        this.dnsServersDataResolver = dnsServersDataResolver;
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: a */
    public FiltersStorage mo2401a(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new FiltersStorageImpl(prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: b */
    public GeneralSettingsStorage mo2402b(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new GeneralSettingsStorageImpl(prefsAdapter, prefsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: c */
    public SamsungPaySettingsStorage mo2403c(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new SamsungPaySettingsStorageImpl(prefsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: d */
    public ProtectionSettingsStorage mo2404d(PreferencesAdapter prefsAdapter, InterfaceC9494c fsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        return new ProtectionSettingsStorageImpl(prefsAdapter, this.jsonSerializer, fsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: e */
    public UiSettingsStorage mo2405e(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new UiSettingsStorageImpl(prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: f */
    public PlusSettingsStorage mo2406f(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new PlusSettingsStorageImpl(prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: g */
    public FilteringSettingsStorage mo2407g(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new FilteringSettingsStorageImpl(prefsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: h */
    public FilteringPermissionsStorage mo2408h(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new FilteringPermissionsStorageImpl(prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: i */
    public FirewallSettingsStorage mo2409i(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new FirewallSettingsStorageImpl(prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: j */
    public IntegrationSettingsStorage mo2410j(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new IntegrationSettingsStorageImpl(prefsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: k */
    public DnsSettingsStorage mo2411k(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new DnsSettingsStorageImpl(prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: l */
    public PrivateBrowserSettingsStorage mo2412l(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new PrivateBrowserSettingsStorageImpl(prefsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: m */
    public ExtensionsSettingsStorage mo2413m(PreferencesAdapter prefsAdapter, InterfaceC9494c fsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        return new ExtensionsSettingsStorageImpl(prefsAdapter, this.jsonSerializer, fsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: n */
    public HttpsFilteringSettingsStorage mo2414n(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new HttpsFilteringSettingsStorageImpl(prefsAdapter, prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: o */
    public OutboundProxySettingsStorage mo2415o(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new OutboundProxySettingsStorageImpl(prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: p */
    public LocalizationSettingsStorage mo2416p(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new LocalizationSettingsStorageImpl(prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: q */
    public AutomationSettingsStorage mo2417q(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new AutomationSettingsStorageImpl(prefsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: r */
    public DistributionSettingsStorage mo2418r(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new DistributionSettingsStorageImpl(prefsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: s */
    public ConflictCaseSettingsStorage mo2419s(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new ConflictCaseSettingsStorageImpl(prefsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: t */
    public DnsFiltersStorage mo2420t(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new DnsFiltersStorageImpl(prefsAdapter, this.jsonSerializer);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: u */
    public VpnServiceSettingsStorage mo2421u(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new VpnServiceSettingsStorageImpl(prefsAdapter);
    }

    @Override // p042E1.StorageFactory
    /* JADX INFO: renamed from: v */
    public DnsServersStorage mo2422v(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        return new DnsServersSettingsStorageImpl(prefsAdapter, this.jsonSerializer, this.presetDnsProvidersSource, this.dnsServersDataResolver);
    }
}
