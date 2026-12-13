package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p265a4.ListSerializer;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p397l4.InterfaceC9494c;
import p430o4.PreferencesAdapter;
import p488t7.InterfaceC10177a;
import p546z1.PortRange;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E1.Q, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR:\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010!\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010%\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R.\u0010-\u001a\u0004\u0018\u00010&2\b\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R.\u00101\u001a\u0004\u0018\u00010&2\b\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\u001b\u00105\u001a\u00020&8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010*R.\u0010=\u001a\u0004\u0018\u0001062\b\u0010\u0012\u001a\u0004\u0018\u0001068V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R.\u0010A\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001c\u001a\u0004\b?\u0010\u001e\"\u0004\b@\u0010 R.\u0010E\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010\u001c\u001a\u0004\bC\u0010\u001e\"\u0004\bD\u0010 R.\u0010M\u001a\u0004\u0018\u00010F2\b\u0010\u0012\u001a\u0004\u0018\u00010F8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR.\u0010Q\u001a\u0004\u0018\u00010F2\b\u0010\u0012\u001a\u0004\u0018\u00010F8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010H\u001a\u0004\bO\u0010J\"\u0004\bP\u0010LR.\u0010U\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010\u001c\u001a\u0004\bS\u0010\u001e\"\u0004\bT\u0010 R.\u0010Y\u001a\u0004\u0018\u00010&2\b\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010(\u001a\u0004\bW\u0010*\"\u0004\bX\u0010,R.\u0010]\u001a\u0004\u0018\u00010&2\b\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010(\u001a\u0004\b[\u0010*\"\u0004\b\\\u0010,R.\u0010a\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010\u001c\u001a\u0004\b_\u0010\u001e\"\u0004\b`\u0010 R.\u0010e\u001a\u0004\u0018\u0001062\b\u0010\u0012\u001a\u0004\u0018\u0001068V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bb\u00108\u001a\u0004\bc\u0010:\"\u0004\bd\u0010<R.\u0010i\u001a\u0004\u0018\u0001062\b\u0010\u0012\u001a\u0004\u0018\u0001068V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bf\u00108\u001a\u0004\bg\u0010:\"\u0004\bh\u0010<R(\u0010o\u001a\u0004\u0018\u00010j2\b\u0010\u0012\u001a\u0004\u0018\u00010j8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bk\u0010l\"\u0004\bm\u0010n¨\u0006p"}, m34209d2 = {"LE1/Q;", "LE1/P;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "Ll4/c;", "fsAdapter", "<init>", "(Lo4/b;LX3/c;Ll4/c;)V", "a", "Lo4/b;", "b", "LX3/c;", "c", "Ll4/c;", "", "Lz1/o;", "value", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "x", "()Ljava/util/List;", "J3", "(Ljava/util/List;)V", "portRanges", "", "e", "Ljava/lang/Boolean;", "Q1", "()Ljava/lang/Boolean;", "E3", "(Ljava/lang/Boolean;)V", "removedHtmlLogEnabled", "f", "T1", "A3", "scriptletsDebuggingEnabled", "", "g", "Ljava/lang/String;", "L1", "()Ljava/lang/String;", "b2", "(Ljava/lang/String;)V", "excludedPackagesAndUids", "h", "X", "w0", "quicBypassPackages", IntegerTokenConverter.CONVERTER_KEY, "Le7/g;", "f2", "certificatesCacheDir", "", "j", "Ljava/lang/Integer;", "y0", "()Ljava/lang/Integer;", "K3", "(Ljava/lang/Integer;)V", "proxyPort", "k", "u0", "x3", "reconfigureAutoProxyOnNetworkChange", "l", "d0", "H3", "lastTimeProtectionEnabled", "", "m", "Ljava/lang/Long;", "h3", "()Ljava/lang/Long;", "B3", "(Ljava/lang/Long;)V", "vpnRevocationRecoveryDelay", "n", "h1", "C3", "vpnRevocationRecoveryRescheduleDelay", "o", "F1", "z3", "ipv6FilteringEnabled", "p", "s1", "G3", "excludedIPv4Routes", "q", "v0", "F3", "excludedIPv6Routes", "r", "O", "I3", "tcpKeepAliveProbes", "s", "K0", "D3", "tcpKeepAliveIdleTimeSeconds", "t", "V", "y3", "tcpKeepAliveTimeoutSeconds", "Lcom/adguard/android/storage/RoutingMode;", "w3", "()Lcom/adguard/android/storage/RoutingMode;", "b3", "(Lcom/adguard/android/storage/RoutingMode;)V", "routingMode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtectionSettingsStorageImpl implements ProtectionSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List<PortRange> portRanges;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean removedHtmlLogEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean scriptletsDebuggingEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String excludedPackagesAndUids;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String quicBypassPackages;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 certificatesCacheDir;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Integer proxyPort;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Boolean reconfigureAutoProxyOnNetworkChange;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Boolean lastTimeProtectionEnabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Long vpnRevocationRecoveryDelay;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Long vpnRevocationRecoveryRescheduleDelay;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Boolean ipv6FilteringEnabled;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public String excludedIPv4Routes;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public String excludedIPv6Routes;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Boolean tcpKeepAliveProbes;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Integer tcpKeepAliveIdleTimeSeconds;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Integer tcpKeepAliveTimeoutSeconds;

    /* JADX INFO: renamed from: E1.Q$a */
    /* JADX INFO: compiled from: ProtectionSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<String> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return ProtectionSettingsStorageImpl.this.fsAdapter.getVirtualRootDir().mo34367b("certs").mo34366a();
        }
    }

    /* JADX INFO: renamed from: E1.Q$b */
    /* JADX INFO: compiled from: ProtectionSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lz1/o;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, List<? extends PortRange>> {
        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PortRange> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) ProtectionSettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(PortRange.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: E1.Q$c */
    /* JADX INFO: compiled from: ProtectionSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/o;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<List<? extends PortRange>, String> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<PortRange> items) {
            Intrinsics3.m34267g(items, "items");
            return ProtectionSettingsStorageImpl.this.jsonSerializer.mo13518c(new ListSerializer(items));
        }
    }

    public ProtectionSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer, InterfaceC9494c fsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.fsAdapter = fsAdapter;
        this.certificatesCacheDir = LazyJVM.m27662b(new a());
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: A3 */
    public void mo2360A3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ScriptletsDebuggingEnabled, bool);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: B3 */
    public void mo2361B3(Long l10) {
        this.prefsAdapter.mo9380b(StorageKey2.VpnRevocationRecoveryDelay, l10);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: C3 */
    public void mo2362C3(Long l10) {
        this.prefsAdapter.mo9380b(StorageKey2.VpnRevocationRecoveryRescheduleDelay, l10);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: D3 */
    public void mo2363D3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.TcpKeepAliveIdleTimeSeconds, num);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: E3 */
    public void mo2364E3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.RemovedHtmlLogEnabled, bool);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: F1 */
    public Boolean mo2365F1() {
        return this.prefsAdapter.mo9397s(StorageKey2.IPv6FilteringEnabled, this.ipv6FilteringEnabled);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: F3 */
    public void mo2366F3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.ExcludedIPv6Routes, str);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: G3 */
    public void mo2367G3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.ExcludedIPv4Routes, str);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: H3 */
    public void mo2368H3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.LastTimeProtectionEnabled, bool);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: I3 */
    public void mo2369I3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.TcpKeepAliveProbes, bool);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: J3 */
    public void mo2370J3(List<PortRange> list) {
        this.prefsAdapter.mo9387i(StorageKey2.PortRanges, list, new c());
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: K0 */
    public Integer mo2371K0() {
        return this.prefsAdapter.mo9386h(StorageKey2.TcpKeepAliveIdleTimeSeconds, this.tcpKeepAliveIdleTimeSeconds);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: K3 */
    public void mo2372K3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.ProxyPort, num);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: L1 */
    public String mo2373L1() {
        return this.prefsAdapter.mo9392n(StorageKey2.ExcludedPackagesAndUids, this.excludedPackagesAndUids);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: O */
    public Boolean mo2374O() {
        return this.prefsAdapter.mo9397s(StorageKey2.TcpKeepAliveProbes, this.tcpKeepAliveProbes);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: Q1 */
    public Boolean mo2375Q1() {
        return this.prefsAdapter.mo9397s(StorageKey2.RemovedHtmlLogEnabled, this.removedHtmlLogEnabled);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: T1 */
    public Boolean mo2376T1() {
        return this.prefsAdapter.mo9397s(StorageKey2.ScriptletsDebuggingEnabled, this.scriptletsDebuggingEnabled);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: V */
    public Integer mo2377V() {
        return this.prefsAdapter.mo9386h(StorageKey2.TcpKeepAliveTimeoutSeconds, this.tcpKeepAliveTimeoutSeconds);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: X */
    public String mo2378X() {
        return this.prefsAdapter.mo9392n(StorageKey2.QuicBypassPackages, this.quicBypassPackages);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: b2 */
    public void mo2379b2(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.ExcludedPackagesAndUids, str);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: b3 */
    public void mo2380b3(RoutingMode routingMode) {
        this.prefsAdapter.mo9382d(StorageKey2.RoutingMode, routingMode);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: d0 */
    public Boolean mo2381d0() {
        return this.prefsAdapter.mo9397s(StorageKey2.LastTimeProtectionEnabled, this.lastTimeProtectionEnabled);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: f2 */
    public String mo2382f2() {
        return (String) this.certificatesCacheDir.getValue();
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: h1 */
    public Long mo2383h1() {
        return this.prefsAdapter.mo9385g(StorageKey2.VpnRevocationRecoveryRescheduleDelay, this.vpnRevocationRecoveryRescheduleDelay);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: h3 */
    public Long mo2384h3() {
        return this.prefsAdapter.mo9385g(StorageKey2.VpnRevocationRecoveryDelay, this.vpnRevocationRecoveryDelay);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: s1 */
    public String mo2385s1() {
        return this.prefsAdapter.mo9392n(StorageKey2.ExcludedIPv4Routes, this.excludedIPv4Routes);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: u0 */
    public Boolean mo2386u0() {
        return this.prefsAdapter.mo9397s(StorageKey2.ReconfigureAutoProxyOnNetworkChange, this.reconfigureAutoProxyOnNetworkChange);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: v0 */
    public String mo2387v0() {
        return this.prefsAdapter.mo9392n(StorageKey2.ExcludedIPv6Routes, this.excludedIPv6Routes);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: w0 */
    public void mo2388w0(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.QuicBypassPackages, str);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: w3 */
    public RoutingMode mo2389w3() {
        return (RoutingMode) this.prefsAdapter.mo9394p(StorageKey2.RoutingMode, RoutingMode.INSTANCE);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: x */
    public List<PortRange> mo2390x() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.PortRanges, this.portRanges, new b());
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: x3 */
    public void mo2391x3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ReconfigureAutoProxyOnNetworkChange, bool);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: y0 */
    public Integer mo2392y0() {
        return this.prefsAdapter.mo9386h(StorageKey2.ProxyPort, this.proxyPort);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: y3 */
    public void mo2393y3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.TcpKeepAliveTimeoutSeconds, num);
    }

    @Override // p042E1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: z3 */
    public void mo2394z3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.IPv6FilteringEnabled, bool);
    }
}
