package p163S0;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.CoreLibs;
import java.util.EnumSet;
import java.util.List;
import p003A2.CharSequenceExtensions;
import p016B6.InterfaceC0107a;
import p181U0.SettingsManager;
import p235a0.ProtectionSettingsImpExData;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Collections5;
import p391o1.PortRange;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p441t1.ProtectionSettingsStorage;
import p444t4.AssetsProvider;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p513X2.TablePrinterPackager;
import p513X2.TablePrinterPackager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: S0.d, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u001a\u0018\u0000 q2\u00020\u0001:\u0002r%B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002000/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R$\u0010:\u001a\u0002042\u0006\u00105\u001a\u0002048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010=\u001a\u0002042\u0006\u00105\u001a\u0002048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u00107\"\u0004\b<\u00109R$\u0010A\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0015\"\u0004\b?\u0010@R$\u0010D\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bB\u0010\u0015\"\u0004\bC\u0010@R\u0014\u0010F\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\u0015R$\u0010L\u001a\u00020G2\u0006\u00105\u001a\u00020G8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010R\u001a\u00020M2\u0006\u00105\u001a\u00020M8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010U\u001a\u0002042\u0006\u00105\u001a\u0002048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u00107\"\u0004\bT\u00109R$\u0010X\u001a\u0002042\u0006\u00105\u001a\u0002048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bV\u00107\"\u0004\bW\u00109R\u0014\u0010\\\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010[R$\u0010a\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b_\u0010\u0015\"\u0004\b`\u0010@R$\u0010d\u001a\u0002042\u0006\u00105\u001a\u0002048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bb\u00107\"\u0004\bc\u00109R$\u0010g\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\be\u0010\u0015\"\u0004\bf\u0010@R$\u0010j\u001a\u0002042\u0006\u00105\u001a\u0002048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bh\u00107\"\u0004\bi\u00109R$\u0010m\u001a\u00020G2\u0006\u00105\u001a\u00020G8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bk\u0010I\"\u0004\bl\u0010KR$\u0010p\u001a\u00020G2\u0006\u00105\u001a\u00020G8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bn\u0010I\"\u0004\bo\u0010K¨\u0006s"}, m19802d2 = {"LS0/d;", "LS0/a;", "Lt1/P;", "storage", "LU0/a;", "settingsManager", "LS0/b;", "assistant", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Lt1/P;LU0/a;LS0/b;Lp2/e;Lp2/M;)V", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "i2", "(Lh3/b;)V", "", "W1", "()Ljava/lang/String;", "X1", "U1", "V1", "LS0/d$c;", "list", "a2", "(LS0/d$c;)Ljava/lang/String;", "j2", "()V", "LS0/a$b;", "e0", "()LS0/a$b;", "La0/a;", "T1", "()La0/a;", "c", "Lt1/P;", DateTokenConverter.CONVERTER_KEY, "LU0/a;", "e", "LS0/b;", "Lp2/K;", "f", "Lp2/K;", "singleThread", "", "Lo1/o;", "j", "()Ljava/util/List;", "portRanges", "", "value", "d2", "()Z", "setRemovedHtmlLogEnabled", "(Z)V", "removedHtmlLogEnabled", "e2", "setScriptletsDebuggingEnabled", "scriptletsDebuggingEnabled", "K", "setExcludedPackagesAndUids", "(Ljava/lang/String;)V", "excludedPackagesAndUids", "p", "setQuicBypassPackages", "quicBypassPackages", "S", "certificatesCacheDir", "", "c2", "()I", "setProxyPort", "(I)V", "proxyPort", "Lcom/adguard/android/storage/RoutingMode;", "q0", "()Lcom/adguard/android/storage/RoutingMode;", "setRoutingMode", "(Lcom/adguard/android/storage/RoutingMode;)V", "routingMode", "v", "setReconfigureAutoProxyOnNetworkChange", "reconfigureAutoProxyOnNetworkChange", "r", "V0", "lastTimeProtectionEnabled", "", "k0", "()J", "vpnRevocationRecoveryDelay", "C", "vpnRevocationRecoveryRescheduleDelay", "Y1", "setExcludedIPv4Routes", "excludedIPv4Routes", "b2", "setIpv6FilteringEnabled", "ipv6FilteringEnabled", "Z1", "setExcludedIPv6Routes", "excludedIPv6Routes", "g2", "setTcpKeepAliveProbes", "tcpKeepAliveProbes", "f2", "setTcpKeepAliveIdleTimeSeconds", "tcpKeepAliveIdleTimeSeconds", "h2", "setTcpKeepAliveTimeoutSeconds", "tcpKeepAliveTimeoutSeconds", "g", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProtectionSettingsManagerImpl implements ProtectionSettingsManager {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f5188h = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ProtectionSettingsManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProtectionSettingsManagerAssistant assistant;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: S0.d$a */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Bus f5194i;

        /* JADX INFO: renamed from: S0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C7717a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
            public C7717a(Object obj) {
                super(1, obj, ProtectionSettingsManagerImpl.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
                m5962t(storageChanged);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m5962t(StorageChanged p9) {
                Intrinsics.m19859f(p9, "p0");
                ((ProtectionSettingsManagerImpl) this.receiver).m5944i2(p9);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bus bus) {
            super(0);
            this.f5194i = bus;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionSettingsManagerImpl.this.m5960j2();
            this.f5194i.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new C7717a(ProtectionSettingsManagerImpl.this));
            ProtectionSettingsManagerImpl.f5188h.info("Protection settings manager is initialized");
        }
    }

    /* JADX INFO: renamed from: S0.d$c */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"LS0/d$c;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "Problematic", "ExtremelyProblematic", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum c {
        Default,
        Problematic,
        ExtremelyProblematic;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: S0.d$d */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5195a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f5196b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f5197c;

        static {
            int[] iArr = new int[StorageKey2.values().length];
            try {
                iArr[StorageKey2.LogLevel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StorageKey2.RemovedHtmlLogEnabled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StorageKey2.ScriptletsDebuggingEnabled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5195a = iArr;
            int[] iArr2 = new int[RoutingMode.values().length];
            try {
                iArr2[RoutingMode.AutoProxy.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RoutingMode.LocalVpn.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RoutingMode.ManualProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f5196b = iArr2;
            int[] iArr3 = new int[c.values().length];
            try {
                iArr3[c.ExtremelyProblematic.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[c.Problematic.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[c.Default.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f5197c = iArr3;
        }
    }

    /* JADX INFO: renamed from: S0.d$e */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<String, Unit> {
        public e(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m5963t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m5963t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((Logger2) this.receiver).info(p9);
        }
    }

    /* JADX INFO: renamed from: S0.d$f */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX2/e;", "Lm6/E;", "a", "(LX2/e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<CoreLibs.DeveloperModeFlag> f5198e;

        /* JADX INFO: renamed from: S0.d$f$a */
        /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<CoreLibs.DeveloperModeFlag> f5199e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends CoreLibs.DeveloperModeFlag> list) {
                super(0);
                this.f5199e = list;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Page debug comments", String.valueOf(this.f5199e.contains(CoreLibs.DeveloperModeFlag.PAGE_DEBUG_COMMENTS)));
            }
        }

        /* JADX INFO: renamed from: S0.d$f$b */
        /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<CoreLibs.DeveloperModeFlag> f5200e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(List<? extends CoreLibs.DeveloperModeFlag> list) {
                super(0);
                this.f5200e = list;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Scriptlets debugging enabled", String.valueOf(this.f5200e.contains(CoreLibs.DeveloperModeFlag.SCRIPTLETS_DEBUG)));
            }
        }

        /* JADX INFO: renamed from: S0.d$f$c */
        /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class c extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<CoreLibs.DeveloperModeFlag> f5201e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends CoreLibs.DeveloperModeFlag> list) {
                super(0);
                this.f5201e = list;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Removed HTML elements enabled", String.valueOf(this.f5201e.contains(CoreLibs.DeveloperModeFlag.HTML_ELEMENT_IN_REMOVED_EVENT)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(List<? extends CoreLibs.DeveloperModeFlag> list) {
            super(1);
            this.f5198e = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m5964a(TablePrinterPackager tablePrinter) {
            Intrinsics.m19859f(tablePrinter, "$this$tablePrinter");
            tablePrinter.m7507h("Developer flags configuration");
            tablePrinter.m7508i(new a(this.f5198e));
            tablePrinter.m7508i(new b(this.f5198e));
            tablePrinter.m7508i(new c(this.f5198e));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m5964a(tablePrinterPackager);
            return Unit.f18551a;
        }
    }

    public ProtectionSettingsManagerImpl(ProtectionSettingsStorage storage, SettingsManager settingsManager, ProtectionSettingsManagerAssistant assistant, Bus bus, Threading threading) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(assistant, "assistant");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.storage = storage;
        this.settingsManager = settingsManager;
        this.assistant = assistant;
        SerialWorkExecutor serialWorkExecutorMo22973b = threading.mo22973b("protection-settings-manager-initialization");
        this.singleThread = serialWorkExecutorMo22973b;
        serialWorkExecutorMo22973b.mo22949a(new a(bus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i2 */
    public final void m5944i2(StorageChanged event) {
        StorageKey storageKey = event.getStorageKey();
        StorageKey2 storageKey2 = storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null;
        if (storageKey2 == null) {
            f5188h.debug("Unknown storage key: " + event.getStorageKey());
            return;
        }
        int i9 = d.f5195a[storageKey2.ordinal()];
        if (i9 == 1 || i9 == 2 || i9 == 3) {
            m5960j2();
        }
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: C */
    public long mo5906C() {
        Long lMo24378C = this.storage.mo24378C();
        return lMo24378C != null ? lMo24378C.longValue() : this.assistant.mo5926a();
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: K */
    public String mo5907K() {
        String strMo24379K = this.storage.mo24379K();
        return strMo24379K == null ? m5948W1() : strMo24379K;
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: S */
    public String mo5908S() {
        return this.storage.mo24380S();
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: T1, reason: merged with bridge method [inline-methods] */
    public ProtectionSettingsImpExData mo44P1() {
        return new ProtectionSettingsImpExData(mo5911j(), Boolean.valueOf(m5955d2()), Boolean.valueOf(m5956e2()), mo5907K(), m5950Y1(), m5951Z1(), Boolean.valueOf(m5953b2()), Boolean.valueOf(mo5916v()), Integer.valueOf(m5954c2()), mo5914q0(), Long.valueOf(mo5912k0()), Long.valueOf(mo5906C()), mo5913p(), Boolean.valueOf(m5958g2()), Integer.valueOf(m5957f2()), Integer.valueOf(m5959h2()));
    }

    /* JADX INFO: renamed from: U1 */
    public final String m5946U1() {
        String strM24704d = AssetsProvider.f20767a.m24704d(m5952a2(this.assistant.mo5936k()));
        return strM24704d == null ? "" : strM24704d;
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: V0 */
    public void mo5909V0(boolean z9) {
        this.storage.mo24391k(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: V1 */
    public final String m5947V1() {
        String strM24704d = AssetsProvider.f20767a.m24704d("/preset/routes_equipment/ipv6_routes_exclusions.txt");
        return strM24704d == null ? "" : strM24704d;
    }

    /* JADX INFO: renamed from: W1 */
    public final String m5948W1() {
        String strM24704d = AssetsProvider.f20767a.m24704d("/preset/pkg_exclusions.txt");
        return strM24704d == null ? "" : strM24704d;
    }

    /* JADX INFO: renamed from: X1 */
    public final String m5949X1() {
        String strM24704d = AssetsProvider.f20767a.m24704d("/preset/quic_pkg_exclusions.txt");
        return strM24704d == null ? "" : strM24704d;
    }

    /* JADX INFO: renamed from: Y1 */
    public String m5950Y1() {
        String strMo24386f = this.storage.mo24386f();
        return strMo24386f == null ? m5946U1() : strMo24386f;
    }

    /* JADX INFO: renamed from: Z1 */
    public String m5951Z1() {
        String strMo24383c = this.storage.mo24383c();
        return strMo24383c == null ? m5947V1() : strMo24383c;
    }

    /* JADX INFO: renamed from: a2 */
    public final String m5952a2(c list) {
        int i9 = d.f5197c[list.ordinal()];
        if (i9 == 1) {
            return "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu_only_reserved.txt";
        }
        if (i9 == 2) {
            return "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu.txt";
        }
        if (i9 == 3) {
            return "/preset/routes_equipment/ipv4_routes_exclusions.txt";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b2 */
    public boolean m5953b2() {
        Boolean boolMo24387g = this.storage.mo24387g();
        return boolMo24387g != null ? boolMo24387g.booleanValue() : this.assistant.mo5937l();
    }

    /* JADX INFO: renamed from: c2 */
    public int m5954c2() {
        Integer numMo24384d = this.storage.mo24384d();
        return numMo24384d != null ? numMo24384d.intValue() : this.assistant.mo5932g();
    }

    /* JADX INFO: renamed from: d2 */
    public boolean m5955d2() {
        Boolean boolMo24388h = this.storage.mo24388h();
        return boolMo24388h != null ? boolMo24388h.booleanValue() : this.assistant.mo5934i();
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: e0 */
    public ProtectionSettingsManager.ParamsForProtection mo5910e0() {
        return new ProtectionSettingsManager.ParamsForProtection(m5954c2(), mo5914q0(), m5953b2(), CharSequenceExtensions.m80c(m5950Y1()), CharSequenceExtensions.m80c(m5951Z1()), m5958g2(), m5957f2(), m5959h2());
    }

    /* JADX INFO: renamed from: e2 */
    public boolean m5956e2() {
        Boolean boolMo24389i = this.storage.mo24389i();
        return boolMo24389i != null ? boolMo24389i.booleanValue() : this.assistant.mo5933h();
    }

    /* JADX INFO: renamed from: f2 */
    public int m5957f2() {
        Integer numMo24385e = this.storage.mo24385e();
        return numMo24385e != null ? numMo24385e.intValue() : this.assistant.mo5927b();
    }

    /* JADX INFO: renamed from: g2 */
    public boolean m5958g2() {
        Boolean boolMo24381a = this.storage.mo24381a();
        return boolMo24381a != null ? boolMo24381a.booleanValue() : this.assistant.mo5931f();
    }

    /* JADX INFO: renamed from: h2 */
    public int m5959h2() {
        Integer numMo24382b = this.storage.mo24382b();
        return numMo24382b != null ? numMo24382b.intValue() : this.assistant.mo5938m();
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: j */
    public List<PortRange> mo5911j() {
        List<PortRange> listMo24390j = this.storage.mo24390j();
        return listMo24390j == null ? this.assistant.mo5928c() : listMo24390j;
    }

    /* JADX INFO: renamed from: j2 */
    public final void m5960j2() {
        CoreLibs.DeveloperModeFlag developerModeFlag = CoreLibs.DeveloperModeFlag.HTML_ELEMENT_IN_REMOVED_EVENT;
        if (!m5955d2()) {
            developerModeFlag = null;
        }
        CoreLibs.DeveloperModeFlag developerModeFlag2 = CoreLibs.DeveloperModeFlag.SCRIPTLETS_DEBUG;
        if (!m5956e2()) {
            developerModeFlag2 = null;
        }
        CoreLibs.DeveloperModeFlag developerModeFlag3 = CoreLibs.DeveloperModeFlag.CONTENTSCRIPT_DEBUG;
        if (!m5956e2()) {
            developerModeFlag3 = null;
        }
        List listM22330r = Collections5.m22330r(developerModeFlag, developerModeFlag2, developerModeFlag3, this.settingsManager.mo6430F() == LogLevel.Debug ? CoreLibs.DeveloperModeFlag.PAGE_DEBUG_COMMENTS : null);
        TablePrinterPackager2.m7509a(Collections5.m22328p("Flag name", "Flag value"), new e(f5188h), new f(listM22330r));
        EnumSet enumSetNoneOf = EnumSet.noneOf(CoreLibs.DeveloperModeFlag.class);
        enumSetNoneOf.addAll(listM22330r);
        CoreLibs.setDeveloperModeFlags((EnumSet<CoreLibs.DeveloperModeFlag>) enumSetNoneOf);
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: k0 */
    public long mo5912k0() {
        Long lMo24392k0 = this.storage.mo24392k0();
        return lMo24392k0 != null ? lMo24392k0.longValue() : this.assistant.mo5935j();
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: p */
    public String mo5913p() {
        String strMo24393p = this.storage.mo24393p();
        return strMo24393p == null ? m5949X1() : strMo24393p;
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: q0 */
    public RoutingMode mo5914q0() {
        RoutingMode routingModeMo24394q0 = this.storage.mo24394q0();
        return routingModeMo24394q0 == null ? this.assistant.mo5929d() : routingModeMo24394q0;
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: r */
    public boolean mo5915r() {
        Boolean boolMo24395r = this.storage.mo24395r();
        return boolMo24395r != null ? boolMo24395r.booleanValue() : this.assistant.mo5939n();
    }

    @Override // p163S0.ProtectionSettingsManager
    /* JADX INFO: renamed from: v */
    public boolean mo5916v() {
        Boolean boolMo24396v = this.storage.mo24396v();
        return boolMo24396v != null ? boolMo24396v.booleanValue() : this.assistant.mo5930e();
    }

    @Override // p502z2.LocalVpnRoutingProvider
    /* JADX INFO: renamed from: z0 */
    public boolean mo5961z0() {
        return ProtectionSettingsManager.a.m5917a(this);
    }
}
