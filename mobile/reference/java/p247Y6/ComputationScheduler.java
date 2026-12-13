package p247Y6;

import androidx.p562lifecycle.C3554e;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p157P6.Scheduler2;
import p167Q6.CompositeDisposable;
import p167Q6.Disposable;
import p197T6.EmptyDisposable;
import p197T6.ListCompositeDisposable;

/* JADX INFO: renamed from: Y6.b, reason: use source file name */
/* JADX INFO: compiled from: ComputationScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ComputationScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: e */
    public static final b f12413e;

    /* JADX INFO: renamed from: f */
    public static final RxThreadFactory f12414f;

    /* JADX INFO: renamed from: g */
    public static final int f12415g = m13881e(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0).intValue());

    /* JADX INFO: renamed from: h */
    public static final c f12416h;

    /* JADX INFO: renamed from: c */
    public final ThreadFactory f12417c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<b> f12418d;

    /* JADX INFO: renamed from: Y6.b$a */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class a extends Scheduler2.b {

        /* JADX INFO: renamed from: e */
        public final ListCompositeDisposable f12419e;

        /* JADX INFO: renamed from: i */
        public final CompositeDisposable f12420i;

        /* JADX INFO: renamed from: j */
        public final ListCompositeDisposable f12421j;

        /* JADX INFO: renamed from: k */
        public final c f12422k;

        /* JADX INFO: renamed from: l */
        public volatile boolean f12423l;

        public a(c cVar) {
            this.f12422k = cVar;
            ListCompositeDisposable listCompositeDisposable = new ListCompositeDisposable();
            this.f12419e = listCompositeDisposable;
            CompositeDisposable compositeDisposable = new CompositeDisposable();
            this.f12420i = compositeDisposable;
            ListCompositeDisposable listCompositeDisposable2 = new ListCompositeDisposable();
            this.f12421j = listCompositeDisposable2;
            listCompositeDisposable2.mo10239b(listCompositeDisposable);
            listCompositeDisposable2.mo10239b(compositeDisposable);
        }

        @Override // p157P6.Scheduler2.b
        /* JADX INFO: renamed from: b */
        public Disposable mo9697b(Runnable runnable) {
            return this.f12423l ? EmptyDisposable.INSTANCE : this.f12422k.m13897f(runnable, 0L, TimeUnit.MILLISECONDS, this.f12419e);
        }

        @Override // p157P6.Scheduler2.b
        /* JADX INFO: renamed from: c */
        public Disposable mo9289c(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f12423l ? EmptyDisposable.INSTANCE : this.f12422k.m13897f(runnable, j10, timeUnit, this.f12420i);
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            if (this.f12423l) {
                return;
            }
            this.f12423l = true;
            this.f12421j.dispose();
        }
    }

    /* JADX INFO: renamed from: Y6.b$b */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f12424a;

        /* JADX INFO: renamed from: b */
        public final c[] f12425b;

        /* JADX INFO: renamed from: c */
        public long f12426c;

        public b(int i10, ThreadFactory threadFactory) {
            this.f12424a = i10;
            this.f12425b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f12425b[i11] = new c(threadFactory);
            }
        }

        /* JADX INFO: renamed from: a */
        public c m13883a() {
            int i10 = this.f12424a;
            if (i10 == 0) {
                return ComputationScheduler.f12416h;
            }
            c[] cVarArr = this.f12425b;
            long j10 = this.f12426c;
            this.f12426c = 1 + j10;
            return cVarArr[(int) (j10 % ((long) i10))];
        }

        /* JADX INFO: renamed from: b */
        public void m13884b() {
            for (c cVar : this.f12425b) {
                cVar.dispose();
            }
        }
    }

    /* JADX INFO: renamed from: Y6.b$c */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class c extends NewThreadWorker {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        f12416h = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f12414f = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        f12413e = bVar;
        bVar.m13884b();
    }

    public ComputationScheduler() {
        this(f12414f);
    }

    /* JADX INFO: renamed from: e */
    public static int m13881e(int i10, int i11) {
        return (i11 <= 0 || i11 > i10) ? i10 : i11;
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo9287c() {
        return new a(this.f12418d.get().m13883a());
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: d */
    public Disposable mo9288d(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f12418d.get().m13883a().m13898g(runnable, j10, timeUnit);
    }

    /* JADX INFO: renamed from: f */
    public void m13882f() {
        b bVar = new b(f12415g, this.f12417c);
        if (C3554e.m15112a(this.f12418d, f12413e, bVar)) {
            return;
        }
        bVar.m13884b();
    }

    public ComputationScheduler(ThreadFactory threadFactory) {
        this.f12417c = threadFactory;
        this.f12418d = new AtomicReference<>(f12413e);
        m13882f();
    }
}
