package p227W6;

import p157P6.ObservableSource;
import p157P6.Observer2;
import p157P6.Scheduler2;
import p167Q6.Disposable;
import p177R6.C1895b;
import p197T6.DisposableHelper;
import p217V6.BasicIntQueueDisposable;
import p247Y6.TrampolineScheduler;
import p268a7.QueueDisposable;
import p268a7.SimpleQueue;
import p268a7.SpscLinkedArrayQueue;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: W6.b, reason: use source file name */
/* JADX INFO: compiled from: ObservableObserveOn.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: i */
    public final Scheduler2 f11813i;

    /* JADX INFO: renamed from: j */
    public final boolean f11814j;

    /* JADX INFO: renamed from: k */
    public final int f11815k;

    /* JADX INFO: renamed from: W6.b$a */
    /* JADX INFO: compiled from: ObservableObserveOn.java */
    public static final class a<T> extends BasicIntQueueDisposable<T> implements Observer2<T>, Runnable {

        /* JADX INFO: renamed from: e */
        public final Observer2<? super T> f11816e;

        /* JADX INFO: renamed from: i */
        public final Scheduler2.b f11817i;

        /* JADX INFO: renamed from: j */
        public final boolean f11818j;

        /* JADX INFO: renamed from: k */
        public final int f11819k;

        /* JADX INFO: renamed from: l */
        public SimpleQueue<T> f11820l;

        /* JADX INFO: renamed from: m */
        public Disposable f11821m;

        /* JADX INFO: renamed from: n */
        public Throwable f11822n;

        /* JADX INFO: renamed from: o */
        public volatile boolean f11823o;

        /* JADX INFO: renamed from: p */
        public volatile boolean f11824p;

        /* JADX INFO: renamed from: q */
        public int f11825q;

        /* JADX INFO: renamed from: r */
        public boolean f11826r;

        public a(Observer2<? super T> observer2, Scheduler2.b bVar, boolean z9, int i10) {
            this.f11816e = observer2;
            this.f11817i = bVar;
            this.f11818j = z9;
            this.f11819k = i10;
        }

        @Override // p157P6.Observer2
        /* JADX INFO: renamed from: a */
        public void mo9691a() {
            if (this.f11823o) {
                return;
            }
            this.f11823o = true;
            m13128i();
        }

        @Override // p157P6.Observer2
        /* JADX INFO: renamed from: b */
        public void mo9692b(Disposable disposable) {
            if (DisposableHelper.validate(this.f11821m, disposable)) {
                this.f11821m = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iRequestFusion = queueDisposable.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.f11825q = iRequestFusion;
                        this.f11820l = queueDisposable;
                        this.f11823o = true;
                        this.f11816e.mo9692b(this);
                        m13128i();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f11825q = iRequestFusion;
                        this.f11820l = queueDisposable;
                        this.f11816e.mo9692b(this);
                        return;
                    }
                }
                this.f11820l = new SpscLinkedArrayQueue(this.f11819k);
                this.f11816e.mo9692b(this);
            }
        }

        @Override // p157P6.Observer2
        /* JADX INFO: renamed from: c */
        public void mo9693c(T t10) {
            if (this.f11823o) {
                return;
            }
            if (this.f11825q != 2) {
                this.f11820l.offer(t10);
            }
            m13128i();
        }

        @Override // p268a7.SimpleQueue
        public void clear() {
            this.f11820l.clear();
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            if (this.f11824p) {
                return;
            }
            this.f11824p = true;
            this.f11821m.dispose();
            this.f11817i.dispose();
            if (this.f11826r || getAndIncrement() != 0) {
                return;
            }
            this.f11820l.clear();
        }

        /* JADX INFO: renamed from: f */
        public boolean m13125f(boolean z9, boolean z10, Observer2<? super T> observer2) {
            if (this.f11824p) {
                this.f11820l.clear();
                return true;
            }
            if (!z9) {
                return false;
            }
            Throwable th = this.f11822n;
            if (this.f11818j) {
                if (!z10) {
                    return false;
                }
                this.f11824p = true;
                if (th != null) {
                    observer2.onError(th);
                } else {
                    observer2.mo9691a();
                }
                this.f11817i.dispose();
                return true;
            }
            if (th != null) {
                this.f11824p = true;
                this.f11820l.clear();
                observer2.onError(th);
                this.f11817i.dispose();
                return true;
            }
            if (!z10) {
                return false;
            }
            this.f11824p = true;
            observer2.mo9691a();
            this.f11817i.dispose();
            return true;
        }

        /* JADX INFO: renamed from: g */
        public void m13126g() {
            int iAddAndGet = 1;
            while (!this.f11824p) {
                boolean z9 = this.f11823o;
                Throwable th = this.f11822n;
                if (!this.f11818j && z9 && th != null) {
                    this.f11824p = true;
                    this.f11816e.onError(this.f11822n);
                    this.f11817i.dispose();
                    return;
                }
                this.f11816e.mo9693c(null);
                if (z9) {
                    this.f11824p = true;
                    Throwable th2 = this.f11822n;
                    if (th2 != null) {
                        this.f11816e.onError(th2);
                    } else {
                        this.f11816e.mo9691a();
                    }
                    this.f11817i.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public void m13127h() {
            SimpleQueue<T> simpleQueue = this.f11820l;
            Observer2<? super T> observer2 = this.f11816e;
            int iAddAndGet = 1;
            while (!m13125f(this.f11823o, simpleQueue.isEmpty(), observer2)) {
                while (true) {
                    boolean z9 = this.f11823o;
                    try {
                        T tPoll = simpleQueue.poll();
                        boolean z10 = tPoll == null;
                        if (m13125f(z9, z10, observer2)) {
                            return;
                        }
                        if (z10) {
                            break;
                        } else {
                            observer2.mo9693c(tPoll);
                        }
                    } catch (Throwable th) {
                        C1895b.m10372b(th);
                        this.f11824p = true;
                        this.f11821m.dispose();
                        simpleQueue.clear();
                        observer2.onError(th);
                        this.f11817i.dispose();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public void m13128i() {
            if (getAndIncrement() == 0) {
                this.f11817i.mo9697b(this);
            }
        }

        @Override // p268a7.SimpleQueue
        public boolean isEmpty() {
            return this.f11820l.isEmpty();
        }

        @Override // p157P6.Observer2
        public void onError(Throwable th) {
            if (this.f11823o) {
                RxJavaPlugins.m15686k(th);
                return;
            }
            this.f11822n = th;
            this.f11823o = true;
            m13128i();
        }

        @Override // p268a7.SimpleQueue
        public T poll() {
            return this.f11820l.poll();
        }

        @Override // p268a7.QueueFuseable
        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f11826r = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11826r) {
                m13126g();
            } else {
                m13127h();
            }
        }
    }

    public ObservableObserveOn(ObservableSource<T> observableSource, Scheduler2 scheduler2, boolean z9, int i10) {
        super(observableSource);
        this.f11813i = scheduler2;
        this.f11814j = z9;
        this.f11815k = i10;
    }

    @Override // p157P6.Observable
    /* JADX INFO: renamed from: j */
    public void mo9690j(Observer2<? super T> observer2) {
        Scheduler2 scheduler2 = this.f11813i;
        if (scheduler2 instanceof TrampolineScheduler) {
            this.f11812e.mo9685d(observer2);
        } else {
            this.f11812e.mo9685d(new a(observer2, scheduler2.mo9287c(), this.f11814j, this.f11815k));
        }
    }
}
