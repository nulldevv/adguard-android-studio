package com.adguard.android.service.protectionstate;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p191T0.StateInfo;
import p262a1.SettingsManager;
import p320e4.StorageChanged;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p339g1.CurrentProtectionSessionStrategy;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p415n0.IntegrationManager;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b, reason: use source file name */
/* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 C2\u00020\u0001:\u0001;B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u00020$*\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00104\u001a\u00020/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010:\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010<\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00101R\u0018\u0010?\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LI0/d;", "outboundProxyManager", "La1/a;", "settingsManager", "Ln0/b;", "integrationManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LI0/d;La1/a;Ln0/b;Lm3/e;Lm3/N;)V", "LT0/i;", "info", "Le7/E;", "q", "(LT0/i;)V", "Ln0/b$b;", NotificationCompat.CATEGORY_EVENT, "p", "(Ln0/b$b;)V", "Lg1/a$a;", "n", "(Lg1/a$a;)V", "Ln0/b$a;", "o", "(Ln0/b$a;)V", "Le4/b;", "r", "(Le4/b;)V", "k", "()V", "Lcom/adguard/android/service/protectionstate/c;", "s", "(LT0/i;)Lcom/adguard/android/service/protectionstate/c;", "a", "Landroid/content/Context;", "b", "LI0/d;", "c", "La1/a;", DateTokenConverter.CONVERTER_KEY, "Ln0/b;", "Lm3/L;", "e", "Lm3/L;", "m", "()Lm3/L;", "singleThread", "Lcom/adguard/android/service/protectionstate/a;", "f", "Lcom/adguard/android/service/protectionstate/a;", "l", "()Lcom/adguard/android/service/protectionstate/a;", "pausedTimerEventTracker", "g", "singleThreadToApplyChanges", "h", "Lg1/a$a;", "dataChangedEvent", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/service/protectionstate/c;", "currentServiceState", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtectionStateServiceSupporter {

    /* JADX INFO: renamed from: k */
    public static final Logger2 f15889k = LoggerFactory.f756a.m1215b(Reflection.m34216b(ProtectionStateServiceSupporter.class));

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
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17021b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m17018q(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m17021b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$b */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<IntegrationManager.IntegrationWorkStateSynchronizedEvent, Unit> {
        public b(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onIntegrationWorkStateSynchronizedEvent", "onIntegrationWorkStateSynchronizedEvent(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationWorkStateSynchronizedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17022b(IntegrationManager.IntegrationWorkStateSynchronizedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m17017p(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IntegrationManager.IntegrationWorkStateSynchronizedEvent integrationWorkStateSynchronizedEvent) {
            m17022b(integrationWorkStateSynchronizedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$c */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<CurrentProtectionSessionStrategy.DataChanged, Unit> {
        public c(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onCurrentSessionDataChanged", "onCurrentSessionDataChanged(Lcom/adguard/android/management/statistics/reduce/strategy/CurrentProtectionSessionStrategy$DataChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17023b(CurrentProtectionSessionStrategy.DataChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m17015n(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CurrentProtectionSessionStrategy.DataChanged dataChanged) {
            m17023b(dataChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$d */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<IntegrationManager.IntegrationEnabledStateSynchronizedEvent, Unit> {
        public d(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onIntegrationEnabledStateSynchronizedEvent", "onIntegrationEnabledStateSynchronizedEvent(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationEnabledStateSynchronizedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17024b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m17016o(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IntegrationManager.IntegrationEnabledStateSynchronizedEvent integrationEnabledStateSynchronizedEvent) {
            m17024b(integrationEnabledStateSynchronizedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$e */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public e(Object obj) {
            super(1, obj, ProtectionStateServiceSupporter.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17025b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ProtectionStateServiceSupporter) this.receiver).m17019r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m17025b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$f */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final f f15899e = new f();

        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.f15889k.info("The 'Protection state service' supporter is initialized");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$h */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15900a;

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
            f15900a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$i */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CurrentProtectionSessionStrategy.DataChanged f15902i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(CurrentProtectionSessionStrategy.DataChanged dataChanged) {
            super(0);
            this.f15902i = dataChanged;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.f15889k.info("Request 'Current protection session data changed' received");
            ProtectionStateServiceSupporter.this.dataChangedEvent = this.f15902i;
            ProtectionStateServiceSupporter.this.m17012k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$j */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {
        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.this.m17012k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$k */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.this.m17012k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$l */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f15905e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateServiceSupporter f15906i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(StateInfo stateInfo, ProtectionStateServiceSupporter protectionStateServiceSupporter) {
            super(0);
            this.f15905e = stateInfo;
            this.f15906i = protectionStateServiceSupporter;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionStateServiceSupporter.f15889k.info("Request 'Protection manager state changed' received, info: " + this.f15905e);
            ProtectionStateServiceSupporter protectionStateServiceSupporter = this.f15906i;
            protectionStateServiceSupporter.currentServiceState = protectionStateServiceSupporter.m17020s(this.f15905e);
            this.f15906i.m17012k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.b$m */
    /* JADX INFO: compiled from: ProtectionStateServiceSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StorageChanged f15907e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateServiceSupporter f15908i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(StorageChanged storageChanged, ProtectionStateServiceSupporter protectionStateServiceSupporter) {
            super(0);
            this.f15907e = storageChanged;
            this.f15908i = protectionStateServiceSupporter;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f15907e.getStorageKey() == StorageKey2.OutboundProxyEnabled || this.f15907e.getStorageKey() == StorageKey2.SelectedProxyId || this.f15907e.getStorageKey() == StorageKey2.IntegrationEnabled) {
                this.f15908i.m17012k();
            }
        }
    }

    public ProtectionStateServiceSupporter(Context context, OutboundProxyManager outboundProxyManager, SettingsManager settingsManager, IntegrationManager integrationManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.outboundProxyManager = outboundProxyManager;
        this.settingsManager = settingsManager;
        this.integrationManager = integrationManager;
        this.singleThread = threading.mo34954b("protection-state-foreground-service");
        this.pausedTimerEventTracker = new PausedTimerEventTracker();
        SerialWorkExecutor serialWorkExecutorMo34954b = threading.mo34954b("protection-state-service-supporter");
        this.singleThreadToApplyChanges = serialWorkExecutorMo34954b;
        this.currentServiceState = State2.i.f15925e;
        bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new a(this));
        bus.mo35002b(Reflection.m34216b(IntegrationManager.IntegrationWorkStateSynchronizedEvent.class), false, false, true, new b(this));
        bus.mo35002b(Reflection.m34216b(CurrentProtectionSessionStrategy.DataChanged.class), false, false, true, new c(this));
        bus.mo35002b(Reflection.m34216b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent.class), false, false, true, new d(this));
        bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new e(this));
        serialWorkExecutorMo34954b.mo34931d(f.f15899e);
    }

    /* JADX INFO: renamed from: k */
    public final void m17012k() {
        String name;
        if (!this.settingsManager.mo14294r7()) {
            f15889k.info("The application is not configured, so we don't need to start the service");
            return;
        }
        boolean zMo35322A8 = this.integrationManager.mo35322A8();
        OutboundProxy outboundProxyMo4578h5 = this.outboundProxyManager.mo4578h5();
        String str = (outboundProxyMo4578h5 == null || (name = outboundProxyMo4578h5.getName()) == null || !(zMo35322A8 ^ true)) ? null : name;
        boolean zMo4575f0 = this.outboundProxyManager.mo4575f0();
        State2 state2 = this.currentServiceState;
        if (Intrinsics3.m34262b(state2, State2.h.f15924e) || Intrinsics3.m34262b(state2, State2.g.f15923e) || Intrinsics3.m34262b(state2, State2.f.f15922e) || Intrinsics3.m34262b(state2, State2.c.f15919e) || (state2 instanceof State2.PausedTimer) || Intrinsics3.m34262b(state2, State2.d.f15920e)) {
            ProtectionStateForegroundService.INSTANCE.m16987s(this.context, this.currentServiceState, this.dataChangedEvent, str, zMo4575f0, zMo35322A8);
        } else if (Intrinsics3.m34262b(state2, State2.i.f15925e)) {
            ProtectionStateForegroundService.INSTANCE.m16988t(this.context, this.currentServiceState);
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
    public final void m17015n(CurrentProtectionSessionStrategy.DataChanged event) {
        this.singleThreadToApplyChanges.mo34931d(new i(event));
    }

    /* JADX INFO: renamed from: o */
    public final void m17016o(IntegrationManager.IntegrationEnabledStateSynchronizedEvent event) {
        this.singleThreadToApplyChanges.mo34931d(new j());
    }

    /* JADX INFO: renamed from: p */
    public final void m17017p(IntegrationManager.IntegrationWorkStateSynchronizedEvent event) {
        this.singleThreadToApplyChanges.mo34931d(new k());
    }

    /* JADX INFO: renamed from: q */
    public final void m17018q(StateInfo info) {
        this.singleThreadToApplyChanges.mo34931d(new l(info, this));
    }

    /* JADX INFO: renamed from: r */
    public final void m17019r(StorageChanged event) {
        this.singleThreadToApplyChanges.mo34931d(new m(event, this));
    }

    /* JADX INFO: renamed from: s */
    public final State2 m17020s(StateInfo stateInfo) {
        int i10 = h.f15900a[stateInfo.getState().ordinal()];
        if (i10 == 1) {
            return State2.h.f15924e;
        }
        if (i10 == 2) {
            return State2.g.f15923e;
        }
        if (i10 == 3) {
            return State2.f.f15922e;
        }
        if (i10 == 4) {
            return State2.i.f15925e;
        }
        if (i10 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        StateInfo.c pauseReason = stateInfo.getPauseReason();
        if (stateInfo.getCause() == StateInfo.b.VpnServiceRevoked) {
            return State2.d.f15920e;
        }
        return pauseReason instanceof StateInfo.c.Timer ? new State2.PausedTimer(((StateInfo.c.Timer) pauseReason).getDuration()) : State2.c.f15919e;
    }
}
