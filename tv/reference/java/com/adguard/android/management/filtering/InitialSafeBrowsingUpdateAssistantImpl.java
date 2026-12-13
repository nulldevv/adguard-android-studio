package com.adguard.android.management.filtering;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import p009B.InitialSafeBrowsingUpdateAssistant;
import p016B6.InterfaceC0107a;
import p075I2.ConnectivityStateChanged;
import p075I2.InternetState;
import p138P2.UpdateState;
import p181U0.SettingsManager;
import p291e1.UpdateManager2;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p432s2.Subscription2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.android.management.filtering.c, reason: use source file name */
/* JADX INFO: compiled from: InitialSafeBrowsingUpdateAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001\u001bB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, m19802d2 = {"Lcom/adguard/android/management/filtering/c;", "LB/d;", "Le1/d;", "updateManager", "Lp2/e;", "bus", "LU0/a;", "settingsManager", "Lp2/M;", "threading", "", "retryOnFailure", "<init>", "(Le1/d;Lp2/e;LU0/a;Lp2/M;Z)V", "LI2/g;", "state", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "(LI2/g;)V", "LP2/d;", "updateState", "Ljava/util/concurrent/CountDownLatch;", "latch", "h", "(LP2/d;Ljava/util/concurrent/CountDownLatch;)V", "a", "Le1/d;", "b", "Lp2/e;", "c", "LU0/a;", DateTokenConverter.CONVERTER_KEY, "Z", "Lp2/K;", "e", "Lp2/K;", "singleThread", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "subscriptions", "g", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class InitialSafeBrowsingUpdateAssistantImpl implements InitialSafeBrowsingUpdateAssistant {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f9329h = LoggerFactory.f1319a.m1582b(Reflection.m19809b(InitialSafeBrowsingUpdateAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UpdateManager2 updateManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean retryOnFailure;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.c$a */
    /* JADX INFO: compiled from: InitialSafeBrowsingUpdateAssistantImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ConnectivityStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, InitialSafeBrowsingUpdateAssistantImpl.class, "onInternetStateChanged", "onInternetStateChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConnectivityStateChanged connectivityStateChanged) {
            m10701t(connectivityStateChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10701t(ConnectivityStateChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((InitialSafeBrowsingUpdateAssistantImpl) this.receiver).m10700i(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.c$c */
    /* JADX INFO: compiled from: InitialSafeBrowsingUpdateAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConnectivityStateChanged f9336e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InitialSafeBrowsingUpdateAssistantImpl f9337i;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.c$c$a */
        /* JADX INFO: compiled from: InitialSafeBrowsingUpdateAssistantImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<UpdateState, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InitialSafeBrowsingUpdateAssistantImpl f9338e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CountDownLatch f9339i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InitialSafeBrowsingUpdateAssistantImpl initialSafeBrowsingUpdateAssistantImpl, CountDownLatch countDownLatch) {
                super(1);
                this.f9338e = initialSafeBrowsingUpdateAssistantImpl;
                this.f9339i = countDownLatch;
            }

            /* JADX INFO: renamed from: a */
            public final void m10702a(UpdateState it) {
                Intrinsics.m19859f(it, "it");
                this.f9338e.m10699h(it, this.f9339i);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                m10702a(updateState);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.c$c$b */
        /* JADX INFO: compiled from: InitialSafeBrowsingUpdateAssistantImpl.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9340a;

            static {
                int[] iArr = new int[InternetState.values().length];
                try {
                    iArr[InternetState.Unavailable.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InternetState.Connecting.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[InternetState.Available.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f9340a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConnectivityStateChanged connectivityStateChanged, InitialSafeBrowsingUpdateAssistantImpl initialSafeBrowsingUpdateAssistantImpl) {
            super(0);
            this.f9336e = connectivityStateChanged;
            this.f9337i = initialSafeBrowsingUpdateAssistantImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws InterruptedException {
            InitialSafeBrowsingUpdateAssistantImpl.f9329h.debug("Internet state changed to " + this.f9336e + ", let's check if SafeBrowsing DB should be updated on application start up");
            int i9 = b.f9340a[this.f9336e.getNewConnectivityState().getInternetState().ordinal()];
            if (i9 == 1 || i9 == 2) {
                ConnectivityStateChanged connectivityStateChanged = this.f9336e;
                InitialSafeBrowsingUpdateAssistantImpl.f9329h.debug("Cannot perform SafeBrowsing BD update with connectivity state '" + connectivityStateChanged.getNewConnectivityState().getInternetState() + "'");
                return;
            }
            if (i9 != 3) {
                return;
            }
            if (!this.f9337i.settingsManager.mo6428B()) {
                InitialSafeBrowsingUpdateAssistantImpl initialSafeBrowsingUpdateAssistantImpl = this.f9337i;
                InitialSafeBrowsingUpdateAssistantImpl.f9329h.debug("Cannot perform SafeBrowsing BD update since auto-update is disabled");
                Bus.a.m23025b(initialSafeBrowsingUpdateAssistantImpl.bus, initialSafeBrowsingUpdateAssistantImpl.subscriptions, false, 2, null);
            } else if (this.f9337i.updateManager.m5074a("safebrowsing")) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                this.f9337i.updateManager.m5076c("safebrowsing", new a(this.f9337i, countDownLatch));
                countDownLatch.await();
            } else {
                InitialSafeBrowsingUpdateAssistantImpl initialSafeBrowsingUpdateAssistantImpl2 = this.f9337i;
                InitialSafeBrowsingUpdateAssistantImpl.f9329h.debug("Cannot perform SafeBrowsing BD update since no UpdatableModules registered for 'safebrowsing' id");
                Bus.a.m23025b(initialSafeBrowsingUpdateAssistantImpl2.bus, initialSafeBrowsingUpdateAssistantImpl2.subscriptions, false, 2, null);
            }
        }
    }

    public InitialSafeBrowsingUpdateAssistantImpl(UpdateManager2 updateManager, Bus bus, SettingsManager settingsManager, Threading threading, boolean z9) {
        Intrinsics.m19859f(updateManager, "updateManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(threading, "threading");
        this.updateManager = updateManager;
        this.bus = bus;
        this.settingsManager = settingsManager;
        this.retryOnFailure = z9;
        this.singleThread = threading.mo22973b("initial-sb-update");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo23021c(Reflection.m19809b(ConnectivityStateChanged.class), false, true, true, new a(this)));
        f9329h.info("InitialSafeBrowsingUpdateAssistant is initialized");
    }

    /* JADX INFO: renamed from: h */
    public final void m10699h(UpdateState updateState, CountDownLatch latch) {
        FilteringManager.f fVar = updateState instanceof FilteringManager.f ? (FilteringManager.f) updateState : null;
        if (fVar == null) {
            f9329h.debug("An unexpected state '" + updateState + "' was received");
            latch.countDown();
            Bus.a.m23025b(this.bus, this.subscriptions, false, 2, null);
            return;
        }
        if (Intrinsics.m19854a(fVar, FilteringManager.f.b.f9283a)) {
            f9329h.debug("SafeBrowsing BD update is in progress");
            return;
        }
        if (fVar instanceof FilteringManager.f.Finished) {
            FilteringManager.f.Finished finished = (FilteringManager.f.Finished) fVar;
            f9329h.debug("SafeBrowsing BD update finished with state: '" + finished.getSafebrowsingDBUpdate() + "'");
            if ((!Intrinsics.m19854a(finished.getSafebrowsingDBUpdate(), FilteringManager.e.a.f9279a)) || !this.retryOnFailure) {
                Bus.a.m23025b(this.bus, this.subscriptions, false, 2, null);
            }
            latch.countDown();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m10700i(ConnectivityStateChanged state) {
        this.singleThread.mo22949a(new c(state, this));
    }

    public /* synthetic */ InitialSafeBrowsingUpdateAssistantImpl(UpdateManager2 updateManager2, Bus bus, SettingsManager settingsManager, Threading threading, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(updateManager2, bus, settingsManager, threading, (i9 & 16) != 0 ? false : z9);
    }
}
