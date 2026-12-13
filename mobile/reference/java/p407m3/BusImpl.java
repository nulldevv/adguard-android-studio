package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p440p3.Subscription2;
import p451q3.ExecutorServiceScheduler;
import p451q3.Scheduler3;
import p462r3.ReplaySubject2;
import p462r3.Subject2;
import p530x5.C10623x;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: m3.f, reason: use source file name */
/* JADX INFO: compiled from: BusImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 62\u00020\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ)\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d2\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170!2\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010 J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010\u001cJ3\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0(*\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0(0&2\u0006\u0010)\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010,R\u0014\u0010.\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\n0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00100R<\u00105\u001a*\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0(02j\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0(`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00104¨\u00067"}, m34209d2 = {"Lm3/f;", "Lm3/e;", "Lq3/b;", "singleThreadScheduler", "mainThreadScheduler", "<init>", "(Lq3/b;Lq3/b;)V", "Lm3/N;", "threading", "(Lm3/N;)V", "", "T", "dataType", "data", "Le7/E;", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "receiveOnUi", "receiveLastEvent", "useDebugLog", "Lkotlin/Function1;", "block", "Lp3/a;", "b", "(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;", "subscription", "e", "(Lp3/a;Z)V", "", "subscriptions", "h", "(Ljava/util/List;Z)V", "", "c", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)V", IntegerTokenConverter.CONVERTER_KEY, "", "", "Lr3/a;", "typeHash", "g", "(Ljava/util/Map;I)Lr3/a;", "Lq3/b;", "Ljava/lang/Object;", "sync", "Lr3/b;", "Lr3/b;", "realTimeSubject", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "typeHashesWithReplaySubjects", "f", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BusImpl implements Bus {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    public static final Logger2 f37289g = LoggerFactory.f756a.m1215b(Reflection.m34216b(BusImpl.class));

    /* JADX INFO: renamed from: h */
    public static final C9584d f37290h = new C9584d(0);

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

    /* JADX INFO: renamed from: m3.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BusImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lm3/f$a;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "Lm3/d;", "tasksIdFactory", "Lm3/d;", "a", "()Lm3/d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final C9584d m35013a() {
            return BusImpl.f37290h;
        }

        /* JADX INFO: renamed from: b */
        public final String m35014b() {
            return "bus-#" + m35013a().m35000a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: m3.f$b */
    /* JADX INFO: compiled from: BusImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "type", "value", "Le7/E;", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<Object, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f37296e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<T, Unit> f37297i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(int i10, Function1<? super T, Unit> function1) {
            super(2);
            this.f37296e = i10;
            this.f37297i = function1;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: a */
        public final void m35015a(Object type, Object value) {
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(value, "value");
            if (C10623x.m39962a(type) == this.f37296e && value != null) {
                this.f37297i.invoke((T) value);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Object obj, Object obj2) {
            m35015a(obj, obj2);
            return Unit.f31232a;
        }
    }

    public BusImpl(Scheduler3 scheduler3, Scheduler3 scheduler4) {
        this.singleThreadScheduler = scheduler3;
        this.mainThreadScheduler = scheduler4;
        this.sync = new Object();
        this.realTimeSubject = new Subject2<>();
        this.typeHashesWithReplaySubjects = new HashMap<>();
    }

    @Override // p407m3.Bus
    /* JADX INFO: renamed from: a */
    public <T> void mo35001a(Object dataType, T data) {
        Intrinsics3.m34267g(dataType, "dataType");
        Intrinsics3.m34267g(data, "data");
        synchronized (this.sync) {
            this.realTimeSubject.mo37728a(dataType, data);
            m35010g(this.typeHashesWithReplaySubjects, C10623x.m39962a(dataType)).mo37728a(dataType, data);
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p407m3.Bus
    /* JADX INFO: renamed from: b */
    public <T> Subscription2 mo35002b(Object dataType, boolean receiveOnUi, boolean receiveLastEvent, boolean useDebugLog, Function1<? super T, Unit> block) {
        Subscription2 subscription2M37731c;
        Intrinsics3.m34267g(dataType, "dataType");
        Intrinsics3.m34267g(block, "block");
        synchronized (this.sync) {
            try {
                int iM39962a = C10623x.m39962a(dataType);
                subscription2M37731c = (receiveLastEvent ? m35010g(this.typeHashesWithReplaySubjects, iM39962a) : this.realTimeSubject).m37731c(receiveOnUi ? this.mainThreadScheduler : this.singleThreadScheduler, dataType, new b(iM39962a, block));
                String str = "Payload has been subscribed, parameterType=[" + dataType + "]";
                if (useDebugLog) {
                    f37289g.debug(str);
                } else {
                    f37289g.info(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return subscription2M37731c;
    }

    @Override // p407m3.Bus
    /* JADX INFO: renamed from: c */
    public void mo35003c(List<Subscription2> subscriptions, boolean useDebugLog) {
        Intrinsics3.m34267g(subscriptions, "subscriptions");
        m35011h(subscriptions, useDebugLog);
        subscriptions.clear();
    }

    @Override // p407m3.Bus
    /* JADX INFO: renamed from: d */
    public void mo35004d(Object dataType) {
        Intrinsics3.m34267g(dataType, "dataType");
        synchronized (this.sync) {
            ReplaySubject2<Object> replaySubject2 = this.typeHashesWithReplaySubjects.get(Integer.valueOf(C10623x.m39962a(dataType)));
            if (replaySubject2 != null) {
                replaySubject2.m37730e();
                Unit unit = Unit.f31232a;
            }
        }
    }

    @Override // p407m3.Bus
    /* JADX INFO: renamed from: e */
    public void mo35005e(Subscription2 subscription, boolean useDebugLog) {
        if (subscription == null) {
            return;
        }
        synchronized (this.sync) {
            m35012i(subscription, useDebugLog);
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: g */
    public final ReplaySubject2<Object> m35010g(Map<Integer, ReplaySubject2<Object>> map, int i10) {
        Integer numValueOf = Integer.valueOf(i10);
        ReplaySubject2<Object> replaySubject2 = map.get(numValueOf);
        if (replaySubject2 == null) {
            replaySubject2 = new ReplaySubject2<>(1);
            map.put(numValueOf, replaySubject2);
        }
        return replaySubject2;
    }

    /* JADX INFO: renamed from: h */
    public void m35011h(List<Subscription2> subscriptions, boolean useDebugLog) {
        Intrinsics3.m34267g(subscriptions, "subscriptions");
        synchronized (this.sync) {
            try {
                Iterator<T> it = subscriptions.iterator();
                while (it.hasNext()) {
                    m35012i((Subscription2) it.next(), useDebugLog);
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m35012i(Subscription2 subscription, boolean useDebugLog) {
        this.realTimeSubject.m37732d(subscription);
        Iterator<Map.Entry<Integer, ReplaySubject2<Object>>> it = this.typeHashesWithReplaySubjects.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().m37732d(subscription);
        }
        String str = "Subscription has been unsubscribed, type=[" + subscription.getTypeName() + "]";
        if (useDebugLog) {
            f37289g.debug(str);
        } else {
            f37289g.info(str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BusImpl(Threading threading) {
        this(new ExecutorServiceScheduler(threading.mo34954b(INSTANCE.m35014b())), new ExecutorServiceScheduler(threading.mo34953a()));
        Intrinsics3.m34267g(threading, "threading");
    }
}
