package p226Z0;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p118N0.StateInfo;
import p199W0.StatisticsData;
import p236a1.ReduceStrategy;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Z0.a, reason: use source file name */
/* JADX INFO: compiled from: ReduceAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J[\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m19802d2 = {"LZ0/a;", "", "", "LZ0/b;", "La1/b;", "reduceStrategies", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Ljava/util/Map;Lp2/e;Lp2/M;)V", "LW0/a;", "data", "Lm6/E;", "f", "(LW0/a;)V", "", "blockedAds", "blockedTrackers", "blockedThreats", "totalRequests", "bytesSent", "bytesReceived", "bytesSaved", "g", "(LW0/a;JJJJJJJ)V", DateTokenConverter.CONVERTER_KEY, "()V", "e", "LN0/i;", NotificationCompat.CATEGORY_EVENT, "c", "(LN0/i;)V", "a", "Ljava/util/Map;", "Lp2/K;", "b", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ReduceAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<ReduceType, ReduceStrategy> reduceStrategies;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: Z0.a$a */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, ReduceAssistant.class, "onProtectionStateInfoChanged", "onProtectionStateInfoChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m8324t(stateInfo);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m8324t(StateInfo p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ReduceAssistant) this.receiver).m8319c(p9);
        }
    }

    /* JADX INFO: renamed from: Z0.a$b */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f6670e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ReduceAssistant f6671i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StateInfo stateInfo, ReduceAssistant reduceAssistant) {
            super(0);
            this.f6670e = stateInfo;
            this.f6671i = reduceAssistant;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ReduceStrategy reduceStrategy;
            if (this.f6670e.getState() != StateInfo.d.Stopped || (reduceStrategy = (ReduceStrategy) this.f6671i.reduceStrategies.get(ReduceType.CurrentProtectionSession)) == null) {
                return;
            }
            reduceStrategy.mo8683a();
        }
    }

    /* JADX INFO: renamed from: Z0.a$c */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Iterator it = ReduceAssistant.this.reduceStrategies.entrySet().iterator();
            while (it.hasNext()) {
                ((ReduceStrategy) ((Map.Entry) it.next()).getValue()).mo8683a();
            }
        }
    }

    /* JADX INFO: renamed from: Z0.a$d */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Iterator it = ReduceAssistant.this.reduceStrategies.entrySet().iterator();
            while (it.hasNext()) {
                ((ReduceStrategy) ((Map.Entry) it.next()).getValue()).mo8685c();
            }
        }
    }

    /* JADX INFO: renamed from: Z0.a$e */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsData f6675i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(StatisticsData statisticsData) {
            super(0);
            this.f6675i = statisticsData;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map map = ReduceAssistant.this.reduceStrategies;
            StatisticsData statisticsData = this.f6675i;
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                ((ReduceStrategy) ((Map.Entry) it.next()).getValue()).mo8684b(statisticsData);
            }
        }
    }

    /* JADX INFO: renamed from: Z0.a$f */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsData f6677i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f6678j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f6679k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ long f6680l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ long f6681m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ long f6682n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ long f6683o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ long f6684p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(StatisticsData statisticsData, long j9, long j10, long j11, long j12, long j13, long j14, long j15) {
            super(0);
            this.f6677i = statisticsData;
            this.f6678j = j9;
            this.f6679k = j10;
            this.f6680l = j11;
            this.f6681m = j12;
            this.f6682n = j13;
            this.f6683o = j14;
            this.f6684p = j15;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map map = ReduceAssistant.this.reduceStrategies;
            StatisticsData statisticsData = this.f6677i;
            long j9 = this.f6678j;
            long j10 = this.f6679k;
            long j11 = this.f6680l;
            long j12 = this.f6681m;
            long j13 = this.f6682n;
            long j14 = this.f6683o;
            long j15 = j11;
            long j16 = this.f6684p;
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                long j17 = j14;
                long j18 = j13;
                long j19 = j12;
                long j20 = j16;
                long j21 = j15;
                ((ReduceStrategy) ((Map.Entry) it.next()).getValue()).mo8686d(statisticsData, j9, j10, j21, j19, j18, j17, j20);
                j14 = j17;
                j13 = j18;
                j12 = j19;
                j15 = j21;
                j16 = j20;
                j10 = j10;
                j9 = j9;
                statisticsData = statisticsData;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReduceAssistant(Map<ReduceType, ? extends ReduceStrategy> reduceStrategies, Bus bus, Threading threading) {
        Intrinsics.m19859f(reduceStrategies, "reduceStrategies");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.reduceStrategies = reduceStrategies;
        this.singleThread = threading.mo22973b("reduce-assistant");
        bus.mo23021c(Reflection.m19809b(StateInfo.class), false, false, true, new a(this));
    }

    /* JADX INFO: renamed from: c */
    public final void m8319c(StateInfo event) {
        this.singleThread.mo22949a(new b(event, this));
    }

    /* JADX INFO: renamed from: d */
    public final void m8320d() {
        this.singleThread.mo22949a(new c());
    }

    /* JADX INFO: renamed from: e */
    public final void m8321e() {
        this.singleThread.mo22949a(new d());
    }

    /* JADX INFO: renamed from: f */
    public final void m8322f(StatisticsData data) {
        Intrinsics.m19859f(data, "data");
        this.singleThread.mo22949a(new e(data));
    }

    /* JADX INFO: renamed from: g */
    public final void m8323g(StatisticsData data, long blockedAds, long blockedTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived, long bytesSaved) {
        Intrinsics.m19859f(data, "data");
        this.singleThread.mo22949a(new f(data, blockedAds, blockedTrackers, blockedThreats, totalRequests, bytesSent, bytesReceived, bytesSaved));
    }
}
