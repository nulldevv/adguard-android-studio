package p402p2;

import androidx.work.WorkRequest;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p386n6.MutableCollections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference0Impl;

/* JADX INFO: renamed from: p2.l */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 22\u00020\u0001:\u0001\u001aB+\b\u0000\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0016*\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u0010.\u001a\u00020\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001a\u0010-R\u0014\u00101\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, m19802d2 = {"Lp2/l;", "Lp2/M;", "Lkotlin/Function2;", "", "", "Lm6/E;", "onUncaughtError", "", "keepAliveMillis", "<init>", "(Lkotlin/jvm/functions/Function2;J)V", "(Lkotlin/jvm/functions/Function2;)V", Action.NAME_ATTRIBUTE, "Lp2/K;", "b", "(Ljava/lang/String;)Lp2/K;", "", "threads", "Lp2/O;", "c", "(Ljava/lang/String;I)Lp2/O;", "Lp2/C;", "T", "executor", "g", "(Lp2/C;)Lp2/C;", "a", "Lkotlin/jvm/functions/Function2;", "J", "Lm6/g;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "Lm6/g;", "timer", DateTokenConverter.CONVERTER_KEY, "backgroundPool", "", "Ljava/lang/ref/WeakReference;", "Ljava/util/concurrent/ThreadPoolExecutor;", "e", "Ljava/util/List;", "ownedPools", "", "f", "Z", "closed", "()Lp2/K;", "main", "getBackground", "()Lp2/O;", "background", "h", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C6871l implements Threading {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<Throwable, String, Unit> onUncaughtError;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long keepAliveMillis;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy5<ScheduledThreadPoolExecutor> timer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy5<C6846C> backgroundPool;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<WeakReference<ThreadPoolExecutor>> ownedPools;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy5 main;

    /* JADX INFO: renamed from: p2.l$b */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp2/C;", "a", "()Lp2/C;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<C6846C> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C6846C invoke() {
            return new C6846C("background", 10, C6871l.this.keepAliveMillis, C6871l.this.onUncaughtError, new PropertyReference0Impl(C6871l.this.timer) { // from class: p2.l.b.a
                @Override // p522kotlin.jvm.internal.PropertyReference0Impl, p079I6.KProperty5
                public Object get() {
                    return ((Lazy5) this.receiver).getValue();
                }
            });
        }
    }

    /* JADX INFO: renamed from: p2.l$d */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp2/y;", "a", "()Lp2/y;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<C6884y> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C6884y invoke() {
            return new C6884y(C6871l.this.onUncaughtError, new PropertyReference0Impl(C6871l.this.timer) { // from class: p2.l.d.a
                @Override // p522kotlin.jvm.internal.PropertyReference0Impl, p079I6.KProperty5
                public Object get() {
                    return ((Lazy5) this.receiver).getValue();
                }
            });
        }
    }

    /* JADX INFO: renamed from: p2.l$f */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "a", "()Ljava/util/concurrent/ScheduledThreadPoolExecutor;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<ScheduledThreadPoolExecutor> {

        /* JADX INFO: renamed from: e */
        public static final f f19391e = new f();

        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledThreadPoolExecutor invoke() {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC6885z("multikit-timer", true));
            scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
            scheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
            return scheduledThreadPoolExecutor;
        }
    }

    /* JADX INFO: renamed from: p2.l$g */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Lp2/C;", "T", "Ljava/lang/ref/WeakReference;", "Ljava/util/concurrent/ThreadPoolExecutor;", "it", "", "a", "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<WeakReference<ThreadPoolExecutor>, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final g f19392e = new g();

        public g() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(WeakReference<ThreadPoolExecutor> it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(it.get() == null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6871l(Function2<? super Throwable, ? super String, Unit> onUncaughtError, long j9) {
        Intrinsics.m19859f(onUncaughtError, "onUncaughtError");
        this.onUncaughtError = onUncaughtError;
        this.keepAliveMillis = j9;
        this.timer = LazyJVM.m21605a(f.f19391e);
        this.backgroundPool = LazyJVM.m21605a(new b());
        this.ownedPools = new ArrayList();
        this.main = LazyJVM.m21605a(new d());
    }

    @Override // p402p2.Threading
    /* JADX INFO: renamed from: a */
    public SerialWorkExecutor mo22972a() {
        return (SerialWorkExecutor) this.main.getValue();
    }

    @Override // p402p2.Threading
    /* JADX INFO: renamed from: b */
    public SerialWorkExecutor mo22973b(String name) {
        Intrinsics.m19859f(name, "name");
        return (SerialWorkExecutor) m23051g(new C6853J(name, this.keepAliveMillis, this.onUncaughtError, new PropertyReference0Impl(this.timer) { // from class: p2.l.e
            @Override // p522kotlin.jvm.internal.PropertyReference0Impl, p079I6.KProperty5
            public Object get() {
                return ((Lazy5) this.receiver).getValue();
            }
        }));
    }

    @Override // p402p2.Threading
    /* JADX INFO: renamed from: c */
    public WorkExecutor mo22974c(String name, int threads) {
        Intrinsics.m19859f(name, "name");
        if (threads >= 1) {
            return m23051g(new C6846C(name, threads, this.keepAliveMillis, this.onUncaughtError, new PropertyReference0Impl(this.timer) { // from class: p2.l.c
                @Override // p522kotlin.jvm.internal.PropertyReference0Impl, p079I6.KProperty5
                public Object get() {
                    return ((Lazy5) this.receiver).getValue();
                }
            }));
        }
        throw new IllegalArgumentException(("threads must be at least one: " + threads).toString());
    }

    /* JADX INFO: renamed from: g */
    public final <T extends C6846C> T m23051g(T executor) {
        synchronized (this.ownedPools) {
            try {
                if (this.closed) {
                    executor.m22954j();
                } else {
                    MutableCollections.m22347I(this.ownedPools, g.f19392e);
                    this.ownedPools.add(new WeakReference<>(executor.getPool()));
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executor;
    }

    @Override // p402p2.Threading
    public WorkExecutor getBackground() {
        return this.backgroundPool.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6871l(Function2<? super Throwable, ? super String, Unit> onUncaughtError) {
        this(onUncaughtError, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        Intrinsics.m19859f(onUncaughtError, "onUncaughtError");
    }
}
