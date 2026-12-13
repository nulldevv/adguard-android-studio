package p075I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p016B6.InterfaceC0107a;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.ScheduledWork;
import p402p2.WorkExecutor;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.k, reason: use source file name */
/* JADX INFO: compiled from: NetworkConnectivityChecker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001\u001bBY\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00100R\u0014\u00107\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u001cR\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00109R\u0014\u0010;\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001cR*\u0010\u0004\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010=\u001a\u0004\b6\u0010>\"\u0004\b?\u0010@¨\u0006A"}, m19802d2 = {"LI2/k;", "", "network", "LI2/j;", "internetState", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "", "roaming", "LI2/i;", "internetChecker", "Lp2/O;", "scheduler", "", "maxRetryCount", "", "recheckDelay", "Lkotlin/Function0;", "Lm6/E;", "onStateUpdated", "<init>", "(Ljava/lang/Object;LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLI2/i;Lp2/O;IJLB6/a;)V", "delay", "q", "(J)V", IntegerTokenConverter.CONVERTER_KEY, "()V", "a", "Ljava/lang/Object;", "k", "()Ljava/lang/Object;", "b", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "l", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "o", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V", "c", "Z", "m", "()Z", "p", "(Z)V", DateTokenConverter.CONVERTER_KEY, "LI2/i;", "e", "Lp2/O;", "f", "I", "g", "J", "h", "LB6/a;", "internetCheckCount", "j", "throttleSync", "Lp2/G;", "Lp2/G;", "throttleTask", "internetStateSync", "value", "LI2/j;", "()LI2/j;", "n", "(LI2/j;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NetworkConnectivityChecker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Object network;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public NetworkType networkType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean roaming;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InternetChecker internetChecker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final WorkExecutor scheduler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int maxRetryCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final long recheckDelay;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC0107a<Unit> onStateUpdated;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int internetCheckCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Object throttleSync;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ScheduledWork throttleTask;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Object internetStateSync;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public InternetState internetState;

    /* JADX INFO: renamed from: I2.k$b */
    /* JADX INFO: compiled from: NetworkConnectivityChecker.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InternetState internetState;
            boolean z9;
            boolean zMo2365a = NetworkConnectivityChecker.this.internetChecker.mo2365a(NetworkConnectivityChecker.this.getNetwork());
            if (zMo2365a) {
                internetState = InternetState.Available;
                NetworkConnectivityChecker.this.internetCheckCount = 0;
            } else {
                if (zMo2365a) {
                    throw new NoWhenBranchMatchedException();
                }
                NetworkConnectivityChecker networkConnectivityChecker = NetworkConnectivityChecker.this;
                networkConnectivityChecker.internetCheckCount++;
                boolean z10 = networkConnectivityChecker.internetCheckCount < NetworkConnectivityChecker.this.maxRetryCount;
                if (z10) {
                    internetState = InternetState.Connecting;
                    NetworkConnectivityChecker networkConnectivityChecker2 = NetworkConnectivityChecker.this;
                    networkConnectivityChecker2.m2404q(networkConnectivityChecker2.recheckDelay);
                } else {
                    if (z10) {
                        throw new NoWhenBranchMatchedException();
                    }
                    internetState = InternetState.Unavailable;
                    NetworkConnectivityChecker.this.internetCheckCount = 0;
                }
            }
            Object obj = NetworkConnectivityChecker.this.throttleSync;
            NetworkConnectivityChecker networkConnectivityChecker3 = NetworkConnectivityChecker.this;
            synchronized (obj) {
                z9 = networkConnectivityChecker3.throttleTask != null;
            }
            if (z9) {
                NetworkConnectivityChecker.this.m2401n(internetState);
                NetworkConnectivityChecker.this.onStateUpdated.invoke();
            }
        }
    }

    public NetworkConnectivityChecker(Object network, InternetState internetState, NetworkType networkType, boolean z9, InternetChecker internetChecker, WorkExecutor scheduler, int i9, long j9, InterfaceC0107a<Unit> onStateUpdated) {
        Intrinsics.m19859f(network, "network");
        Intrinsics.m19859f(internetState, "internetState");
        Intrinsics.m19859f(networkType, "networkType");
        Intrinsics.m19859f(internetChecker, "internetChecker");
        Intrinsics.m19859f(scheduler, "scheduler");
        Intrinsics.m19859f(onStateUpdated, "onStateUpdated");
        this.network = network;
        this.networkType = networkType;
        this.roaming = z9;
        this.internetChecker = internetChecker;
        this.scheduler = scheduler;
        this.maxRetryCount = i9;
        this.recheckDelay = j9;
        this.onStateUpdated = onStateUpdated;
        this.throttleSync = new Object();
        this.internetStateSync = new Object();
        this.internetState = internetState;
    }

    /* JADX INFO: renamed from: i */
    public final void m2396i() {
        synchronized (this.throttleSync) {
            try {
                ScheduledWork scheduledWork = this.throttleTask;
                if (scheduledWork != null) {
                    scheduledWork.cancel();
                }
                this.throttleTask = null;
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final InternetState m2397j() {
        InternetState internetState;
        synchronized (this.internetStateSync) {
            internetState = this.internetState;
        }
        return internetState;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Object getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final NetworkType getNetworkType() {
        return this.networkType;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getRoaming() {
        return this.roaming;
    }

    /* JADX INFO: renamed from: n */
    public final void m2401n(InternetState value) {
        Intrinsics.m19859f(value, "value");
        synchronized (this.internetStateSync) {
            this.internetState = value;
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m2402o(NetworkType networkType) {
        Intrinsics.m19859f(networkType, "<set-?>");
        this.networkType = networkType;
    }

    /* JADX INFO: renamed from: p */
    public final void m2403p(boolean z9) {
        this.roaming = z9;
    }

    /* JADX INFO: renamed from: q */
    public final void m2404q(long delay) {
        synchronized (this.throttleSync) {
            try {
                ScheduledWork scheduledWork = this.throttleTask;
                if (scheduledWork != null) {
                    scheduledWork.cancel();
                }
                this.throttleTask = this.scheduler.mo22950d(delay, new b());
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ NetworkConnectivityChecker(Object obj, InternetState internetState, NetworkType networkType, boolean z9, InternetChecker internetChecker, WorkExecutor workExecutor, int i9, long j9, InterfaceC0107a interfaceC0107a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, internetState, networkType, z9, internetChecker, workExecutor, (i10 & 64) != 0 ? 5 : i9, (i10 & 128) != 0 ? 1000L : j9, interfaceC0107a);
    }
}
