package p296e6;

import p213X5.ObservableSource;
import p213X5.Observer2;
import p213X5.Scheduler2;
import p222Y5.Disposable;
import p231Z5.C1959b;
import p255b6.DisposableHelper;
import p286d6.BasicIntQueueDisposable;
import p316g6.TrampolineScheduler;
import p336i6.QueueDisposable;
import p336i6.SimpleQueue;
import p336i6.SpscLinkedArrayQueue;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: e6.b, reason: use source file name */
/* JADX INFO: compiled from: ObservableObserveOn.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: i */
    public final Scheduler2 f12915i;

    /* JADX INFO: renamed from: j */
    public final boolean f12916j;

    /* JADX INFO: renamed from: k */
    public final int f12917k;

    /* JADX INFO: renamed from: e6.b$a */
    /* JADX INFO: compiled from: ObservableObserveOn.java */
    public static final class a<T> extends BasicIntQueueDisposable<T> implements Observer2<T>, Runnable {

        /* JADX INFO: renamed from: e */
        public final Observer2<? super T> f12918e;

        /* JADX INFO: renamed from: i */
        public final Scheduler2.b f12919i;

        /* JADX INFO: renamed from: j */
        public final boolean f12920j;

        /* JADX INFO: renamed from: k */
        public final int f12921k;

        /* JADX INFO: renamed from: l */
        public SimpleQueue<T> f12922l;

        /* JADX INFO: renamed from: m */
        public Disposable f12923m;

        /* JADX INFO: renamed from: n */
        public Throwable f12924n;

        /* JADX INFO: renamed from: o */
        public volatile boolean f12925o;

        /* JADX INFO: renamed from: p */
        public volatile boolean f12926p;

        /* JADX INFO: renamed from: q */
        public int f12927q;

        /* JADX INFO: renamed from: r */
        public boolean f12928r;

        public a(Observer2<? super T> observer2, Scheduler2.b bVar, boolean z9, int i9) {
            this.f12918e = observer2;
            this.f12919i = bVar;
            this.f12920j = z9;
            this.f12921k = i9;
        }

        @Override // p213X5.Observer2
        /* JADX INFO: renamed from: a */
        public void mo7680a() {
            if (this.f12925o) {
                return;
            }
            this.f12925o = true;
            m14536i();
        }

        @Override // p213X5.Observer2
        /* JADX INFO: renamed from: b */
        public void mo7681b(Disposable disposable) {
            if (DisposableHelper.validate(this.f12923m, disposable)) {
                this.f12923m = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iRequestFusion = queueDisposable.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.f12927q = iRequestFusion;
                        this.f12922l = queueDisposable;
                        this.f12925o = true;
                        this.f12918e.mo7681b(this);
                        m14536i();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f12927q = iRequestFusion;
                        this.f12922l = queueDisposable;
                        this.f12918e.mo7681b(this);
                        return;
                    }
                }
                this.f12922l = new SpscLinkedArrayQueue(this.f12921k);
                this.f12918e.mo7681b(this);
            }
        }

        @Override // p213X5.Observer2
        /* JADX INFO: renamed from: c */
        public void mo7682c(T t9) {
            if (this.f12925o) {
                return;
            }
            if (this.f12927q != 2) {
                this.f12922l.offer(t9);
            }
            m14536i();
        }

        @Override // p336i6.SimpleQueue
        public void clear() {
            this.f12922l.clear();
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            if (this.f12926p) {
                return;
            }
            this.f12926p = true;
            this.f12923m.dispose();
            this.f12919i.dispose();
            if (this.f12928r || getAndIncrement() != 0) {
                return;
            }
            this.f12922l.clear();
        }

        /* JADX INFO: renamed from: f */
        public boolean m14533f(boolean z9, boolean z10, Observer2<? super T> observer2) {
            if (this.f12926p) {
                this.f12922l.clear();
                return true;
            }
            if (!z9) {
                return false;
            }
            Throwable th = this.f12924n;
            if (this.f12920j) {
                if (!z10) {
                    return false;
                }
                this.f12926p = true;
                if (th != null) {
                    observer2.onError(th);
                } else {
                    observer2.mo7680a();
                }
                this.f12919i.dispose();
                return true;
            }
            if (th != null) {
                this.f12926p = true;
                this.f12922l.clear();
                observer2.onError(th);
                this.f12919i.dispose();
                return true;
            }
            if (!z10) {
                return false;
            }
            this.f12926p = true;
            observer2.mo7680a();
            this.f12919i.dispose();
            return true;
        }

        /* JADX INFO: renamed from: g */
        public void m14534g() {
            int iAddAndGet = 1;
            while (!this.f12926p) {
                boolean z9 = this.f12925o;
                Throwable th = this.f12924n;
                if (!this.f12920j && z9 && th != null) {
                    this.f12926p = true;
                    this.f12918e.onError(this.f12924n);
                    this.f12919i.dispose();
                    return;
                }
                this.f12918e.mo7682c(null);
                if (z9) {
                    this.f12926p = true;
                    Throwable th2 = this.f12924n;
                    if (th2 != null) {
                        this.f12918e.onError(th2);
                    } else {
                        this.f12918e.mo7680a();
                    }
                    this.f12919i.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public void m14535h() {
            SimpleQueue<T> simpleQueue = this.f12922l;
            Observer2<? super T> observer2 = this.f12918e;
            int iAddAndGet = 1;
            while (!m14533f(this.f12925o, simpleQueue.isEmpty(), observer2)) {
                while (true) {
                    boolean z9 = this.f12925o;
                    try {
                        T tPoll = simpleQueue.poll();
                        boolean z10 = tPoll == null;
                        if (m14533f(z9, z10, observer2)) {
                            return;
                        }
                        if (z10) {
                            break;
                        } else {
                            observer2.mo7682c(tPoll);
                        }
                    } catch (Throwable th) {
                        C1959b.m8485b(th);
                        this.f12926p = true;
                        this.f12923m.dispose();
                        simpleQueue.clear();
                        observer2.onError(th);
                        this.f12919i.dispose();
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
        public void m14536i() {
            if (getAndIncrement() == 0) {
                this.f12919i.mo7686b(this);
            }
        }

        @Override // p336i6.SimpleQueue
        public boolean isEmpty() {
            return this.f12922l.isEmpty();
        }

        @Override // p213X5.Observer2
        public void onError(Throwable th) {
            if (this.f12925o) {
                RxJavaPlugins.m18857k(th);
                return;
            }
            this.f12924n = th;
            this.f12925o = true;
            m14536i();
        }

        @Override // p336i6.SimpleQueue
        public T poll() {
            return this.f12922l.poll();
        }

        @Override // p336i6.QueueFuseable
        public int requestFusion(int i9) {
            if ((i9 & 2) == 0) {
                return 0;
            }
            this.f12928r = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12928r) {
                m14534g();
            } else {
                m14535h();
            }
        }
    }

    public ObservableObserveOn(ObservableSource<T> observableSource, Scheduler2 scheduler2, boolean z9, int i9) {
        super(observableSource);
        this.f12915i = scheduler2;
        this.f12916j = z9;
        this.f12917k = i9;
    }

    @Override // p213X5.Observable
    /* JADX INFO: renamed from: j */
    public void mo7679j(Observer2<? super T> observer2) {
        Scheduler2 scheduler2 = this.f12915i;
        if (scheduler2 instanceof TrampolineScheduler) {
            this.f12914e.mo7674d(observer2);
        } else {
            this.f12914e.mo7674d(new a(observer2, scheduler2.mo7356c(), this.f12916j, this.f12917k));
        }
    }
}
