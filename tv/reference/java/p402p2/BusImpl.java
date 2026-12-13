package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p376m6.Unit;
import p432s2.Subscription2;
import p442t2.ExecutorServiceScheduler;
import p442t2.Scheduler3;
import p444t4.C7193w;
import p452u2.ReplaySubject2;
import p452u2.Subject2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: p2.f, reason: use source file name */
/* JADX INFO: compiled from: BusImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 62\u00020\u0001:\u0001\u001bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ)\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d2\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170!2\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010 J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010\u001cJ3\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0(*\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0(0&2\u0006\u0010)\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010,R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0014\u0010.\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\n0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00100R<\u00105\u001a*\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0(02j\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0(`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00104¨\u00067"}, m19802d2 = {"Lp2/f;", "Lp2/e;", "Lt2/b;", "singleThreadScheduler", "mainThreadScheduler", "<init>", "(Lt2/b;Lt2/b;)V", "Lp2/M;", "threading", "(Lp2/M;)V", "", "T", "dataType", "data", "Lm6/E;", "b", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "receiveOnUi", "receiveLastEvent", "useDebugLog", "Lkotlin/Function1;", "block", "Ls2/a;", "c", "(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;", "subscription", "a", "(Ls2/a;Z)V", "", "subscriptions", "h", "(Ljava/util/List;Z)V", "", DateTokenConverter.CONVERTER_KEY, "e", "(Ljava/lang/Object;)V", IntegerTokenConverter.CONVERTER_KEY, "", "", "Lu2/a;", "typeHash", "g", "(Ljava/util/Map;I)Lu2/a;", "Lt2/b;", "Ljava/lang/Object;", "sync", "Lu2/b;", "Lu2/b;", "realTimeSubject", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "typeHashesWithReplaySubjects", "f", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BusImpl implements Bus {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    public static final Logger2 f19354g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(BusImpl.class));

    /* JADX INFO: renamed from: h */
    public static final C6863d f19355h = new C6863d(0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Scheduler3 singleThreadScheduler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Scheduler3 mainThreadScheduler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Subject2<Object> realTimeSubject;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HashMap<Integer, ReplaySubject2<Object>> typeHashesWithReplaySubjects;

    /* JADX INFO: renamed from: p2.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BusImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lp2/f$a;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "Lp2/d;", "tasksIdFactory", "Lp2/d;", "a", "()Lp2/d;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final C6863d m23030a() {
            return BusImpl.f19355h;
        }

        /* JADX INFO: renamed from: b */
        public final String m23031b() {
            return "bus-#" + m23030a().m23018a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: p2.f$b */
    /* JADX INFO: compiled from: BusImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "T", "type", "value", "Lm6/E;", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<Object, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f19361e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<T, Unit> f19362i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(int i9, Function1<? super T, Unit> function1) {
            super(2);
            this.f19361e = i9;
            this.f19362i = function1;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: a */
        public final void m23032a(Object type, Object value) {
            Intrinsics.m19859f(type, "type");
            Intrinsics.m19859f(value, "value");
            if (C7193w.m24767a(type) == this.f19361e && value != null) {
                this.f19362i.invoke((T) value);
            }
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Object obj, Object obj2) {
            m23032a(obj, obj2);
            return Unit.f18551a;
        }
    }

    public BusImpl(Scheduler3 scheduler3, Scheduler3 scheduler4) {
        this.singleThreadScheduler = scheduler3;
        this.mainThreadScheduler = scheduler4;
        this.sync = new Object();
        this.realTimeSubject = new Subject2<>();
        this.typeHashesWithReplaySubjects = new HashMap<>();
    }

    @Override // p402p2.Bus
    /* JADX INFO: renamed from: a */
    public void mo23019a(Subscription2 subscription, boolean useDebugLog) {
        if (subscription == null) {
            return;
        }
        synchronized (this.sync) {
            m23029i(subscription, useDebugLog);
            Unit unit = Unit.f18551a;
        }
    }

    @Override // p402p2.Bus
    /* JADX INFO: renamed from: b */
    public <T> void mo23020b(Object dataType, T data) {
        Intrinsics.m19859f(dataType, "dataType");
        Intrinsics.m19859f(data, "data");
        synchronized (this.sync) {
            this.realTimeSubject.mo25097a(dataType, data);
            m23027g(this.typeHashesWithReplaySubjects, C7193w.m24767a(dataType)).mo25097a(dataType, data);
            Unit unit = Unit.f18551a;
        }
    }

    @Override // p402p2.Bus
    /* JADX INFO: renamed from: c */
    public <T> Subscription2 mo23021c(Object dataType, boolean receiveOnUi, boolean receiveLastEvent, boolean useDebugLog, Function1<? super T, Unit> block) {
        Subscription2 subscription2M25100c;
        Intrinsics.m19859f(dataType, "dataType");
        Intrinsics.m19859f(block, "block");
        synchronized (this.sync) {
            try {
                int iM24767a = C7193w.m24767a(dataType);
                subscription2M25100c = (receiveLastEvent ? m23027g(this.typeHashesWithReplaySubjects, iM24767a) : this.realTimeSubject).m25100c(receiveOnUi ? this.mainThreadScheduler : this.singleThreadScheduler, dataType, new b(iM24767a, block));
                String str = "Payload has been subscribed, parameterType=[" + dataType + "]";
                if (useDebugLog) {
                    f19354g.debug(str);
                } else {
                    f19354g.info(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return subscription2M25100c;
    }

    @Override // p402p2.Bus
    /* JADX INFO: renamed from: d */
    public void mo23022d(List<Subscription2> subscriptions, boolean useDebugLog) {
        Intrinsics.m19859f(subscriptions, "subscriptions");
        m23028h(subscriptions, useDebugLog);
        subscriptions.clear();
    }

    @Override // p402p2.Bus
    /* JADX INFO: renamed from: e */
    public void mo23023e(Object dataType) {
        Intrinsics.m19859f(dataType, "dataType");
        synchronized (this.sync) {
            ReplaySubject2<Object> replaySubject2 = this.typeHashesWithReplaySubjects.get(Integer.valueOf(C7193w.m24767a(dataType)));
            if (replaySubject2 != null) {
                replaySubject2.m25099e();
                Unit unit = Unit.f18551a;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final ReplaySubject2<Object> m23027g(Map<Integer, ReplaySubject2<Object>> map, int i9) {
        Integer numValueOf = Integer.valueOf(i9);
        ReplaySubject2<Object> replaySubject2 = map.get(numValueOf);
        if (replaySubject2 == null) {
            replaySubject2 = new ReplaySubject2<>(1);
            map.put(numValueOf, replaySubject2);
        }
        return replaySubject2;
    }

    /* JADX INFO: renamed from: h */
    public void m23028h(List<Subscription2> subscriptions, boolean useDebugLog) {
        Intrinsics.m19859f(subscriptions, "subscriptions");
        synchronized (this.sync) {
            try {
                Iterator<T> it = subscriptions.iterator();
                while (it.hasNext()) {
                    m23029i((Subscription2) it.next(), useDebugLog);
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m23029i(Subscription2 subscription, boolean useDebugLog) {
        this.realTimeSubject.m25101d(subscription);
        Iterator<Map.Entry<Integer, ReplaySubject2<Object>>> it = this.typeHashesWithReplaySubjects.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().m25101d(subscription);
        }
        String str = "Subscription has been unsubscribed, type=[" + subscription.getTypeName() + "]";
        if (useDebugLog) {
            f19354g.debug(str);
        } else {
            f19354g.info(str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BusImpl(Threading threading) {
        this(new ExecutorServiceScheduler(threading.mo22973b(INSTANCE.m23031b())), new ExecutorServiceScheduler(threading.mo22972a()));
        Intrinsics.m19859f(threading, "threading");
    }
}
