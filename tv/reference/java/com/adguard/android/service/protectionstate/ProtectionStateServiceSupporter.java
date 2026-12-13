package com.adguard.android.service.protectionstate;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p019C0.OutboundProxy;
import p019C0.OutboundProxyManager;
import p118N0.StateInfo;
import p181U0.SettingsManager;
import p236a1.CurrentProtectionSessionStrategy;
import p323h3.StorageChanged;
import p330i0.IntegrationManager;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b, reason: use source file name */
/* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 C2\u00020\u0001:\u0001;B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u00020$*\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00104\u001a\u00020/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010:\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010<\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00101R\u0018\u0010?\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, m19802d2 = {"Lcom/adguard/android/service/protectionstate/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LC0/d;", "outboundProxyManager", "LU0/a;", "settingsManager", "Li0/c;", "integrationManager", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;LC0/d;LU0/a;Li0/c;Lp2/e;Lp2/M;)V", "LN0/i;", "info", "Lm6/E;", "q", "(LN0/i;)V", "Li0/c$b;", NotificationCompat.CATEGORY_EVENT, "p", "(Li0/c$b;)V", "La1/a$a;", "n", "(La1/a$a;)V", "Li0/c$a;", "o", "(Li0/c$a;)V", "Lh3/b;", "r", "(Lh3/b;)V", "k", "()V", "Lcom/adguard/android/service/protectionstate/c;", "s", "(LN0/i;)Lcom/adguard/android/service/protectionstate/c;", "a", "Landroid/content/Context;", "b", "LC0/d;", "c", "LU0/a;", DateTokenConverter.CONVERTER_KEY, "Li0/c;", "Lp2/K;", "e", "Lp2/K;", "m", "()Lp2/K;", "singleThread", "Lcom/adguard/android/service/protectionstate/a;", "f", "Lcom/adguard/android/service/protectionstate/a;", "l", "()Lcom/adguard/android/service/protectionstate/a;", "pausedTimerEventTracker", "g", "singleThreadToApplyChanges", "h", "La1/a$a;", "dataChangedEvent", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/service/protectionstate/c;", "currentServiceState", "j", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProtectionStateServiceSupporter {

    /* JADX INFO: renamed from: k */
    public static final Logger2 f9506k = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ProtectionStateServiceSupporter.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PausedTimerEventTracker pausedTimerEventTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadToApplyChanges;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public CurrentProtectionSessionStrategy.DataChanged dataChangedEvent;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public State2 currentServiceState;

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$a */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m10900t(stateInfo);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10900t(StateInfo p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m10897q(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$b */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<IntegrationManager.IntegrationWorkStateSynchronizedEvent, Unit> {
        public b(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onIntegrationWorkStateSynchronizedEvent", "onIntegrationWorkStateSynchronizedEvent(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationWorkStateSynchronizedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IntegrationManager.IntegrationWorkStateSynchronizedEvent integrationWorkStateSynchronizedEvent) {
            m10901t(integrationWorkStateSynchronizedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10901t(IntegrationManager.IntegrationWorkStateSynchronizedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m10896p(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$c */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<CurrentProtectionSessionStrategy.DataChanged, Unit> {
        public c(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onCurrentSessionDataChanged", "onCurrentSessionDataChanged(Lcom/adguard/android/management/statistics/reduce/strategy/CurrentProtectionSessionStrategy$DataChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CurrentProtectionSessionStrategy.DataChanged dataChanged) {
            m10902t(dataChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10902t(CurrentProtectionSessionStrategy.DataChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m10894n(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$d */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<IntegrationManager.IntegrationEnabledStateSynchronizedEvent, Unit> {
        public d(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onIntegrationEnabledStateSynchronizedEvent", "onIntegrationEnabledStateSynchronizedEvent(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationEnabledStateSynchronizedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IntegrationManager.IntegrationEnabledStateSynchronizedEvent integrationEnabledStateSynchronizedEvent) {
            m10903t(integrationEnabledStateSynchronizedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10903t(IntegrationManager.IntegrationEnabledStateSynchronizedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m10895o(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$e */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public e(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m10904t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10904t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m10898r(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$f */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final f f9516e = new f();

        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.f9506k.info("The 'Protection state service' supporter is initialized");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$h */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9517a;

        static {
            int[] iArr = new int[StateInfo.d.values().length];
            try {
                iArr[StateInfo.d.Starting.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateInfo.d.Started.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateInfo.d.Restarting.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateInfo.d.Stopped.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateInfo.d.Paused.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f9517a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$i */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CurrentProtectionSessionStrategy.DataChanged f9519i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(CurrentProtectionSessionStrategy.DataChanged dataChanged) {
            super(0);
            this.f9519i = dataChanged;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.f9506k.info("Request 'Current protection session data changed' received");
            ProtectionStateServiceSupporter.this.dataChangedEvent = this.f9519i;
            ProtectionStateServiceSupporter.this.m10891k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$j */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Unit> {
        public j() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.this.m10891k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$k */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Unit> {
        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.this.m10891k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$l */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f9522e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateServiceSupporter f9523i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(StateInfo stateInfo, ProtectionStateServiceSupporter protectionStateServiceSupporter) {
            super(0);
            this.f9522e = stateInfo;
            this.f9523i = protectionStateServiceSupporter;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.f9506k.info("Request 'Protection manager state changed' received, info: " + this.f9522e);
            ProtectionStateServiceSupporter protectionStateServiceSupporter = this.f9523i;
            protectionStateServiceSupporter.currentServiceState = protectionStateServiceSupporter.m10899s(this.f9522e);
            this.f9523i.m10891k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$m */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StorageChanged f9524e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateServiceSupporter f9525i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(StorageChanged storageChanged, ProtectionStateServiceSupporter protectionStateServiceSupporter) {
            super(0);
            this.f9524e = storageChanged;
            this.f9525i = protectionStateServiceSupporter;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f9524e.getStorageKey() == StorageKey2.OutboundProxyEnabled || this.f9524e.getStorageKey() == StorageKey2.SelectedProxyId || this.f9524e.getStorageKey() == StorageKey2.IntegrationEnabled) {
                this.f9525i.m10891k();
            }
        }
    }

    public ProtectionStateServiceSupporter(Context context, OutboundProxyManager outboundProxyManager, SettingsManager settingsManager, IntegrationManager integrationManager, Bus bus, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(outboundProxyManager, "outboundProxyManager");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(integrationManager, "integrationManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.outboundProxyManager = outboundProxyManager;
        this.settingsManager = settingsManager;
        this.integrationManager = integrationManager;
        this.singleThread = threading.mo22973b("protection-state-foreground-service");
        this.pausedTimerEventTracker = new PausedTimerEventTracker();
        SerialWorkExecutor serialWorkExecutorMo22973b = threading.mo22973b("protection-state-service-supporter");
        this.singleThreadToApplyChanges = serialWorkExecutorMo22973b;
        this.currentServiceState = State2.i.f9542e;
        bus.mo23021c(Reflection.m19809b(StateInfo.class), false, false, true, new a(this));
        bus.mo23021c(Reflection.m19809b(IntegrationManager.IntegrationWorkStateSynchronizedEvent.class), false, false, true, new b(this));
        bus.mo23021c(Reflection.m19809b(CurrentProtectionSessionStrategy.DataChanged.class), false, false, true, new c(this));
        bus.mo23021c(Reflection.m19809b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent.class), false, false, true, new d(this));
        bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new e(this));
        serialWorkExecutorMo22973b.mo22949a(f.f9516e);
    }

    /* JADX INFO: renamed from: k */
    public final void m10891k() {
        String name;
        if (!this.settingsManager.mo6449e1()) {
            f9506k.info("The application is not configured, so we don't need to start the service");
            return;
        }
        boolean zMo15576u1 = this.integrationManager.mo15576u1();
        OutboundProxy outboundProxyMo518E0 = this.outboundProxyManager.mo518E0();
        String str = (outboundProxyMo518E0 == null || (name = outboundProxyMo518E0.getName()) == null || !(zMo15576u1 ^ true)) ? null : name;
        boolean zMo521s = this.outboundProxyManager.mo521s();
        State2 state2 = this.currentServiceState;
        if (Intrinsics.m19854a(state2, State2.h.f9541e) || Intrinsics.m19854a(state2, State2.g.f9540e) || Intrinsics.m19854a(state2, State2.f.f9539e) || Intrinsics.m19854a(state2, State2.c.f9536e) || (state2 instanceof State2.PausedTimer) || Intrinsics.m19854a(state2, State2.d.f9537e)) {
            ProtectionStateForegroundService.INSTANCE.m10866s(this.context, this.currentServiceState, this.dataChangedEvent, str, zMo521s, zMo15576u1);
        } else if (Intrinsics.m19854a(state2, State2.i.f9542e)) {
            ProtectionStateForegroundService.INSTANCE.m10867t(this.context, this.currentServiceState);
        }
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final PausedTimerEventTracker getPausedTimerEventTracker() {
        return this.pausedTimerEventTracker;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final SerialWorkExecutor getSingleThread() {
        return this.singleThread;
    }

    /* JADX INFO: renamed from: n */
    public final void m10894n(CurrentProtectionSessionStrategy.DataChanged event) {
        this.singleThreadToApplyChanges.mo22949a(new i(event));
    }

    /* JADX INFO: renamed from: o */
    public final void m10895o(IntegrationManager.IntegrationEnabledStateSynchronizedEvent event) {
        this.singleThreadToApplyChanges.mo22949a(new j());
    }

    /* JADX INFO: renamed from: p */
    public final void m10896p(IntegrationManager.IntegrationWorkStateSynchronizedEvent event) {
        this.singleThreadToApplyChanges.mo22949a(new k());
    }

    /* JADX INFO: renamed from: q */
    public final void m10897q(StateInfo info) {
        this.singleThreadToApplyChanges.mo22949a(new l(info, this));
    }

    /* JADX INFO: renamed from: r */
    public final void m10898r(StorageChanged event) {
        this.singleThreadToApplyChanges.mo22949a(new m(event, this));
    }

    /* JADX INFO: renamed from: s */
    public final State2 m10899s(StateInfo stateInfo) {
        int i9 = h.f9517a[stateInfo.getState().ordinal()];
        if (i9 == 1) {
            return State2.h.f9541e;
        }
        if (i9 == 2) {
            return State2.g.f9540e;
        }
        if (i9 == 3) {
            return State2.f.f9539e;
        }
        if (i9 == 4) {
            return State2.i.f9542e;
        }
        if (i9 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        StateInfo.c pauseReason = stateInfo.getPauseReason();
        if (stateInfo.getCause() == StateInfo.b.VpnServiceRevoked) {
            return State2.d.f9537e;
        }
        return pauseReason instanceof StateInfo.c.Timer ? new State2.PausedTimer(((StateInfo.c.Timer) pauseReason).getDuration()) : State2.c.f9536e;
    }
}
