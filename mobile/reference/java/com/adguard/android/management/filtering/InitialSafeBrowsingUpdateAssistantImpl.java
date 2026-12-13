package com.adguard.android.management.filtering;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p030D.InitialSafeBrowsingUpdateAssistant;
import p054F3.ConnectivityStateChanged;
import p054F3.InternetState;
import p124M3.UpdateState;
import p262a1.SettingsManager;
import p323e7.Unit;
import p383k1.UpdateManager2;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.android.management.filtering.c, reason: use source file name */
/* JADX INFO: compiled from: InitialSafeBrowsingUpdateAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001\u001bB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, m34209d2 = {"Lcom/adguard/android/management/filtering/c;", "LD/i;", "Lk1/d;", "updateManager", "Lm3/e;", "bus", "La1/a;", "settingsManager", "Lm3/N;", "threading", "", "retryOnFailure", "<init>", "(Lk1/d;Lm3/e;La1/a;Lm3/N;Z)V", "LF3/g;", "state", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(LF3/g;)V", "LM3/d;", "updateState", "Ljava/util/concurrent/CountDownLatch;", "latch", "h", "(LM3/d;Ljava/util/concurrent/CountDownLatch;)V", "a", "Lk1/d;", "b", "Lm3/e;", "c", "La1/a;", DateTokenConverter.CONVERTER_KEY, "Z", "Lm3/L;", "e", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "subscriptions", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class InitialSafeBrowsingUpdateAssistantImpl implements InitialSafeBrowsingUpdateAssistant {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f15687h = LoggerFactory.f756a.m1215b(Reflection.m34216b(InitialSafeBrowsingUpdateAssistant.class));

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
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ConnectivityStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, InitialSafeBrowsingUpdateAssistantImpl.class, "onInternetStateChanged", "onInternetStateChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16811b(ConnectivityStateChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((InitialSafeBrowsingUpdateAssistantImpl) this.receiver).m16810i(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConnectivityStateChanged connectivityStateChanged) {
            m16811b(connectivityStateChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.c$c */
    /* JADX INFO: compiled from: InitialSafeBrowsingUpdateAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConnectivityStateChanged f15694e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InitialSafeBrowsingUpdateAssistantImpl f15695i;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.c$c$a */
        /* JADX INFO: compiled from: InitialSafeBrowsingUpdateAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<UpdateState, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InitialSafeBrowsingUpdateAssistantImpl f15696e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CountDownLatch f15697i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InitialSafeBrowsingUpdateAssistantImpl initialSafeBrowsingUpdateAssistantImpl, CountDownLatch countDownLatch) {
                super(1);
                this.f15696e = initialSafeBrowsingUpdateAssistantImpl;
                this.f15697i = countDownLatch;
            }

            /* JADX INFO: renamed from: a */
            public final void m16812a(UpdateState it) {
                Intrinsics3.m34267g(it, "it");
                this.f15696e.m16809h(it, this.f15697i);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                m16812a(updateState);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.c$c$b */
        /* JADX INFO: compiled from: InitialSafeBrowsingUpdateAssistantImpl.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f15698a;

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
                f15698a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConnectivityStateChanged connectivityStateChanged, InitialSafeBrowsingUpdateAssistantImpl initialSafeBrowsingUpdateAssistantImpl) {
            super(0);
            this.f15694e = connectivityStateChanged;
            this.f15695i = initialSafeBrowsingUpdateAssistantImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws InterruptedException {
            InitialSafeBrowsingUpdateAssistantImpl.f15687h.debug("Internet state changed to " + this.f15694e + ", let's check if SafeBrowsing DB should be updated on application start up");
            int i10 = b.f15698a[this.f15694e.getNewConnectivityState().getInternetState().ordinal()];
            if (i10 == 1 || i10 == 2) {
                ConnectivityStateChanged connectivityStateChanged = this.f15694e;
                InitialSafeBrowsingUpdateAssistantImpl.f15687h.debug("Cannot perform SafeBrowsing BD update with connectivity state '" + connectivityStateChanged.getNewConnectivityState().getInternetState() + "'");
                return;
            }
            if (i10 != 3) {
                return;
            }
            if (!this.f15695i.settingsManager.mo14268c1()) {
                InitialSafeBrowsingUpdateAssistantImpl initialSafeBrowsingUpdateAssistantImpl = this.f15695i;
                InitialSafeBrowsingUpdateAssistantImpl.f15687h.debug("Cannot perform SafeBrowsing BD update since auto-update is disabled");
                Bus.a.m35008c(initialSafeBrowsingUpdateAssistantImpl.bus, initialSafeBrowsingUpdateAssistantImpl.subscriptions, false, 2, null);
            } else if (this.f15695i.updateManager.m7848a("safebrowsing")) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                this.f15695i.updateManager.m7850c("safebrowsing", new a(this.f15695i, countDownLatch));
                countDownLatch.await();
            } else {
                InitialSafeBrowsingUpdateAssistantImpl initialSafeBrowsingUpdateAssistantImpl2 = this.f15695i;
                InitialSafeBrowsingUpdateAssistantImpl.f15687h.debug("Cannot perform SafeBrowsing BD update since no UpdatableModules registered for 'safebrowsing' id");
                Bus.a.m35008c(initialSafeBrowsingUpdateAssistantImpl2.bus, initialSafeBrowsingUpdateAssistantImpl2.subscriptions, false, 2, null);
            }
        }
    }

    public InitialSafeBrowsingUpdateAssistantImpl(UpdateManager2 updateManager, Bus bus, SettingsManager settingsManager, Threading threading, boolean z9) {
        Intrinsics3.m34267g(updateManager, "updateManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.updateManager = updateManager;
        this.bus = bus;
        this.settingsManager = settingsManager;
        this.retryOnFailure = z9;
        this.singleThread = threading.mo34954b("initial-sb-update");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(ConnectivityStateChanged.class), false, true, true, new a(this)));
        f15687h.info("InitialSafeBrowsingUpdateAssistant is initialized");
    }

    /* JADX INFO: renamed from: h */
    public final void m16809h(UpdateState updateState, CountDownLatch latch) {
        FilteringManager.f fVar = updateState instanceof FilteringManager.f ? (FilteringManager.f) updateState : null;
        if (fVar == null) {
            f15687h.debug("An unexpected state '" + updateState + "' was received");
            latch.countDown();
            Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
            return;
        }
        if (Intrinsics3.m34262b(fVar, FilteringManager.f.b.f15596a)) {
            f15687h.debug("SafeBrowsing BD update is in progress");
            return;
        }
        if (fVar instanceof FilteringManager.f.Finished) {
            FilteringManager.f.Finished finished = (FilteringManager.f.Finished) fVar;
            f15687h.debug("SafeBrowsing BD update finished with state: '" + finished.getSafebrowsingDBUpdate() + "'");
            if ((!Intrinsics3.m34262b(finished.getSafebrowsingDBUpdate(), FilteringManager.e.a.f15592a)) || !this.retryOnFailure) {
                Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
            }
            latch.countDown();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m16810i(ConnectivityStateChanged state) {
        this.singleThread.mo34931d(new c(state, this));
    }

    public /* synthetic */ InitialSafeBrowsingUpdateAssistantImpl(UpdateManager2 updateManager2, Bus bus, SettingsManager settingsManager, Threading threading, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(updateManager2, bus, settingsManager, threading, (i10 & 16) != 0 ? false : z9);
    }
}
