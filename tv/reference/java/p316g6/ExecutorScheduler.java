package p316g6;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p213X5.Scheduler2;
import p222Y5.CompositeDisposable;
import p222Y5.Disposable;
import p222Y5.DisposableContainer;
import p255b6.DisposableHelper;
import p255b6.EmptyDisposable;
import p255b6.SequentialDisposable;
import p306f6.MpscLinkedQueue;
import p346j6.RxJavaPlugins;
import p356k6.Schedulers2;

/* JADX INFO: renamed from: g6.d, reason: use source file name */
/* JADX INFO: compiled from: ExecutorScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: c */
    public final boolean f13518c;

    /* JADX INFO: renamed from: d */
    public final boolean f13519d;

    /* JADX INFO: renamed from: e */
    public final Executor f13520e;

    /* JADX INFO: renamed from: g6.d$a */
    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final b f13521e;

        public a(b bVar) {
            this.f13521e = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.f13521e;
            bVar.f13524i.m10027a(ExecutorScheduler.this.m15189e(bVar));
        }
    }

    /* JADX INFO: renamed from: g6.d$b */
    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public static final class b extends AtomicReference<Runnable> implements Runnable, Disposable {

        /* JADX INFO: renamed from: e */
        public final SequentialDisposable f13523e;

        /* JADX INFO: renamed from: i */
        public final SequentialDisposable f13524i;

        public b(Runnable runnable) {
            super(runnable);
            this.f13523e = new SequentialDisposable();
            this.f13524i = new SequentialDisposable();
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            if (getAndSet(null) != null) {
                this.f13523e.dispose();
                this.f13524i.dispose();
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
                        this.f13523e.lazySet(DisposableHelper.DISPOSED);
                        SequentialDisposable sequentialDisposable = this.f13524i;
                    } finally {
                        lazySet(null);
                        this.f13523e.lazySet(DisposableHelper.DISPOSED);
                        this.f13524i.lazySet(DisposableHelper.DISPOSED);
                    }
                } catch (Throwable th) {
                    RxJavaPlugins.m18857k(th);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g6.d$c */
    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public static final class c extends Scheduler2.b implements Runnable {

        /* JADX INFO: renamed from: e */
        public final boolean f13525e;

        /* JADX INFO: renamed from: i */
        public final boolean f13526i;

        /* JADX INFO: renamed from: j */
        public final Executor f13527j;

        /* JADX INFO: renamed from: l */
        public volatile boolean f13529l;

        /* JADX INFO: renamed from: m */
        public final AtomicInteger f13530m = new AtomicInteger();

        /* JADX INFO: renamed from: n */
        public final CompositeDisposable f13531n = new CompositeDisposable();

        /* JADX INFO: renamed from: k */
        public final MpscLinkedQueue<Runnable> f13528k = new MpscLinkedQueue<>();

        /* JADX INFO: renamed from: g6.d$c$a */
        /* JADX INFO: compiled from: ExecutorScheduler.java */
        public static final class a extends AtomicBoolean implements Runnable, Disposable {

            /* JADX INFO: renamed from: e */
            public final Runnable f13532e;

            public a(Runnable runnable) {
                this.f13532e = runnable;
            }

            @Override // p222Y5.Disposable
            public void dispose() {
                lazySet(true);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.f13532e.run();
                    lazySet(true);
                } catch (Throwable th) {
                    try {
                        RxJavaPlugins.m18857k(th);
                        throw th;
                    } catch (Throwable th2) {
                        lazySet(true);
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g6.d$c$b */
        /* JADX INFO: compiled from: ExecutorScheduler.java */
        public static final class b extends AtomicInteger implements Runnable, Disposable {

            /* JADX INFO: renamed from: e */
            public final Runnable f13533e;

            /* JADX INFO: renamed from: i */
            public final DisposableContainer f13534i;

            /* JADX INFO: renamed from: j */
            public volatile Thread f13535j;

            public b(Runnable runnable, DisposableContainer disposableContainer) {
                this.f13533e = runnable;
                this.f13534i = disposableContainer;
            }

            /* JADX INFO: renamed from: a */
            public void m15192a() {
                DisposableContainer disposableContainer = this.f13534i;
                if (disposableContainer != null) {
                    disposableContainer.mo8290c(this);
                }
            }

            @Override // p222Y5.Disposable
            public void dispose() {
                while (true) {
                    int i9 = get();
                    if (i9 >= 2) {
                        return;
                    }
                    if (i9 == 0) {
                        if (compareAndSet(0, 4)) {
                            m15192a();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.f13535j;
                        if (thread != null) {
                            thread.interrupt();
                            this.f13535j = null;
                        }
                        set(4);
                        m15192a();
                        return;
                    }
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.f13535j = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.f13535j = null;
                        return;
                    }
                    try {
                        this.f13533e.run();
                        this.f13535j = null;
                        if (compareAndSet(1, 2)) {
                            m15192a();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        try {
                            RxJavaPlugins.m18857k(th);
                            throw th;
                        } catch (Throwable th2) {
                            this.f13535j = null;
                            if (compareAndSet(1, 2)) {
                                m15192a();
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

        /* JADX INFO: renamed from: g6.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorScheduler.java */
        public final class RunnableC7801c implements Runnable {

            /* JADX INFO: renamed from: e */
            public final SequentialDisposable f13536e;

            /* JADX INFO: renamed from: i */
            public final Runnable f13537i;

            public RunnableC7801c(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.f13536e = sequentialDisposable;
                this.f13537i = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f13536e.m10027a(c.this.mo7686b(this.f13537i));
            }
        }

        public c(Executor executor, boolean z9, boolean z10) {
            this.f13527j = executor;
            this.f13525e = z9;
            this.f13526i = z10;
        }

        @Override // p213X5.Scheduler2.b
        /* JADX INFO: renamed from: b */
        public Disposable mo7686b(Runnable runnable) {
            Disposable aVar;
            if (this.f13529l) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable runnableM18858l = RxJavaPlugins.m18858l(runnable);
            if (this.f13525e) {
                aVar = new b(runnableM18858l, this.f13531n);
                this.f13531n.mo8289b(aVar);
            } else {
                aVar = new a(runnableM18858l);
            }
            this.f13528k.offer(aVar);
            if (this.f13530m.getAndIncrement() == 0) {
                try {
                    this.f13527j.execute(this);
                } catch (RejectedExecutionException e9) {
                    this.f13529l = true;
                    this.f13528k.clear();
                    RxJavaPlugins.m18857k(e9);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return aVar;
        }

        @Override // p213X5.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo7358c(Runnable runnable, long j9, TimeUnit timeUnit) {
            if (j9 <= 0) {
                return mo7686b(runnable);
            }
            if (this.f13529l) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new RunnableC7801c(sequentialDisposable2, RxJavaPlugins.m18858l(runnable)), this.f13531n);
            this.f13531n.mo8289b(scheduledRunnable);
            Executor executor = this.f13527j;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.m15205a(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j9, timeUnit));
                } catch (RejectedExecutionException e9) {
                    this.f13529l = true;
                    RxJavaPlugins.m18857k(e9);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.m15205a(new DisposeOnCancel(d.f13539a.mo7357d(scheduledRunnable, j9, timeUnit)));
            }
            sequentialDisposable.m10027a(scheduledRunnable);
            return sequentialDisposable2;
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            if (this.f13529l) {
                return;
            }
            this.f13529l = true;
            this.f13531n.dispose();
            if (this.f13530m.getAndIncrement() == 0) {
                this.f13528k.clear();
            }
        }

        /* JADX INFO: renamed from: f */
        public void m15190f() {
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.f13528k;
            int iAddAndGet = 1;
            while (!this.f13529l) {
                while (true) {
                    Runnable runnablePoll = mpscLinkedQueue.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    runnablePoll.run();
                    if (this.f13529l) {
                        mpscLinkedQueue.clear();
                        return;
                    }
                }
                if (this.f13529l) {
                    mpscLinkedQueue.clear();
                    return;
                } else {
                    iAddAndGet = this.f13530m.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            mpscLinkedQueue.clear();
        }

        /* JADX INFO: renamed from: g */
        public void m15191g() {
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.f13528k;
            if (this.f13529l) {
                mpscLinkedQueue.clear();
                return;
            }
            mpscLinkedQueue.poll().run();
            if (this.f13529l) {
                mpscLinkedQueue.clear();
            } else if (this.f13530m.decrementAndGet() != 0) {
                this.f13527j.execute(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13526i) {
                m15191g();
            } else {
                m15190f();
            }
        }
    }

    /* JADX INFO: renamed from: g6.d$d */
    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f13539a = Schedulers2.m19756c();
    }

    public ExecutorScheduler(Executor executor, boolean z9, boolean z10) {
        this.f13520e = executor;
        this.f13518c = z9;
        this.f13519d = z10;
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo7356c() {
        return new c(this.f13520e, this.f13518c, this.f13519d);
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: d */
    public Disposable mo7357d(Runnable runnable, long j9, TimeUnit timeUnit) {
        Runnable runnableM18858l = RxJavaPlugins.m18858l(runnable);
        if (!(this.f13520e instanceof ScheduledExecutorService)) {
            b bVar = new b(runnableM18858l);
            bVar.f13523e.m10027a(d.f13539a.mo7357d(new a(bVar), j9, timeUnit));
            return bVar;
        }
        try {
            ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableM18858l, this.f13518c);
            scheduledDirectTask.m15184b(((ScheduledExecutorService) this.f13520e).schedule(scheduledDirectTask, j9, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e9) {
            RxJavaPlugins.m18857k(e9);
            return EmptyDisposable.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: e */
    public Disposable m15189e(Runnable runnable) {
        Runnable runnableM18858l = RxJavaPlugins.m18858l(runnable);
        try {
            if (this.f13520e instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableM18858l, this.f13518c);
                scheduledDirectTask.m15184b(((ExecutorService) this.f13520e).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            if (this.f13518c) {
                c.b bVar = new c.b(runnableM18858l, null);
                this.f13520e.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnableM18858l);
            this.f13520e.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e9) {
            RxJavaPlugins.m18857k(e9);
            return EmptyDisposable.INSTANCE;
        }
    }
}
