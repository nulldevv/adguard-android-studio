package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p016B6.InterfaceC0107a;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p391o1.PortRange;
import p391o1.StorageKey2;
import p393o3.InterfaceC6790a;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.Q, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR:\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010!\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010%\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R.\u0010-\u001a\u0004\u0018\u00010&2\b\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R.\u00100\u001a\u0004\u0018\u00010&2\b\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u001b\u00103\u001a\u00020&8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u00101\u001a\u0004\b2\u0010*R.\u00109\u001a\u0004\u0018\u0001042\b\u0010\u0012\u001a\u0004\u0018\u0001048V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u00105\u001a\u0004\b\u0013\u00106\"\u0004\b7\u00108R.\u0010=\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001c\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010 R.\u0010@\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001c\u001a\u0004\b?\u0010\u001e\"\u0004\b:\u0010 R.\u0010H\u001a\u0004\u0018\u00010A2\b\u0010\u0012\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR.\u0010L\u001a\u0004\u0018\u00010A2\b\u0010\u0012\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010E\"\u0004\bK\u0010GR.\u0010O\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010\u001c\u001a\u0004\b'\u0010\u001e\"\u0004\bN\u0010 R.\u0010Q\u001a\u0004\u0018\u00010&2\b\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b\"\u0010*\"\u0004\bP\u0010,R.\u0010T\u001a\u0004\u0018\u00010&2\b\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010(\u001a\u0004\b\u000e\u0010*\"\u0004\bS\u0010,R.\u0010V\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001c\u001a\u0004\b\n\u0010\u001e\"\u0004\bU\u0010 R.\u0010Y\u001a\u0004\u0018\u0001042\b\u0010\u0012\u001a\u0004\u0018\u0001048V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bW\u00105\u001a\u0004\b\u001b\u00106\"\u0004\bX\u00108R.\u0010\\\u001a\u0004\u0018\u0001042\b\u0010\u0012\u001a\u0004\u0018\u0001048V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u00105\u001a\u0004\b\f\u00106\"\u0004\b[\u00108R(\u0010b\u001a\u0004\u0018\u00010]2\b\u0010\u0012\u001a\u0004\u0018\u00010]8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006c"}, m19802d2 = {"Lt1/Q;", "Lt1/P;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "Lo3/a;", "fsAdapter", "<init>", "(Lr3/b;La3/c;Lo3/a;)V", "a", "Lr3/b;", "b", "La3/c;", "c", "Lo3/a;", "", "Lo1/o;", "value", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "j", "()Ljava/util/List;", "setPortRanges", "(Ljava/util/List;)V", "portRanges", "", "e", "Ljava/lang/Boolean;", "h", "()Ljava/lang/Boolean;", "setRemovedHtmlLogEnabled", "(Ljava/lang/Boolean;)V", "removedHtmlLogEnabled", "f", IntegerTokenConverter.CONVERTER_KEY, "setScriptletsDebuggingEnabled", "scriptletsDebuggingEnabled", "", "g", "Ljava/lang/String;", "K", "()Ljava/lang/String;", "setExcludedPackagesAndUids", "(Ljava/lang/String;)V", "excludedPackagesAndUids", "p", "setQuicBypassPackages", "quicBypassPackages", "Lm6/g;", "S", "certificatesCacheDir", "", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setProxyPort", "(Ljava/lang/Integer;)V", "proxyPort", "k", "v", "setReconfigureAutoProxyOnNetworkChange", "reconfigureAutoProxyOnNetworkChange", "l", "r", "lastTimeProtectionEnabled", "", "m", "Ljava/lang/Long;", "k0", "()Ljava/lang/Long;", "setVpnRevocationRecoveryDelay", "(Ljava/lang/Long;)V", "vpnRevocationRecoveryDelay", "n", "C", "setVpnRevocationRecoveryRescheduleDelay", "vpnRevocationRecoveryRescheduleDelay", "o", "setIpv6FilteringEnabled", "ipv6FilteringEnabled", "setExcludedIPv4Routes", "excludedIPv4Routes", "q", "setExcludedIPv6Routes", "excludedIPv6Routes", "setTcpKeepAliveProbes", "tcpKeepAliveProbes", "s", "setTcpKeepAliveIdleTimeSeconds", "tcpKeepAliveIdleTimeSeconds", "t", "setTcpKeepAliveTimeoutSeconds", "tcpKeepAliveTimeoutSeconds", "Lcom/adguard/android/storage/RoutingMode;", "q0", "()Lcom/adguard/android/storage/RoutingMode;", "setRoutingMode", "(Lcom/adguard/android/storage/RoutingMode;)V", "routingMode", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProtectionSettingsStorageImpl implements ProtectionSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC6790a fsAdapter;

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

    /* JADX INFO: renamed from: t1.Q$a */
    /* JADX INFO: compiled from: ProtectionSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements InterfaceC0107a<String> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return ProtectionSettingsStorageImpl.this.fsAdapter.mo18832q().mo22546b("certs").mo22545a();
        }
    }

    /* JADX INFO: renamed from: t1.Q$b */
    /* JADX INFO: compiled from: ProtectionSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lo1/o;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, List<? extends PortRange>> {
        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PortRange> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) ProtectionSettingsStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(PortRange.INSTANCE));
        }
    }

    public ProtectionSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer, InterfaceC6790a fsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.fsAdapter = fsAdapter;
        this.certificatesCacheDir = LazyJVM.m21605a(new a());
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: C */
    public Long mo24378C() {
        return this.prefsAdapter.mo18784e(StorageKey2.VpnRevocationRecoveryRescheduleDelay, this.vpnRevocationRecoveryRescheduleDelay);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: K */
    public String mo24379K() {
        return this.prefsAdapter.mo18782c(StorageKey2.ExcludedPackagesAndUids, this.excludedPackagesAndUids);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: S */
    public String mo24380S() {
        return (String) this.certificatesCacheDir.getValue();
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: a */
    public Boolean mo24381a() {
        return this.prefsAdapter.mo18780a(StorageKey2.TcpKeepAliveProbes, this.tcpKeepAliveProbes);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: b */
    public Integer mo24382b() {
        return this.prefsAdapter.mo18795p(StorageKey2.TcpKeepAliveTimeoutSeconds, this.tcpKeepAliveTimeoutSeconds);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: c */
    public String mo24383c() {
        return this.prefsAdapter.mo18782c(StorageKey2.ExcludedIPv6Routes, this.excludedIPv6Routes);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: d */
    public Integer mo24384d() {
        return this.prefsAdapter.mo18795p(StorageKey2.ProxyPort, this.proxyPort);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: e */
    public Integer mo24385e() {
        return this.prefsAdapter.mo18795p(StorageKey2.TcpKeepAliveIdleTimeSeconds, this.tcpKeepAliveIdleTimeSeconds);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: f */
    public String mo24386f() {
        return this.prefsAdapter.mo18782c(StorageKey2.ExcludedIPv4Routes, this.excludedIPv4Routes);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: g */
    public Boolean mo24387g() {
        return this.prefsAdapter.mo18780a(StorageKey2.IPv6FilteringEnabled, this.ipv6FilteringEnabled);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: h */
    public Boolean mo24388h() {
        return this.prefsAdapter.mo18780a(StorageKey2.RemovedHtmlLogEnabled, this.removedHtmlLogEnabled);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: i */
    public Boolean mo24389i() {
        return this.prefsAdapter.mo18780a(StorageKey2.ScriptletsDebuggingEnabled, this.scriptletsDebuggingEnabled);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: j */
    public List<PortRange> mo24390j() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.PortRanges, this.portRanges, new b());
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: k */
    public void mo24391k(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.LastTimeProtectionEnabled, bool);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: k0 */
    public Long mo24392k0() {
        return this.prefsAdapter.mo18784e(StorageKey2.VpnRevocationRecoveryDelay, this.vpnRevocationRecoveryDelay);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: p */
    public String mo24393p() {
        return this.prefsAdapter.mo18782c(StorageKey2.QuicBypassPackages, this.quicBypassPackages);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: q0 */
    public RoutingMode mo24394q0() {
        return (RoutingMode) this.prefsAdapter.mo18789j(StorageKey2.RoutingMode, RoutingMode.INSTANCE);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: r */
    public Boolean mo24395r() {
        return this.prefsAdapter.mo18780a(StorageKey2.LastTimeProtectionEnabled, this.lastTimeProtectionEnabled);
    }

    @Override // p441t1.ProtectionSettingsStorage
    /* JADX INFO: renamed from: v */
    public Boolean mo24396v() {
        return this.prefsAdapter.mo18780a(StorageKey2.ReconfigureAutoProxyOnNetworkChange, this.reconfigureAutoProxyOnNetworkChange);
    }
}
