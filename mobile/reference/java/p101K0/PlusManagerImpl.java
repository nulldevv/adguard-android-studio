package p101K0;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import ch.qos.logback.core.spi.ComponentTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p042E1.PlusSettingsStorage;
import p094J3.EventEntity2;
import p094J3.EventsManager;
import p121M0.PlusStateExtensions;
import p131N0.FunctionalityAvailableStateChanged;
import p131N0.LicenseActivationState;
import p131N0.PlusManagerBackendSupporter;
import p131N0.PlusManagerNotificationAssistant;
import p131N0.PlusState;
import p131N0.PlusStateChanged;
import p287c0.PlusSettingsImpExData;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p488t7.InterfaceC10177a;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K0.b, reason: use source file name */
/* JADX INFO: compiled from: PlusManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 k2\u00020\u0001:\u0002lmB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u0004\u0018\u00010\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0014H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b+\u0010\u0016J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\u001bH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0014H\u0016¢\u0006\u0004\b0\u0010*J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00182\u0006\u00104\u001a\u000201H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00182\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00182\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00182\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020?0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00140]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR$\u0010g\u001a\u00020\u00142\u0006\u0010d\u001a\u00020\u00148B@BX\u0082\u000e¢\u0006\f\u001a\u0004\be\u0010*\"\u0004\bf\u0010\u001aR$\u0010j\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00148B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bh\u0010*\"\u0004\bi\u0010\u001a¨\u0006n"}, m34209d2 = {"LK0/b;", "LK0/a;", "LE1/L;", "storage", "LN0/g;", "backendSupporter", "LN0/i;", "notificationAssistant", "LJ3/t;", "eventsManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(LE1/L;LN0/g;LN0/i;LJ3/t;Lm3/e;Lm3/N;)V", "LK0/a$a;", "cacheStrategy", "LK0/a$e;", "retryStrategy", "LN0/k;", "o7", "(LK0/a$a;LK0/a$e;)LN0/k;", "newState", "Le7/E;", "fa", "(LN0/k;)V", "", "licenseKey", "O2", "(Ljava/lang/String;)V", "", "resetCache", "T9", "(ZLK0/a$e;)LN0/k;", "old", "new", "wb", "(LN0/k;LN0/k;)V", "s6", "()Ljava/lang/String;", "cb", "()LN0/k;", "l7", Action.KEY_ATTRIBUTE, "LN0/f;", "Y1", "(Ljava/lang/String;)LN0/f;", "V4", "Lc0/a;", "S2", "()Lc0/a;", "params", "e2", "(Lc0/a;)V", "LK0/c;", "plusSettings", "z6", "(LK0/c;)V", "", "id", "Ha", "(I)V", "LK0/a$d;", "listener", "x9", "(LK0/a$d;)V", "c", "LE1/L;", DateTokenConverter.CONVERTER_KEY, "LN0/g;", "e", "LN0/i;", "f", "LJ3/t;", "g", "Lm3/e;", "Lm3/L;", "h", "Lm3/L;", "singleThread", "LK0/b$a;", IntegerTokenConverter.CONVERTER_KEY, "LK0/b$a;", "assistant", "", "j", "Ljava/lang/Object;", "listenersSync", "", "k", "Ljava/util/List;", "listeners", "Lj3/a;", "l", "Lj3/a;", "supportedStateFromBackend", "m", "LN0/k;", "_state", "value", "A5", "setCachedState", "cachedState", "N6", "xb", "state", "n", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlusManagerImpl implements PlusManager {

    /* JADX INFO: renamed from: o */
    public static final Logger2 f5934o = LoggerFactory.f756a.m1215b(Reflection.m34216b(PlusManagerImpl.class));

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

    /* JADX INFO: renamed from: K0.b$a */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LK0/b$a;", "", "LN0/k;", "defaultCachedPlusState", "<init>", "(LN0/k;)V", "a", "LN0/k;", "()LN0/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            Intrinsics3.m34267g(defaultCachedPlusState, "defaultCachedPlusState");
            this.defaultCachedPlusState = defaultCachedPlusState;
        }

        public /* synthetic */ a(PlusState plusState, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? PlusState.t.f7274e : plusState);
        }
    }

    /* JADX INFO: renamed from: K0.b$c */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/f;", "a", "()LN0/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<LicenseActivationState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5948i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f5948i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseActivationState invoke() {
            LicenseActivationState licenseActivationStateMo8272Y1 = PlusManagerImpl.this.backendSupporter.mo8272Y1(this.f5948i);
            PlusManagerImpl plusManagerImpl = PlusManagerImpl.this;
            if (licenseActivationStateMo8272Y1 instanceof LicenseActivationState.Success) {
                PlusManagerImpl.m7022C7(plusManagerImpl, PlusManager.a.b.C10939a.f5927a, null, 2, null);
            }
            return licenseActivationStateMo8272Y1;
        }
    }

    /* JADX INFO: renamed from: K0.b$d */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PlusSettingsImpExData f5950i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PlusSettingsImpExData plusSettingsImpExData) {
            super(0);
            this.f5950i = plusSettingsImpExData;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PlusManagerImpl.this.m7031O2(this.f5950i.getLicenseKey());
        }
    }

    /* JADX INFO: renamed from: K0.b$e */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PlusSettings f5952i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PlusSettings plusSettings) {
            super(0);
            this.f5952i = plusSettings;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PlusManagerImpl.this.m7031O2(this.f5952i.getLicenseKey());
        }
    }

    /* JADX INFO: renamed from: K0.b$f */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/k;", "a", "()LN0/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<PlusState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PlusManager.a f5954i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ PlusManager.e f5955j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(PlusManager.a aVar, PlusManager.e eVar) {
            super(0);
            this.f5954i = aVar;
            this.f5955j = eVar;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlusState invoke() {
            return PlusManagerImpl.this.m7036o7(this.f5954i, this.f5955j);
        }
    }

    /* JADX INFO: renamed from: K0.b$g */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/k;", "a", "()LN0/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<PlusState> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlusState invoke() {
            boolean zMo8274b = PlusManagerImpl.this.backendSupporter.mo8274b();
            if (!zMo8274b) {
                PlusManagerImpl.this.bus.mo35001a(Reflection.m34216b(PlusManager.c.class), PlusManager.c.f5929a);
            }
            if (zMo8274b) {
                Object obj = PlusManagerImpl.this.listenersSync;
                PlusManagerImpl plusManagerImpl = PlusManagerImpl.this;
                synchronized (obj) {
                    try {
                        Iterator it = plusManagerImpl.listeners.iterator();
                        while (it.hasNext()) {
                            ((PlusManager.d) it.next()).mo7020z();
                        }
                        Unit unit = Unit.f31232a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return PlusManagerImpl.m7022C7(PlusManagerImpl.this, zMo8274b ? PlusManager.a.b.C10939a.f5927a : PlusManager.a.C10938a.f5926a, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: K0.b$h */
    /* JADX INFO: compiled from: PlusManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/k;", "a", "()LN0/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<PlusState> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlusState invoke() {
            return PlusManagerImpl.this.backendSupporter.mo8273a(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlusManagerImpl(PlusSettingsStorage storage, PlusManagerBackendSupporter backendSupporter, PlusManagerNotificationAssistant notificationAssistant, EventsManager eventsManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(backendSupporter, "backendSupporter");
        Intrinsics3.m34267g(notificationAssistant, "notificationAssistant");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.storage = storage;
        this.backendSupporter = backendSupporter;
        this.notificationAssistant = notificationAssistant;
        this.eventsManager = eventsManager;
        this.bus = bus;
        this.singleThread = threading.mo34954b("plus-manager");
        this.assistant = new a(null, 1, 0 == true ? 1 : 0);
        this.listenersSync = new Object();
        this.listeners = new ArrayList();
        this.supportedStateFromBackend = new CacheBox<>(new CacheExpire.a(ComponentTracker.DEFAULT_TIMEOUT), false, false, new h(), 6, null);
    }

    /* JADX INFO: renamed from: C7 */
    public static /* synthetic */ PlusState m7022C7(PlusManagerImpl plusManagerImpl, PlusManager.a aVar, PlusManager.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = PlusManager.a.C10938a.f5926a;
        }
        if ((i10 & 2) != 0) {
            eVar = PlusManager.e.b.f5931b;
        }
        return plusManagerImpl.m7036o7(aVar, eVar);
    }

    /* JADX INFO: renamed from: A5 */
    public final PlusState m7029A5() {
        PlusState plusStateMo2339b = this.storage.mo2339b();
        return plusStateMo2339b == null ? this.assistant.getDefaultCachedPlusState() : plusStateMo2339b;
    }

    @Override // p101K0.PlusManager
    /* JADX INFO: renamed from: Ha */
    public void mo7012Ha(int id) {
        this.notificationAssistant.mo8297b(id);
    }

    /* JADX INFO: renamed from: N6 */
    public final PlusState m7030N6() {
        PlusState plusState = this._state;
        if (plusState != null) {
            return plusState;
        }
        PlusState plusStateM7029A5 = m7029A5();
        this._state = plusStateM7029A5;
        return plusStateM7029A5;
    }

    /* JADX INFO: renamed from: O2 */
    public final void m7031O2(String licenseKey) {
        if (licenseKey != null) {
            this.backendSupporter.mo8272Y1(licenseKey);
            this.supportedStateFromBackend.m33058g();
        }
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: S2, reason: merged with bridge method [inline-methods] */
    public PlusSettingsImpExData mo1066sb() {
        return new PlusSettingsImpExData(m7037s6());
    }

    /* JADX INFO: renamed from: T9 */
    public final PlusState m7033T9(boolean resetCache, PlusManager.e retryStrategy) {
        if (resetCache) {
            this.supportedStateFromBackend.m33058g();
        }
        if (!this.supportedStateFromBackend.m33055d()) {
            return null;
        }
        PlusState plusStateM33053b = this.supportedStateFromBackend.m33053b();
        if (!(!Intrinsics3.m34262b(plusStateM33053b, PlusState.t.f7274e))) {
            plusStateM33053b = null;
        }
        PlusState plusState = plusStateM33053b;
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
            f5934o.debug("Failed to get state from backend. Remaining retry count: " + retryCount);
            this.supportedStateFromBackend.m33058g();
            PlusState plusStateM33053b2 = this.supportedStateFromBackend.m33053b();
            if (!(!Intrinsics3.m34262b(plusStateM33053b2, PlusState.t.f7274e))) {
                plusStateM33053b2 = null;
            }
            PlusState plusState2 = plusStateM33053b2;
            if (plusState2 != null) {
                return plusState2;
            }
        }
        return null;
    }

    @Override // p101K0.PlusManager
    /* JADX INFO: renamed from: V4 */
    public PlusState mo7013V4() {
        return (PlusState) this.singleThread.mo34949b(new g());
    }

    @Override // p101K0.PlusManager
    /* JADX INFO: renamed from: Y1 */
    public LicenseActivationState mo7014Y1(String key) {
        Intrinsics3.m34267g(key, "key");
        return (LicenseActivationState) this.singleThread.mo34949b(new c(key));
    }

    @Override // p101K0.PlusManager
    /* JADX INFO: renamed from: cb */
    public PlusState mo7015cb() {
        return m7030N6();
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: e2, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(PlusSettingsImpExData params) {
        Intrinsics3.m34267g(params, "params");
        this.singleThread.mo34949b(new d(params));
    }

    /* JADX INFO: renamed from: fa */
    public final void m7035fa(PlusState newState) {
        this.storage.mo2338a(newState);
    }

    @Override // p101K0.PlusManager
    /* JADX INFO: renamed from: l7 */
    public PlusState mo7016l7(PlusManager.a cacheStrategy, PlusManager.e retryStrategy) {
        Intrinsics3.m34267g(cacheStrategy, "cacheStrategy");
        Intrinsics3.m34267g(retryStrategy, "retryStrategy");
        return (PlusState) WorkExecutor2.m34992a(this.singleThread, new f(cacheStrategy, retryStrategy)).m35048c();
    }

    /* JADX INFO: renamed from: o7 */
    public final PlusState m7036o7(PlusManager.a cacheStrategy, PlusManager.e retryStrategy) {
        PlusState plusStateM7033T9 = m7033T9(cacheStrategy instanceof PlusManager.a.b, retryStrategy);
        if (plusStateM7033T9 != null) {
            m7039xb(plusStateM7033T9);
        }
        if (Intrinsics3.m34262b(cacheStrategy, PlusManager.a.C10938a.f5926a) || Intrinsics3.m34262b(cacheStrategy, PlusManager.a.b.C10939a.f5927a)) {
            return m7030N6();
        }
        if (Intrinsics3.m34262b(cacheStrategy, PlusManager.a.b.C10940b.f5928a)) {
            return plusStateM7033T9 == null ? PlusState.t.f7274e : plusStateM7033T9;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: s6 */
    public final String m7037s6() {
        PlusState plusStateM7029A5 = m7029A5();
        if (plusStateM7029A5 instanceof PlusState.BlockedLicense) {
            PlusState plusStateMo2339b = this.storage.mo2339b();
            Intrinsics3.m34265e(plusStateMo2339b, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.BlockedLicense");
            return ((PlusState.BlockedLicense) plusStateMo2339b).getLicenseKey();
        }
        if (plusStateM7029A5 instanceof PlusState.PaidSubscription) {
            PlusState plusStateMo2339b2 = this.storage.mo2339b();
            Intrinsics3.m34265e(plusStateMo2339b2, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidSubscription");
            return ((PlusState.PaidSubscription) plusStateMo2339b2).getLicenseKey();
        }
        if (plusStateM7029A5 instanceof PlusState.PaidLicense) {
            PlusState plusStateMo2339b3 = this.storage.mo2339b();
            Intrinsics3.m34265e(plusStateMo2339b3, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidLicense");
            return ((PlusState.PaidLicense) plusStateMo2339b3).getLicenseKey();
        }
        if (plusStateM7029A5 instanceof PlusState.CachedPaid) {
            PlusState plusStateMo2339b4 = this.storage.mo2339b();
            Intrinsics3.m34265e(plusStateMo2339b4, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.CachedPaid");
            return ((PlusState.CachedPaid) plusStateMo2339b4).getLicenseKey();
        }
        if (plusStateM7029A5 instanceof PlusState.PastDueSubscription) {
            PlusState plusStateMo2339b5 = this.storage.mo2339b();
            Intrinsics3.m34265e(plusStateMo2339b5, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PastDueSubscription");
            return ((PlusState.PastDueSubscription) plusStateMo2339b5).getLicenseKey();
        }
        if (plusStateM7029A5 instanceof PlusState.ExpiredLicense) {
            PlusState plusStateMo2339b6 = this.storage.mo2339b();
            Intrinsics3.m34265e(plusStateMo2339b6, "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.ExpiredLicense");
            return ((PlusState.ExpiredLicense) plusStateMo2339b6).getLicenseKey();
        }
        if ((plusStateM7029A5 instanceof PlusState.t) || (plusStateM7029A5 instanceof PlusState.Free) || (plusStateM7029A5 instanceof PlusState.a) || (plusStateM7029A5 instanceof PlusState.Trial) || (plusStateM7029A5 instanceof PlusState.ExpiredTrial) || (plusStateM7029A5 instanceof PlusState.BlockedTrial) || (plusStateM7029A5 instanceof PlusState.d) || (plusStateM7029A5 instanceof PlusState.CachedTrial)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: wb */
    public final void m7038wb(PlusState old, PlusState plusState) {
        if (Intrinsics3.m34262b(old, plusState)) {
            return;
        }
        this.bus.mo35001a(Reflection.m34216b(PlusStateChanged.class), new PlusStateChanged(old, plusState));
        boolean z9 = false;
        boolean z10 = (PlusStateExtensions.m7808c(old) || PlusStateExtensions.m7809d(old)) ? false : true;
        boolean zM7808c = PlusStateExtensions.m7808c(plusState);
        boolean zM7809d = PlusStateExtensions.m7809d(plusState);
        boolean z11 = PlusStateExtensions.m7809d(old) && zM7808c;
        boolean z12 = z10 && zM7808c;
        boolean z13 = z10 && zM7809d;
        boolean z14 = (old instanceof PlusState.Trial) && (plusState instanceof PlusState.ExpiredTrial);
        boolean z15 = plusState instanceof PlusState.ExpiredLicense;
        if (((old instanceof PlusState.PaidLicense) || (old instanceof PlusState.PaidSubscription)) && z15) {
            z9 = true;
        }
        if (z11 || z12) {
            this.eventsManager.mo6794c(new EventEntity2(EventName2.LicenseActivated.getEventName(), EventRefererPage.Background.getTitle()));
        } else if (z13) {
            this.eventsManager.mo6794c(new EventEntity2(EventName2.TrialLicenseActivated.getEventName(), EventRefererPage.Background.getTitle()));
        } else if (z14) {
            this.eventsManager.mo6794c(new EventEntity2(EventName2.TrialLicenseExpired.getEventName(), EventRefererPage.Background.getTitle()));
        } else if (z9) {
            this.eventsManager.mo6794c(new EventEntity2(EventName2.LicenseExpired.getEventName(), EventRefererPage.Background.getTitle()));
        }
        boolean zM7806a = PlusStateExtensions.m7806a(old);
        boolean zM7806a2 = PlusStateExtensions.m7806a(plusState);
        if (zM7806a == zM7806a2) {
            return;
        }
        this.bus.mo35001a(Reflection.m34216b(FunctionalityAvailableStateChanged.class), new FunctionalityAvailableStateChanged(zM7806a, zM7806a2));
    }

    @Override // p101K0.PlusManager
    /* JADX INFO: renamed from: x9 */
    public void mo7017x9(PlusManager.d listener) {
        Intrinsics3.m34267g(listener, "listener");
        synchronized (this.listenersSync) {
            this.listeners.add(listener);
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: xb */
    public final void m7039xb(PlusState plusState) {
        PlusState plusStateM7029A5 = this._state;
        if (plusStateM7029A5 == null) {
            plusStateM7029A5 = m7029A5();
        }
        this._state = plusState;
        m7035fa(plusState);
        this.notificationAssistant.mo8296a(plusState);
        m7038wb(plusStateM7029A5, plusState);
    }

    @Override // p101K0.PlusManager
    /* JADX INFO: renamed from: z6 */
    public void mo7018z6(PlusSettings plusSettings) {
        Intrinsics3.m34267g(plusSettings, "plusSettings");
        this.singleThread.mo34949b(new e(plusSettings));
    }
}
