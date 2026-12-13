package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m3.t, reason: use source file name */
/* JADX INFO: compiled from: JavaExecutorServiceView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0002DEB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u0011J)\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\r\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010!\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010\u001bJ)\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020\u00192\n\u0010\u000b\u001a\u00060'R\u00020\u0000H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u0004\u0018\u00010\u00062\n\u0010\u000b\u001a\u00060'R\u00020\u0000H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00107\u001a\n 4*\u0004\u0018\u000103038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R,\u0010<\u001a\u001a\u0012\b\u0012\u00060'R\u00020\u000008j\f\u0012\b\u0012\u00060'R\u00020\u0000`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, m34209d2 = {"Lm3/t;", "Ljava/util/concurrent/AbstractExecutorService;", "Lm3/P;", "executor", "<init>", "(Lm3/P;)V", "Ljava/lang/Runnable;", "command", "Le7/E;", "execute", "(Ljava/lang/Runnable;)V", "task", "Ljava/util/concurrent/Future;", "submit", "(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;", "T", "result", "(Ljava/lang/Runnable;Ljava/lang/Object;)Ljava/util/concurrent/Future;", "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;", "shutdown", "()V", "", "shutdownNow", "()Ljava/util/List;", "", "isShutdown", "()Z", "isTerminated", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "awaitTermination", "(JLjava/util/concurrent/TimeUnit;)Z", "D", "Lm3/t$a;", "v", "(Lm3/t$a;)Lm3/t$a;", "Lm3/t$b;", "K", "(Lm3/t$b;)Z", "p", "(Lm3/t$b;)Ljava/lang/Runnable;", "n", "e", "Lm3/P;", "Ljava/util/concurrent/locks/ReentrantLock;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "j", "Ljava/util/concurrent/locks/Condition;", "stateChanged", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "k", "Ljava/util/LinkedHashSet;", "notStarted", "", "l", "I", "unfinished", "m", "Z", "shutDown", "a", "b", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class JavaExecutorServiceView extends AbstractExecutorService {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final WorkExecutor executor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ReentrantLock lock;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Condition stateChanged;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final LinkedHashSet<b> notStarted;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int unfinished;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean shutDown;

    /* JADX INFO: renamed from: m3.t$a */
    /* JADX INFO: compiled from: JavaExecutorServiceView.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Lm3/t$a;", "T", "Ljava/util/concurrent/FutureTask;", "Ljava/util/concurrent/Callable;", "callable", "<init>", "(Ljava/util/concurrent/Callable;)V", "", "t", "Le7/E;", "setException", "(Ljava/lang/Throwable;)V", "<set-?>", "e", "Ljava/lang/Throwable;", "a", "()Ljava/lang/Throwable;", "failure", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T> extends FutureTask<T> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public Throwable failure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Callable<T> callable) {
            super(callable);
            Intrinsics3.m34267g(callable, "callable");
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Throwable getFailure() {
            return this.failure;
        }

        @Override // java.util.concurrent.FutureTask
        public void setException(Throwable t10) {
            Intrinsics3.m34267g(t10, "t");
            super.setException(t10);
            if (isCancelled()) {
                return;
            }
            this.failure = t10;
        }
    }

    /* JADX INFO: renamed from: m3.t$b */
    /* JADX INFO: compiled from: JavaExecutorServiceView.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"Lm3/t$b;", "", "Ljava/lang/Runnable;", "command", "<init>", "(Lm3/t;Ljava/lang/Runnable;)V", "Le7/E;", "c", "()V", "a", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Runnable;)V", "", "b", "Z", "()Z", "e", "(Z)V", "started", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public Runnable command;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean started;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ JavaExecutorServiceView f37347c;

        public b(JavaExecutorServiceView javaExecutorServiceView, Runnable command) {
            Intrinsics3.m34267g(command, "command");
            this.f37347c = javaExecutorServiceView;
            this.command = command;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Runnable getCommand() {
            return this.command;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getStarted() {
            return this.started;
        }

        /* JADX INFO: renamed from: c */
        public final void m35060c() throws Throwable {
            Throwable failure;
            Runnable runnableM35055p = this.f37347c.m35055p(this);
            if (runnableM35055p == null) {
                return;
            }
            try {
                runnableM35055p.run();
                this.f37347c.m35054n();
                a aVar = runnableM35055p instanceof a ? (a) runnableM35055p : null;
                if (aVar != null && (failure = aVar.getFailure()) != null) {
                    throw failure;
                }
            } catch (Throwable th) {
                this.f37347c.m35054n();
                throw th;
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m35061d(Runnable runnable) {
            this.command = runnable;
        }

        /* JADX INFO: renamed from: e */
        public final void m35062e(boolean z9) {
            this.started = z9;
        }
    }

    /* JADX INFO: renamed from: m3.t$c */
    /* JADX INFO: compiled from: JavaExecutorServiceView.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public c(Object obj) {
            super(0, obj, b.class, "run", "run()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Throwable {
            ((b) this.receiver).m35060c();
        }
    }

    public JavaExecutorServiceView(WorkExecutor executor) {
        Intrinsics3.m34267g(executor, "executor");
        this.executor = executor;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.stateChanged = reentrantLock.newCondition();
        this.notStarted = new LinkedHashSet<>();
    }

    /* JADX INFO: renamed from: D */
    public final boolean m35052D() {
        return this.shutDown && this.unfinished == 0;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m35053K(b task) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (task.getStarted()) {
                return false;
            }
            if (this.notStarted.remove(task)) {
                task.m35061d(null);
                this.unfinished--;
                this.stateChanged.signalAll();
            }
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long timeout, TimeUnit unit) {
        Intrinsics3.m34267g(unit, "unit");
        long nanos = unit.toNanos(timeout);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        while (!m35052D()) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.stateChanged.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        return true;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        Intrinsics3.m34267g(command, "command");
        b bVar = new b(this, command);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.shutDown) {
                throw new RejectedExecutionException("The view of the executor has been shut down");
            }
            this.notStarted.add(bVar);
            this.unfinished++;
            reentrantLock.unlock();
            try {
                this.executor.mo34931d(new c(bVar));
            } catch (Throwable th) {
                if (!m35053K(bVar)) {
                    throw th;
                }
                throw new RejectedExecutionException("The executor refused the task", th);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.shutDown;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return m35052D();
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m35054n() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.unfinished--;
            this.stateChanged.signalAll();
            Unit unit = Unit.f31232a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: p */
    public final Runnable m35055p(b task) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!this.notStarted.remove(task)) {
                return null;
            }
            task.m35062e(true);
            return task.getCommand();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.shutDown = true;
            this.stateChanged.signalAll();
            Unit unit = Unit.f31232a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.shutDown = true;
            ArrayList arrayList = new ArrayList(this.notStarted.size());
            for (b bVar : this.notStarted) {
                Runnable command = bVar.getCommand();
                if (command != null) {
                    arrayList.add(command);
                }
                bVar.m35061d(null);
            }
            this.unfinished -= this.notStarted.size();
            this.notStarted.clear();
            this.stateChanged.signalAll();
            return arrayList;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable task) {
        Intrinsics3.m34267g(task, "task");
        Callable callable = Executors.callable(task, null);
        Intrinsics3.m34266f(callable, "callable(...)");
        return m35056v(new a(callable));
    }

    /* JADX INFO: renamed from: v */
    public final <T> a<T> m35056v(a<T> task) {
        try {
            execute(task);
        } catch (Throwable th) {
            if (th != task.getFailure()) {
                throw th;
            }
        }
        return task;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable task, T result) {
        Intrinsics3.m34267g(task, "task");
        Callable callable = Executors.callable(task, result);
        Intrinsics3.m34266f(callable, "callable(...)");
        return m35056v(new a<>(callable));
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> task) {
        Intrinsics3.m34267g(task, "task");
        return m35056v(new a<>(task));
    }
}
