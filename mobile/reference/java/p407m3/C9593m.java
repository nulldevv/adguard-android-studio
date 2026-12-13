package p407m3;

import androidx.work.WorkRequest;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.MutableCollections;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference0Impl;

/* JADX INFO: renamed from: m3.m */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 22\u00020\u0001:\u0001\u001aB+\b\u0000\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0016*\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u0010.\u001a\u00020\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001a\u0010-R\u0014\u00101\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, m34209d2 = {"Lm3/m;", "Lm3/N;", "Lkotlin/Function2;", "", "", "Le7/E;", "onUncaughtError", "", "keepAliveMillis", "<init>", "(Lkotlin/jvm/functions/Function2;J)V", "(Lkotlin/jvm/functions/Function2;)V", Action.NAME_ATTRIBUTE, "Lm3/L;", "b", "(Ljava/lang/String;)Lm3/L;", "", "threads", "Lm3/P;", "c", "(Ljava/lang/String;I)Lm3/P;", "Lm3/D;", "T", "executor", "g", "(Lm3/D;)Lm3/D;", "a", "Lkotlin/jvm/functions/Function2;", "J", "Le7/g;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "Le7/g;", "timer", DateTokenConverter.CONVERTER_KEY, "backgroundPool", "", "Ljava/lang/ref/WeakReference;", "Ljava/util/concurrent/ThreadPoolExecutor;", "e", "Ljava/util/List;", "ownedPools", "", "f", "Z", "closed", "()Lm3/L;", "main", "getBackground", "()Lm3/P;", "background", "h", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C9593m implements Threading {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<Throwable, String, Unit> onUncaughtError;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long keepAliveMillis;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy5<ScheduledThreadPoolExecutor> timer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy5<C9567D> backgroundPool;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<WeakReference<ThreadPoolExecutor>> ownedPools;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy5 main;

    /* JADX INFO: renamed from: m3.m$b */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/D;", "a", "()Lm3/D;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<C9567D> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C9567D invoke() {
            return new C9567D("background", 10, C9593m.this.keepAliveMillis, C9593m.this.onUncaughtError, new PropertyReference0Impl(C9593m.this.timer) { // from class: m3.m.b.a
                @Override // p568kotlin.jvm.internal.PropertyReference0Impl, p008A7.KProperty5
                public Object get() {
                    return ((Lazy5) this.receiver).getValue();
                }
            });
        }
    }

    /* JADX INFO: renamed from: m3.m$d */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/z;", "a", "()Lm3/z;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<C9606z> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C9606z invoke() {
            return new C9606z(C9593m.this.onUncaughtError, new PropertyReference0Impl(C9593m.this.timer) { // from class: m3.m.d.a
                @Override // p568kotlin.jvm.internal.PropertyReference0Impl, p008A7.KProperty5
                public Object get() {
                    return ((Lazy5) this.receiver).getValue();
                }
            });
        }
    }

    /* JADX INFO: renamed from: m3.m$f */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "a", "()Ljava/util/concurrent/ScheduledThreadPoolExecutor;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<ScheduledThreadPoolExecutor> {

        /* JADX INFO: renamed from: e */
        public static final f f37326e = new f();

        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledThreadPoolExecutor invoke() {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC9564A("multikit-timer", true));
            scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
            scheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
            return scheduledThreadPoolExecutor;
        }
    }

    /* JADX INFO: renamed from: m3.m$g */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lm3/D;", "T", "Ljava/lang/ref/WeakReference;", "Ljava/util/concurrent/ThreadPoolExecutor;", "it", "", "a", "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<WeakReference<ThreadPoolExecutor>, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final g f37327e = new g();

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(WeakReference<ThreadPoolExecutor> it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(it.get() == null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C9593m(Function2<? super Throwable, ? super String, Unit> onUncaughtError, long j10) {
        Intrinsics3.m34267g(onUncaughtError, "onUncaughtError");
        this.onUncaughtError = onUncaughtError;
        this.keepAliveMillis = j10;
        this.timer = LazyJVM.m27662b(f.f37326e);
        this.backgroundPool = LazyJVM.m27662b(new b());
        this.ownedPools = new ArrayList();
        this.main = LazyJVM.m27662b(new d());
    }

    @Override // p407m3.Threading
    /* JADX INFO: renamed from: a */
    public SerialWorkExecutor mo34953a() {
        return (SerialWorkExecutor) this.main.getValue();
    }

    @Override // p407m3.Threading
    /* JADX INFO: renamed from: b */
    public SerialWorkExecutor mo34954b(String name) {
        Intrinsics3.m34267g(name, "name");
        return (SerialWorkExecutor) m35034g(new C9574K(name, this.keepAliveMillis, this.onUncaughtError, new PropertyReference0Impl(this.timer) { // from class: m3.m.e
            @Override // p568kotlin.jvm.internal.PropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((Lazy5) this.receiver).getValue();
            }
        }));
    }

    @Override // p407m3.Threading
    /* JADX INFO: renamed from: c */
    public WorkExecutor mo34955c(String name, int threads) {
        Intrinsics3.m34267g(name, "name");
        if (threads >= 1) {
            return m35034g(new C9567D(name, threads, this.keepAliveMillis, this.onUncaughtError, new PropertyReference0Impl(this.timer) { // from class: m3.m.c
                @Override // p568kotlin.jvm.internal.PropertyReference0Impl, p008A7.KProperty5
                public Object get() {
                    return ((Lazy5) this.receiver).getValue();
                }
            }));
        }
        throw new IllegalArgumentException(("threads must be at least one: " + threads).toString());
    }

    /* JADX INFO: renamed from: g */
    public final <T extends C9567D> T m35034g(T executor) {
        synchronized (this.ownedPools) {
            try {
                if (this.closed) {
                    executor.m34935j();
                } else {
                    MutableCollections.m28646I(this.ownedPools, g.f37327e);
                    this.ownedPools.add(new WeakReference<>(executor.getPool()));
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executor;
    }

    @Override // p407m3.Threading
    public WorkExecutor getBackground() {
        return this.backgroundPool.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9593m(Function2<? super Throwable, ? super String, Unit> onUncaughtError) {
        this(onUncaughtError, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        Intrinsics3.m34267g(onUncaughtError, "onUncaughtError");
    }
}
