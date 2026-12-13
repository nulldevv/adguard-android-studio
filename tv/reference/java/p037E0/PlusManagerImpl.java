package p037E0;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import ch.qos.logback.core.spi.ComponentTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p055G0.PlusStateExtensions;
import p064H0.FunctionalityAvailableStateChanged;
import p064H0.LicenseActivationState;
import p064H0.PlusManagerBackendSupporter;
import p064H0.PlusManagerNotificationAssistant;
import p064H0.PlusState;
import p064H0.PlusStateChanged;
import p111M2.EventEntity;
import p111M2.EventsManager;
import p216Y.PlusSettingsImpExData;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p441t1.PlusSettingsStorage;
import p479x.EventName;
import p479x.EventRefererPage;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E0.b, reason: use source file name */
/* JADX INFO: compiled from: PlusManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 a2\u00020\u0001:\u0002bcB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0014H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010\u0016J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020#H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0014H\u0016¢\u0006\u0004\b-\u0010'J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00182\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00182\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u0002050O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00140S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR$\u0010]\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020\u00148B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b[\u0010'\"\u0004\b\\\u0010\u001aR$\u0010`\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00148B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b^\u0010'\"\u0004\b_\u0010\u001a¨\u0006d"}, m19802d2 = {"LE0/b;", "LE0/a;", "Lt1/L;", "storage", "LH0/e;", "backendSupporter", "LH0/g;", "notificationAssistant", "LM2/s;", "eventsManager", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Lt1/L;LH0/e;LH0/g;LM2/s;Lp2/e;Lp2/M;)V", "LE0/a$a;", "cacheStrategy", "LE0/a$e;", "retryStrategy", "LH0/i;", "Y1", "(LE0/a$a;LE0/a$e;)LH0/i;", "newState", "Lm6/E;", "b2", "(LH0/i;)V", "", "resetCache", "a2", "(ZLE0/a$e;)LH0/i;", "old", "new", "c2", "(LH0/i;LH0/i;)V", "", "W1", "()Ljava/lang/String;", "L1", "()LH0/i;", "Y0", Action.KEY_ATTRIBUTE, "LH0/d;", "O", "(Ljava/lang/String;)LH0/d;", "B0", "LY/a;", "U1", "()LY/a;", "", "id", "H1", "(I)V", "LE0/a$d;", "listener", "Z0", "(LE0/a$d;)V", "c", "Lt1/L;", DateTokenConverter.CONVERTER_KEY, "LH0/e;", "e", "LH0/g;", "f", "LM2/s;", "g", "Lp2/e;", "Lp2/K;", "h", "Lp2/K;", "singleThread", "LE0/b$a;", IntegerTokenConverter.CONVERTER_KEY, "LE0/b$a;", "assistant", "", "j", "Ljava/lang/Object;", "listenersSync", "", "k", "Ljava/util/List;", "listeners", "Lm2/a;", "l", "Lm2/a;", "supportedStateFromBackend", "m", "LH0/i;", "_state", "value", "V1", "setCachedState", "cachedState", "X1", "d2", "state", "n", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PlusManagerImpl implements PlusManager {

    /* JADX INFO: renamed from: o */
    public static final Logger2 f930o = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PlusManagerImpl.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PlusManagerBackendSupporter backendSupporter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PlusManagerNotificationAssistant notificationAssistant;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final EventsManager eventsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Object listenersSync;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final List<PlusManager.d> listeners;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final CacheBox<PlusState> supportedStateFromBackend;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public PlusState _state;

    /* JADX INFO: renamed from: E0.b$a */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"LE0/b$a;", "", "LH0/i;", "defaultCachedPlusState", "<init>", "(LH0/i;)V", "a", "LH0/i;", "()LH0/i;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final PlusState defaultCachedPlusState;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PlusState getDefaultCachedPlusState() {
            return this.defaultCachedPlusState;
        }

        public a(PlusState defaultCachedPlusState) {
            Intrinsics.m19859f(defaultCachedPlusState, "defaultCachedPlusState");
            this.defaultCachedPlusState = defaultCachedPlusState;
        }

        public /* synthetic */ a(PlusState plusState, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? PlusState.t.f1854e : plusState);
        }
    }

    /* JADX INFO: renamed from: E0.b$c */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH0/d;", "a", "()LH0/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<LicenseActivationState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f944i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f944i = str;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseActivationState invoke() {
            LicenseActivationState licenseActivationStateMo2060O = PlusManagerImpl.this.backendSupporter.mo2060O(this.f944i);
            PlusManagerImpl plusManagerImpl = PlusManagerImpl.this;
            if (licenseActivationStateMo2060O instanceof LicenseActivationState.Success) {
                PlusManagerImpl.m1120Z1(plusManagerImpl, PlusManager.a.b.C7663a.f923a, null, 2, null);
            }
            return licenseActivationStateMo2060O;
        }
    }

    /* JADX INFO: renamed from: E0.b$d */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH0/i;", "a", "()LH0/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<PlusState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PlusManager.a f946i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ PlusManager.e f947j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PlusManager.a aVar, PlusManager.e eVar) {
            super(0);
            this.f946i = aVar;
            this.f947j = eVar;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlusState invoke() {
            return PlusManagerImpl.this.m1126Y1(this.f946i, this.f947j);
        }
    }

    /* JADX INFO: renamed from: E0.b$e */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH0/i;", "a", "()LH0/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<PlusState> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlusState invoke() {
            boolean zMo2062b = PlusManagerImpl.this.backendSupporter.mo2062b();
            if (!zMo2062b) {
                PlusManagerImpl.this.bus.mo23020b(Reflection.m19809b(PlusManager.c.class), PlusManager.c.f925a);
            }
            if (zMo2062b) {
                Object obj = PlusManagerImpl.this.listenersSync;
                PlusManagerImpl plusManagerImpl = PlusManagerImpl.this;
                synchronized (obj) {
                    try {
                        Iterator it = plusManagerImpl.listeners.iterator();
                        while (it.hasNext()) {
                            ((PlusManager.d) it.next()).mo1114z0();
                        }
                        Unit unit = Unit.f18551a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return PlusManagerImpl.m1120Z1(PlusManagerImpl.this, zMo2062b ? PlusManager.a.b.C7663a.f923a : PlusManager.a.C7662a.f922a, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: E0.b$f */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH0/i;", "a", "()LH0/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<PlusState> {
        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlusState invoke() {
            return PlusManagerImpl.this.backendSupporter.mo2061a(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlusManagerImpl(PlusSettingsStorage storage, PlusManagerBackendSupporter backendSupporter, PlusManagerNotificationAssistant notificationAssistant, EventsManager eventsManager, Bus bus, Threading threading) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(backendSupporter, "backendSupporter");
        Intrinsics.m19859f(notificationAssistant, "notificationAssistant");
        Intrinsics.m19859f(eventsManager, "eventsManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.storage = storage;
        this.backendSupporter = backendSupporter;
        this.notificationAssistant = notificationAssistant;
        this.eventsManager = eventsManager;
        this.bus = bus;
        this.singleThread = threading.mo22973b("plus-manager");
        this.assistant = new a(null, 1, 0 == true ? 1 : 0);
        this.listenersSync = new Object();
        this.listeners = new ArrayList();
        this.supportedStateFromBackend = new CacheBox<>(new CacheExpire.a(ComponentTracker.DEFAULT_TIMEOUT), false, false, new f(), 6, null);
    }

    /* JADX INFO: renamed from: Z1 */
    public static /* synthetic */ PlusState m1120Z1(PlusManagerImpl plusManagerImpl, PlusManager.a aVar, PlusManager.e eVar, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            aVar = PlusManager.a.C7662a.f922a;
        }
        if ((i9 & 2) != 0) {
            eVar = PlusManager.e.b.f927b;
        }
        return plusManagerImpl.m1126Y1(aVar, eVar);
    }

    @Override // p037E0.PlusManager
    /* JADX INFO: renamed from: B0 */
    public PlusState mo1107B0() {
        return (PlusState) this.singleThread.mo22968b(new e());
    }

    @Override // p037E0.PlusManager
    /* JADX INFO: renamed from: H1 */
    public void mo1108H1(int id) {
        this.notificationAssistant.mo2084a(id);
    }

    @Override // p037E0.PlusManager
    /* JADX INFO: renamed from: L1 */
    public PlusState mo1109L1() {
        return m1125X1();
    }

    @Override // p037E0.PlusManager
    /* JADX INFO: renamed from: O */
    public LicenseActivationState mo1110O(String key) {
        Intrinsics.m19859f(key, "key");
        return (LicenseActivationState) this.singleThread.mo22968b(new c(key));
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: U1, reason: merged with bridge method [inline-methods] */
    public PlusSettingsImpExData mo44P1() {
        return new PlusSettingsImpExData(m1124W1());
    }

    /* JADX INFO: renamed from: V1 */
    public final PlusState m1123V1() {
        PlusState plusStateMo24366b = this.storage.mo24366b();
        return plusStateMo24366b == null ? this.assistant.getDefaultCachedPlusState() : plusStateMo24366b;
    }

    /* JADX INFO: renamed from: W1 */
    public final String m1124W1() {
        PlusState plusStateM1123V1 = m1123V1();
        if (plusStateM1123V1 instanceof PlusState.BlockedLicense) {
            PlusState plusStateMo24366b = this.storage.mo24366b();
            Intrinsics.m19857d(plusStateMo24366b, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.BlockedLicense");
            return ((PlusState.BlockedLicense) plusStateMo24366b).getLicenseKey();
        }
        if (plusStateM1123V1 instanceof PlusState.PaidSubscription) {
            PlusState plusStateMo24366b2 = this.storage.mo24366b();
            Intrinsics.m19857d(plusStateMo24366b2, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidSubscription");
            return ((PlusState.PaidSubscription) plusStateMo24366b2).getLicenseKey();
        }
        if (plusStateM1123V1 instanceof PlusState.PaidLicense) {
            PlusState plusStateMo24366b3 = this.storage.mo24366b();
            Intrinsics.m19857d(plusStateMo24366b3, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidLicense");
            return ((PlusState.PaidLicense) plusStateMo24366b3).getLicenseKey();
        }
        if (plusStateM1123V1 instanceof PlusState.CachedPaid) {
            PlusState plusStateMo24366b4 = this.storage.mo24366b();
            Intrinsics.m19857d(plusStateMo24366b4, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.CachedPaid");
            return ((PlusState.CachedPaid) plusStateMo24366b4).getLicenseKey();
        }
        if (plusStateM1123V1 instanceof PlusState.PastDueSubscription) {
            PlusState plusStateMo24366b5 = this.storage.mo24366b();
            Intrinsics.m19857d(plusStateMo24366b5, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PastDueSubscription");
            return ((PlusState.PastDueSubscription) plusStateMo24366b5).getLicenseKey();
        }
        if (plusStateM1123V1 instanceof PlusState.ExpiredLicense) {
            PlusState plusStateMo24366b6 = this.storage.mo24366b();
            Intrinsics.m19857d(plusStateMo24366b6, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.ExpiredLicense");
            return ((PlusState.ExpiredLicense) plusStateMo24366b6).getLicenseKey();
        }
        if ((plusStateM1123V1 instanceof PlusState.t) || (plusStateM1123V1 instanceof PlusState.Free) || (plusStateM1123V1 instanceof PlusState.a) || (plusStateM1123V1 instanceof PlusState.Trial) || (plusStateM1123V1 instanceof PlusState.ExpiredTrial) || (plusStateM1123V1 instanceof PlusState.BlockedTrial) || (plusStateM1123V1 instanceof PlusState.d) || (plusStateM1123V1 instanceof PlusState.CachedTrial)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: X1 */
    public final PlusState m1125X1() {
        PlusState plusState = this._state;
        if (plusState != null) {
            return plusState;
        }
        PlusState plusStateM1123V1 = m1123V1();
        this._state = plusStateM1123V1;
        return plusStateM1123V1;
    }

    @Override // p037E0.PlusManager
    /* JADX INFO: renamed from: Y0 */
    public PlusState mo1111Y0(PlusManager.a cacheStrategy, PlusManager.e retryStrategy) {
        Intrinsics.m19859f(cacheStrategy, "cacheStrategy");
        Intrinsics.m19859f(retryStrategy, "retryStrategy");
        return (PlusState) WorkExecutor2.m23010a(this.singleThread, new d(cacheStrategy, retryStrategy)).m23065c();
    }

    /* JADX INFO: renamed from: Y1 */
    public final PlusState m1126Y1(PlusManager.a cacheStrategy, PlusManager.e retryStrategy) {
        PlusState plusStateM1127a2 = m1127a2(cacheStrategy instanceof PlusManager.a.b, retryStrategy);
        if (plusStateM1127a2 != null) {
            m1130d2(plusStateM1127a2);
        }
        if (Intrinsics.m19854a(cacheStrategy, PlusManager.a.C7662a.f922a) || Intrinsics.m19854a(cacheStrategy, PlusManager.a.b.C7663a.f923a)) {
            return m1125X1();
        }
        if (Intrinsics.m19854a(cacheStrategy, PlusManager.a.b.C7664b.f924a)) {
            return plusStateM1127a2 == null ? PlusState.t.f1854e : plusStateM1127a2;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p037E0.PlusManager
    /* JADX INFO: renamed from: Z0 */
    public void mo1112Z0(PlusManager.d listener) {
        Intrinsics.m19859f(listener, "listener");
        synchronized (this.listenersSync) {
            this.listeners.add(listener);
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: a2 */
    public final PlusState m1127a2(boolean resetCache, PlusManager.e retryStrategy) {
        if (resetCache) {
            this.supportedStateFromBackend.m21429g();
        }
        if (!this.supportedStateFromBackend.m21426d()) {
            return null;
        }
        PlusState plusStateM21424b = this.supportedStateFromBackend.m21424b();
        if (!(!Intrinsics.m19854a(plusStateM21424b, PlusState.t.f1854e))) {
            plusStateM21424b = null;
        }
        PlusState plusState = plusStateM21424b;
        if (plusState != null) {
            return plusState;
        }
        if (retryStrategy instanceof PlusManager.e.b) {
            return null;
        }
        if (!(retryStrategy instanceof PlusManager.e.Retry)) {
            throw new NoWhenBranchMatchedException();
        }
        for (int retryCount = ((PlusManager.e.Retry) retryStrategy).getRetryCount(); retryCount > 0; retryCount--) {
            f930o.debug("Failed to get state from backend. Remaining retry count: " + retryCount);
            this.supportedStateFromBackend.m21429g();
            PlusState plusStateM21424b2 = this.supportedStateFromBackend.m21424b();
            if (!(!Intrinsics.m19854a(plusStateM21424b2, PlusState.t.f1854e))) {
                plusStateM21424b2 = null;
            }
            PlusState plusState2 = plusStateM21424b2;
            if (plusState2 != null) {
                return plusState2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b2 */
    public final void m1128b2(PlusState newState) {
        this.storage.mo24365a(newState);
    }

    /* JADX INFO: renamed from: c2 */
    public final void m1129c2(PlusState old, PlusState plusState) {
        if (Intrinsics.m19854a(old, plusState)) {
            return;
        }
        this.bus.mo23020b(Reflection.m19809b(PlusStateChanged.class), new PlusStateChanged(old, plusState));
        boolean z9 = false;
        boolean z10 = (PlusStateExtensions.m1670c(old) || PlusStateExtensions.m1671d(old)) ? false : true;
        boolean zM1670c = PlusStateExtensions.m1670c(plusState);
        boolean zM1671d = PlusStateExtensions.m1671d(plusState);
        boolean z11 = PlusStateExtensions.m1671d(old) && zM1670c;
        boolean z12 = z10 && zM1670c;
        boolean z13 = z10 && zM1671d;
        boolean z14 = (old instanceof PlusState.Trial) && (plusState instanceof PlusState.ExpiredTrial);
        boolean z15 = plusState instanceof PlusState.ExpiredLicense;
        if (((old instanceof PlusState.PaidLicense) || (old instanceof PlusState.PaidSubscription)) && z15) {
            z9 = true;
        }
        if (z11 || z12) {
            this.eventsManager.mo4042b(new EventEntity(EventName.LicenseActivated.getEventName(), EventRefererPage.Background.getTitle()));
        } else if (z13) {
            this.eventsManager.mo4042b(new EventEntity(EventName.TrialLicenseActivated.getEventName(), EventRefererPage.Background.getTitle()));
        } else if (z14) {
            this.eventsManager.mo4042b(new EventEntity(EventName.TrialLicenseExpired.getEventName(), EventRefererPage.Background.getTitle()));
        } else if (z9) {
            this.eventsManager.mo4042b(new EventEntity(EventName.LicenseExpired.getEventName(), EventRefererPage.Background.getTitle()));
        }
        boolean zM1668a = PlusStateExtensions.m1668a(old);
        boolean zM1668a2 = PlusStateExtensions.m1668a(plusState);
        if (zM1668a == zM1668a2) {
            return;
        }
        this.bus.mo23020b(Reflection.m19809b(FunctionalityAvailableStateChanged.class), new FunctionalityAvailableStateChanged(zM1668a, zM1668a2));
    }

    /* JADX INFO: renamed from: d2 */
    public final void m1130d2(PlusState plusState) {
        PlusState plusStateM1123V1 = this._state;
        if (plusStateM1123V1 == null) {
            plusStateM1123V1 = m1123V1();
        }
        this._state = plusState;
        m1128b2(plusState);
        this.notificationAssistant.mo2085b(plusState);
        m1129c2(plusStateM1123V1, plusState);
    }
}
