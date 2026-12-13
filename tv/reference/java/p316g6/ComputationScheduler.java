package p316g6;

import androidx.p516lifecycle.C2833e;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p213X5.Scheduler2;
import p222Y5.CompositeDisposable;
import p222Y5.Disposable;
import p255b6.EmptyDisposable;
import p255b6.ListCompositeDisposable;

/* JADX INFO: renamed from: g6.b, reason: use source file name */
/* JADX INFO: compiled from: ComputationScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ComputationScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: e */
    public static final b f13503e;

    /* JADX INFO: renamed from: f */
    public static final RxThreadFactory f13504f;

    /* JADX INFO: renamed from: g */
    public static final int f13505g = m15185e(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0).intValue());

    /* JADX INFO: renamed from: h */
    public static final c f13506h;

    /* JADX INFO: renamed from: c */
    public final ThreadFactory f13507c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<b> f13508d;

    /* JADX INFO: renamed from: g6.b$a */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class a extends Scheduler2.b {

        /* JADX INFO: renamed from: e */
        public final ListCompositeDisposable f13509e;

        /* JADX INFO: renamed from: i */
        public final CompositeDisposable f13510i;

        /* JADX INFO: renamed from: j */
        public final ListCompositeDisposable f13511j;

        /* JADX INFO: renamed from: k */
        public final c f13512k;

        /* JADX INFO: renamed from: l */
        public volatile boolean f13513l;

        public a(c cVar) {
            this.f13512k = cVar;
            ListCompositeDisposable listCompositeDisposable = new ListCompositeDisposable();
            this.f13509e = listCompositeDisposable;
            CompositeDisposable compositeDisposable = new CompositeDisposable();
            this.f13510i = compositeDisposable;
            ListCompositeDisposable listCompositeDisposable2 = new ListCompositeDisposable();
            this.f13511j = listCompositeDisposable2;
            listCompositeDisposable2.mo8289b(listCompositeDisposable);
            listCompositeDisposable2.mo8289b(compositeDisposable);
        }

        @Override // p213X5.Scheduler2.b
        /* JADX INFO: renamed from: b */
        public Disposable mo7686b(Runnable runnable) {
            return this.f13513l ? EmptyDisposable.INSTANCE : this.f13512k.m15201f(runnable, 0L, TimeUnit.MILLISECONDS, this.f13509e);
        }

        @Override // p213X5.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo7358c(Runnable runnable, long j9, TimeUnit timeUnit) {
            return this.f13513l ? EmptyDisposable.INSTANCE : this.f13512k.m15201f(runnable, j9, timeUnit, this.f13510i);
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            if (this.f13513l) {
                return;
            }
            this.f13513l = true;
            this.f13511j.dispose();
        }
    }

    /* JADX INFO: renamed from: g6.b$b */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f13514a;

        /* JADX INFO: renamed from: b */
        public final c[] f13515b;

        /* JADX INFO: renamed from: c */
        public long f13516c;

        public b(int i9, ThreadFactory threadFactory) {
            this.f13514a = i9;
            this.f13515b = new c[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                this.f13515b[i10] = new c(threadFactory);
            }
        }

        /* JADX INFO: renamed from: a */
        public c m15187a() {
            int i9 = this.f13514a;
            if (i9 == 0) {
                return ComputationScheduler.f13506h;
            }
            c[] cVarArr = this.f13515b;
            long j9 = this.f13516c;
            this.f13516c = 1 + j9;
            return cVarArr[(int) (j9 % ((long) i9))];
        }

        /* JADX INFO: renamed from: b */
        public void m15188b() {
            for (c cVar : this.f13515b) {
                cVar.dispose();
            }
        }
    }

    /* JADX INFO: renamed from: g6.b$c */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class c extends NewThreadWorker {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        f13506h = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f13504f = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        f13503e = bVar;
        bVar.m15188b();
    }

    public ComputationScheduler() {
        this(f13504f);
    }

    /* JADX INFO: renamed from: e */
    public static int m15185e(int i9, int i10) {
        return (i10 <= 0 || i10 > i9) ? i9 : i10;
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo7356c() {
        return new a(this.f13508d.get().m15187a());
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: d */
    public Disposable mo7357d(Runnable runnable, long j9, TimeUnit timeUnit) {
        return this.f13508d.get().m15187a().m15202g(runnable, j9, timeUnit);
    }

    /* JADX INFO: renamed from: f */
    public void m15186f() {
        b bVar = new b(f13505g, this.f13507c);
        if (C2833e.m9462a(this.f13508d, f13503e, bVar)) {
            return;
        }
        bVar.m15188b();
    }

    public ComputationScheduler(ThreadFactory threadFactory) {
        this.f13507c = threadFactory;
        this.f13508d = new AtomicReference<>(f13503e);
        m15186f();
    }
}
