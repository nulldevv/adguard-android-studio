package p328f1;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.Map;
import p191T0.StateInfo;
import p288c1.StatisticsData;
import p323e7.Unit;
import p339g1.ReduceStrategy;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: f1.a, reason: use source file name */
/* JADX INFO: compiled from: ReduceAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J[\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m34209d2 = {"Lf1/a;", "", "", "Lf1/b;", "Lg1/b;", "reduceStrategies", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Ljava/util/Map;Lm3/e;Lm3/N;)V", "Lc1/k;", "data", "Le7/E;", "f", "(Lc1/k;)V", "", "blockedAds", "blockedTrackers", "blockedThreats", "totalRequests", "bytesSent", "bytesReceived", "bytesSaved", "g", "(Lc1/k;JJJJJJJ)V", DateTokenConverter.CONVERTER_KEY, "()V", "e", "LT0/i;", NotificationCompat.CATEGORY_EVENT, "c", "(LT0/i;)V", "a", "Ljava/util/Map;", "Lm3/L;", "b", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ReduceAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<ReduceType, ReduceStrategy> reduceStrategies;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: f1.a$a */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, ReduceAssistant.class, "onProtectionStateInfoChanged", "onProtectionStateInfoChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m27798b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ReduceAssistant) this.receiver).m27793c(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m27798b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f1.a$b */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f31323e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ReduceAssistant f31324i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StateInfo stateInfo, ReduceAssistant reduceAssistant) {
            super(0);
            this.f31323e = stateInfo;
            this.f31324i = reduceAssistant;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ReduceStrategy reduceStrategy;
            if (this.f31323e.getState() != StateInfo.d.Stopped || (reduceStrategy = (ReduceStrategy) this.f31324i.reduceStrategies.get(ReduceType.CurrentProtectionSession)) == null) {
                return;
            }
            reduceStrategy.mo28797a();
        }
    }

    /* JADX INFO: renamed from: f1.a$c */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Iterator it = ReduceAssistant.this.reduceStrategies.entrySet().iterator();
            while (it.hasNext()) {
                ((ReduceStrategy) ((Map.Entry) it.next()).getValue()).mo28797a();
            }
        }
    }

    /* JADX INFO: renamed from: f1.a$d */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Iterator it = ReduceAssistant.this.reduceStrategies.entrySet().iterator();
            while (it.hasNext()) {
                ((ReduceStrategy) ((Map.Entry) it.next()).getValue()).mo28799c();
            }
        }
    }

    /* JADX INFO: renamed from: f1.a$e */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsData f31328i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(StatisticsData statisticsData) {
            super(0);
            this.f31328i = statisticsData;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map map = ReduceAssistant.this.reduceStrategies;
            StatisticsData statisticsData = this.f31328i;
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                ((ReduceStrategy) ((Map.Entry) it.next()).getValue()).mo28798b(statisticsData);
            }
        }
    }

    /* JADX INFO: renamed from: f1.a$f */
    /* JADX INFO: compiled from: ReduceAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsData f31330i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f31331j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f31332k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ long f31333l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ long f31334m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ long f31335n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ long f31336o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ long f31337p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(StatisticsData statisticsData, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            super(0);
            this.f31330i = statisticsData;
            this.f31331j = j10;
            this.f31332k = j11;
            this.f31333l = j12;
            this.f31334m = j13;
            this.f31335n = j14;
            this.f31336o = j15;
            this.f31337p = j16;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map map = ReduceAssistant.this.reduceStrategies;
            StatisticsData statisticsData = this.f31330i;
            long j10 = this.f31331j;
            long j11 = this.f31332k;
            long j12 = this.f31333l;
            long j13 = this.f31334m;
            long j14 = this.f31335n;
            long j15 = this.f31336o;
            long j16 = j12;
            long j17 = this.f31337p;
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                long j18 = j15;
                long j19 = j14;
                long j20 = j13;
                long j21 = j17;
                long j22 = j16;
                ((ReduceStrategy) ((Map.Entry) it.next()).getValue()).mo28800d(statisticsData, j10, j11, j22, j20, j19, j18, j21);
                j15 = j18;
                j14 = j19;
                j13 = j20;
                j16 = j22;
                j17 = j21;
                j11 = j11;
                j10 = j10;
                statisticsData = statisticsData;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReduceAssistant(Map<ReduceType, ? extends ReduceStrategy> reduceStrategies, Bus bus, Threading threading) {
        Intrinsics3.m34267g(reduceStrategies, "reduceStrategies");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.reduceStrategies = reduceStrategies;
        this.singleThread = threading.mo34954b("reduce-assistant");
        bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new a(this));
    }

    /* JADX INFO: renamed from: c */
    public final void m27793c(StateInfo event) {
        this.singleThread.mo34931d(new b(event, this));
    }

    /* JADX INFO: renamed from: d */
    public final void m27794d() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: e */
    public final void m27795e() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: f */
    public final void m27796f(StatisticsData data) {
        Intrinsics3.m34267g(data, "data");
        this.singleThread.mo34931d(new e(data));
    }

    /* JADX INFO: renamed from: g */
    public final void m27797g(StatisticsData data, long blockedAds, long blockedTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived, long bytesSaved) {
        Intrinsics3.m34267g(data, "data");
        this.singleThread.mo34931d(new f(data, blockedAds, blockedTrackers, blockedThreats, totalRequests, bytesSent, bytesReceived, bytesSaved));
    }
}
