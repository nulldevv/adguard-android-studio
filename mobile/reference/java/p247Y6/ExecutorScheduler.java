package p247Y6;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p157P6.Scheduler2;
import p167Q6.CompositeDisposable;
import p167Q6.Disposable;
import p167Q6.DisposableContainer;
import p197T6.DisposableHelper;
import p197T6.EmptyDisposable;
import p197T6.SequentialDisposable;
import p237X6.MpscLinkedQueue;
import p283b7.RxJavaPlugins;
import p294c7.Schedulers2;

/* JADX INFO: renamed from: Y6.d, reason: use source file name */
/* JADX INFO: compiled from: ExecutorScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ExecutorScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: c */
    public final boolean f12428c;

    /* JADX INFO: renamed from: d */
    public final boolean f12429d;

    /* JADX INFO: renamed from: e */
    public final Executor f12430e;

    /* JADX INFO: renamed from: Y6.d$a */
    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final b f12431e;

        public a(b bVar) {
            this.f12431e = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.f12431e;
            bVar.f12434i.m11628a(ExecutorScheduler.this.m13885e(bVar));
        }
    }

    /* JADX INFO: renamed from: Y6.d$b */
    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public static final class b extends AtomicReference<Runnable> implements Runnable, Disposable {

        /* JADX INFO: renamed from: e */
        public final SequentialDisposable f12433e;

        /* JADX INFO: renamed from: i */
        public final SequentialDisposable f12434i;

        public b(Runnable runnable) {
            super(runnable);
            this.f12433e = new SequentialDisposable();
            this.f12434i = new SequentialDisposable();
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            if (getAndSet(null) != null) {
                this.f12433e.dispose();
                this.f12434i.dispose();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        this.f12433e.lazySet(DisposableHelper.DISPOSED);
                        SequentialDisposable sequentialDisposable = this.f12434i;
                    } finally {
                        lazySet(null);
                        this.f12433e.lazySet(DisposableHelper.DISPOSED);
                        this.f12434i.lazySet(DisposableHelper.DISPOSED);
                    }
                } catch (Throwable th) {
                    RxJavaPlugins.m15686k(th);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Y6.d$c */
    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public static final class c extends Scheduler2.b implements Runnable {

        /* JADX INFO: renamed from: e */
        public final boolean f12435e;

        /* JADX INFO: renamed from: i */
        public final boolean f12436i;

        /* JADX INFO: renamed from: j */
        public final Executor f12437j;

        /* JADX INFO: renamed from: l */
        public volatile boolean f12439l;

        /* JADX INFO: renamed from: m */
        public final AtomicInteger f12440m = new AtomicInteger();

        /* JADX INFO: renamed from: n */
        public final CompositeDisposable f12441n = new CompositeDisposable();

        /* JADX INFO: renamed from: k */
        public final MpscLinkedQueue<Runnable> f12438k = new MpscLinkedQueue<>();

        /* JADX INFO: renamed from: Y6.d$c$a */
        /* JADX INFO: compiled from: ExecutorScheduler.java */
        public static final class a extends AtomicBoolean implements Runnable, Disposable {

            /* JADX INFO: renamed from: e */
            public final Runnable f12442e;

            public a(Runnable runnable) {
                this.f12442e = runnable;
            }

            @Override // p167Q6.Disposable
            public void dispose() {
                lazySet(true);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.f12442e.run();
                    lazySet(true);
                } catch (Throwable th) {
                    try {
                        RxJavaPlugins.m15686k(th);
                        throw th;
                    } catch (Throwable th2) {
                        lazySet(true);
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: Y6.d$c$b */
        /* JADX INFO: compiled from: ExecutorScheduler.java */
        public static final class b extends AtomicInteger implements Runnable, Disposable {

            /* JADX INFO: renamed from: e */
            public final Runnable f12443e;

            /* JADX INFO: renamed from: i */
            public final DisposableContainer f12444i;

            /* JADX INFO: renamed from: j */
            public volatile Thread f12445j;

            public b(Runnable runnable, DisposableContainer disposableContainer) {
                this.f12443e = runnable;
                this.f12444i = disposableContainer;
            }

            /* JADX INFO: renamed from: a */
            public void m13888a() {
                DisposableContainer disposableContainer = this.f12444i;
                if (disposableContainer != null) {
                    disposableContainer.mo10238a(this);
                }
            }

            @Override // p167Q6.Disposable
            public void dispose() {
                while (true) {
                    int i10 = get();
                    if (i10 >= 2) {
                        return;
                    }
                    if (i10 == 0) {
                        if (compareAndSet(0, 4)) {
                            m13888a();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.f12445j;
                        if (thread != null) {
                            thread.interrupt();
                            this.f12445j = null;
                        }
                        set(4);
                        m13888a();
                        return;
                    }
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.f12445j = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.f12445j = null;
                        return;
                    }
                    try {
                        this.f12443e.run();
                        this.f12445j = null;
                        if (compareAndSet(1, 2)) {
                            m13888a();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        try {
                            RxJavaPlugins.m15686k(th);
                            throw th;
                        } catch (Throwable th2) {
                            this.f12445j = null;
                            if (compareAndSet(1, 2)) {
                                m13888a();
                            } else {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            }
                            throw th2;
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: Y6.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorScheduler.java */
        public final class RunnableC11014c implements Runnable {

            /* JADX INFO: renamed from: e */
            public final SequentialDisposable f12446e;

            /* JADX INFO: renamed from: i */
            public final Runnable f12447i;

            public RunnableC11014c(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.f12446e = sequentialDisposable;
                this.f12447i = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f12446e.m11628a(c.this.mo9697b(this.f12447i));
            }
        }

        public c(Executor executor, boolean z9, boolean z10) {
            this.f12437j = executor;
            this.f12435e = z9;
            this.f12436i = z10;
        }

        @Override // p157P6.Scheduler2.b
        /* JADX INFO: renamed from: b */
        public Disposable mo9697b(Runnable runnable) {
            Disposable aVar;
            if (this.f12439l) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable runnableM15687l = RxJavaPlugins.m15687l(runnable);
            if (this.f12435e) {
                aVar = new b(runnableM15687l, this.f12441n);
                this.f12441n.mo10239b(aVar);
            } else {
                aVar = new a(runnableM15687l);
            }
            this.f12438k.offer(aVar);
            if (this.f12440m.getAndIncrement() == 0) {
                try {
                    this.f12437j.execute(this);
                } catch (RejectedExecutionException e10) {
                    this.f12439l = true;
                    this.f12438k.clear();
                    RxJavaPlugins.m15686k(e10);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return aVar;
        }

        @Override // p157P6.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo9289c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (j10 <= 0) {
                return mo9697b(runnable);
            }
            if (this.f12439l) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new RunnableC11014c(sequentialDisposable2, RxJavaPlugins.m15687l(runnable)), this.f12441n);
            this.f12441n.mo10239b(scheduledRunnable);
            Executor executor = this.f12437j;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.m13901a(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j10, timeUnit));
                } catch (RejectedExecutionException e10) {
                    this.f12439l = true;
                    RxJavaPlugins.m15686k(e10);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.m13901a(new DisposeOnCancel(d.f12449a.mo9288d(scheduledRunnable, j10, timeUnit)));
            }
            sequentialDisposable.m11628a(scheduledRunnable);
            return sequentialDisposable2;
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            if (this.f12439l) {
                return;
            }
            this.f12439l = true;
            this.f12441n.dispose();
            if (this.f12440m.getAndIncrement() == 0) {
                this.f12438k.clear();
            }
        }

        /* JADX INFO: renamed from: f */
        public void m13886f() {
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.f12438k;
            int iAddAndGet = 1;
            while (!this.f12439l) {
                while (true) {
                    Runnable runnablePoll = mpscLinkedQueue.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    runnablePoll.run();
                    if (this.f12439l) {
                        mpscLinkedQueue.clear();
                        return;
                    }
                }
                if (this.f12439l) {
                    mpscLinkedQueue.clear();
                    return;
                } else {
                    iAddAndGet = this.f12440m.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            mpscLinkedQueue.clear();
        }

        /* JADX INFO: renamed from: g */
        public void m13887g() {
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.f12438k;
            if (this.f12439l) {
                mpscLinkedQueue.clear();
                return;
            }
            mpscLinkedQueue.poll().run();
            if (this.f12439l) {
                mpscLinkedQueue.clear();
            } else if (this.f12440m.decrementAndGet() != 0) {
                this.f12437j.execute(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12436i) {
                m13887g();
            } else {
                m13886f();
            }
        }
    }

    /* JADX INFO: renamed from: Y6.d$d */
    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f12449a = Schedulers2.m16386c();
    }

    public ExecutorScheduler(Executor executor, boolean z9, boolean z10) {
        this.f12430e = executor;
        this.f12428c = z9;
        this.f12429d = z10;
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo9287c() {
        return new c(this.f12430e, this.f12428c, this.f12429d);
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: d */
    public Disposable mo9288d(Runnable runnable, long j10, TimeUnit timeUnit) {
        Runnable runnableM15687l = RxJavaPlugins.m15687l(runnable);
        if (!(this.f12430e instanceof ScheduledExecutorService)) {
            b bVar = new b(runnableM15687l);
            bVar.f12433e.m11628a(d.f12449a.mo9288d(new a(bVar), j10, timeUnit));
            return bVar;
        }
        try {
            ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableM15687l, this.f12428c);
            scheduledDirectTask.m13880b(((ScheduledExecutorService) this.f12430e).schedule(scheduledDirectTask, j10, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e10) {
            RxJavaPlugins.m15686k(e10);
            return EmptyDisposable.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: e */
    public Disposable m13885e(Runnable runnable) {
        Runnable runnableM15687l = RxJavaPlugins.m15687l(runnable);
        try {
            if (this.f12430e instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableM15687l, this.f12428c);
                scheduledDirectTask.m13880b(((ExecutorService) this.f12430e).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            if (this.f12428c) {
                c.b bVar = new c.b(runnableM15687l, null);
                this.f12430e.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnableM15687l);
            this.f12430e.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e10) {
            RxJavaPlugins.m15686k(e10);
            return EmptyDisposable.INSTANCE;
        }
    }
}
