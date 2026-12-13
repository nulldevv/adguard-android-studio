package p402p2;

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
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.s, reason: use source file name */
/* JADX INFO: compiled from: JavaExecutorServiceView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0002CDB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u0011J)\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\r\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010!\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010\u001bJ)\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020\u00192\n\u0010\u000b\u001a\u00060'R\u00020\u0000H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u0004\u0018\u00010\u00062\n\u0010\u000b\u001a\u00060'R\u00020\u0000H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00107\u001a\n 4*\u0004\u0018\u000103038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R,\u0010<\u001a\u001a\u0012\b\u0012\u00060'R\u00020\u000008j\f\u0012\b\u0012\u00060'R\u00020\u0000`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010A¨\u0006E"}, m19802d2 = {"Lp2/s;", "Ljava/util/concurrent/AbstractExecutorService;", "Lp2/O;", "executor", "<init>", "(Lp2/O;)V", "Ljava/lang/Runnable;", "command", "Lm6/E;", "execute", "(Ljava/lang/Runnable;)V", "task", "Ljava/util/concurrent/Future;", "submit", "(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;", "T", "result", "(Ljava/lang/Runnable;Ljava/lang/Object;)Ljava/util/concurrent/Future;", "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;", "shutdown", "()V", "", "shutdownNow", "()Ljava/util/List;", "", "isShutdown", "()Z", "isTerminated", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "awaitTermination", "(JLjava/util/concurrent/TimeUnit;)Z", "B", "Lp2/s$a;", "u", "(Lp2/s$a;)Lp2/s$a;", "Lp2/s$b;", "J", "(Lp2/s$b;)Z", "o", "(Lp2/s$b;)Ljava/lang/Runnable;", "m", "e", "Lp2/O;", "Ljava/util/concurrent/locks/ReentrantLock;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "j", "Ljava/util/concurrent/locks/Condition;", "stateChanged", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "k", "Ljava/util/LinkedHashSet;", "notStarted", "", "l", "I", "unfinished", "Z", "shutDown", "a", "b", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: p2.s$a */
    /* JADX INFO: compiled from: JavaExecutorServiceView.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"Lp2/s$a;", "T", "Ljava/util/concurrent/FutureTask;", "Ljava/util/concurrent/Callable;", "callable", "<init>", "(Ljava/util/concurrent/Callable;)V", "", "t", "Lm6/E;", "setException", "(Ljava/lang/Throwable;)V", "<set-?>", "e", "Ljava/lang/Throwable;", "a", "()Ljava/lang/Throwable;", "failure", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<T> extends FutureTask<T> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public Throwable failure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Callable<T> callable) {
            super(callable);
            Intrinsics.m19859f(callable, "callable");
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Throwable getFailure() {
            return this.failure;
        }

        @Override // java.util.concurrent.FutureTask
        public void setException(Throwable t9) {
            Intrinsics.m19859f(t9, "t");
            super.setException(t9);
            if (isCancelled()) {
                return;
            }
            this.failure = t9;
        }
    }

    /* JADX INFO: renamed from: p2.s$b */
    /* JADX INFO: compiled from: JavaExecutorServiceView.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"Lp2/s$b;", "", "Ljava/lang/Runnable;", "command", "<init>", "(Lp2/s;Ljava/lang/Runnable;)V", "Lm6/E;", "c", "()V", "a", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Runnable;)V", "", "b", "Z", "()Z", "e", "(Z)V", "started", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public Runnable command;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean started;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ JavaExecutorServiceView f19412c;

        public b(JavaExecutorServiceView javaExecutorServiceView, Runnable command) {
            Intrinsics.m19859f(command, "command");
            this.f19412c = javaExecutorServiceView;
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
        public final void m23077c() throws Throwable {
            Throwable failure;
            Runnable runnableM23072o = this.f19412c.m23072o(this);
            if (runnableM23072o == null) {
                return;
            }
            try {
                runnableM23072o.run();
                this.f19412c.m23071m();
                a aVar = runnableM23072o instanceof a ? (a) runnableM23072o : null;
                if (aVar != null && (failure = aVar.getFailure()) != null) {
                    throw failure;
                }
            } catch (Throwable th) {
                this.f19412c.m23071m();
                throw th;
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m23078d(Runnable runnable) {
            this.command = runnable;
        }

        /* JADX INFO: renamed from: e */
        public final void m23079e(boolean z9) {
            this.started = z9;
        }
    }

    /* JADX INFO: renamed from: p2.s$c */
    /* JADX INFO: compiled from: JavaExecutorServiceView.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
        public c(Object obj) {
            super(0, obj, b.class, "run", "run()V", 0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Throwable {
            ((b) this.receiver).m23077c();
        }
    }

    public JavaExecutorServiceView(WorkExecutor executor) {
        Intrinsics.m19859f(executor, "executor");
        this.executor = executor;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.stateChanged = reentrantLock.newCondition();
        this.notStarted = new LinkedHashSet<>();
    }

    /* JADX INFO: renamed from: B */
    public final boolean m23069B() {
        return this.shutDown && this.unfinished == 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m23070J(b task) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (task.getStarted()) {
                return false;
            }
            if (this.notStarted.remove(task)) {
                task.m23078d(null);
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
        Intrinsics.m19859f(unit, "unit");
        long nanos = unit.toNanos(timeout);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        while (!m23069B()) {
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
        Intrinsics.m19859f(command, "command");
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
                this.executor.mo22949a(new c(bVar));
            } catch (Throwable th) {
                if (!m23070J(bVar)) {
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
            return m23069B();
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m23071m() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.unfinished--;
            this.stateChanged.signalAll();
            Unit unit = Unit.f18551a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: o */
    public final Runnable m23072o(b task) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!this.notStarted.remove(task)) {
                return null;
            }
            task.m23079e(true);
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
            Unit unit = Unit.f18551a;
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
                bVar.m23078d(null);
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
        Intrinsics.m19859f(task, "task");
        Callable callable = Executors.callable(task, null);
        Intrinsics.m19858e(callable, "callable(...)");
        return m23073u(new a(callable));
    }

    /* JADX INFO: renamed from: u */
    public final <T> a<T> m23073u(a<T> task) {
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
        Intrinsics.m19859f(task, "task");
        Callable callable = Executors.callable(task, result);
        Intrinsics.m19858e(callable, "callable(...)");
        return m23073u(new a<>(callable));
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> task) {
        Intrinsics.m19859f(task, "task");
        return m23073u(new a<>(task));
    }
}
