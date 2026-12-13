package p366l6;

import androidx.p516lifecycle.C2833e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p213X5.Observer2;
import p222Y5.Disposable;
import p265c6.ObjectHelper;
import p326h6.ExceptionHelper;
import p326h6.NotificationLite;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: l6.b, reason: use source file name */
/* JADX INFO: compiled from: ReplaySubject.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ReplaySubject<T> extends Subject<T> {

    /* JADX INFO: renamed from: k */
    public static final c[] f17562k = new c[0];

    /* JADX INFO: renamed from: l */
    public static final c[] f17563l = new c[0];

    /* JADX INFO: renamed from: m */
    public static final Object[] f17564m = new Object[0];

    /* JADX INFO: renamed from: e */
    public final b<T> f17565e;

    /* JADX INFO: renamed from: i */
    public final AtomicReference<c<T>[]> f17566i = new AtomicReference<>(f17562k);

    /* JADX INFO: renamed from: j */
    public boolean f17567j;

    /* JADX INFO: renamed from: l6.b$a */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public static final class a<T> extends AtomicReference<a<T>> {

        /* JADX INFO: renamed from: e */
        public final T f17568e;

        public a(T t9) {
            this.f17568e = t9;
        }
    }

    /* JADX INFO: renamed from: l6.b$b */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo20045a(Object obj);

        void add(T t9);

        /* JADX INFO: renamed from: b */
        void mo20046b(c<T> cVar);

        boolean compareAndSet(Object obj, Object obj2);
    }

    /* JADX INFO: renamed from: l6.b$c */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public static final class c<T> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: e */
        public final Observer2<? super T> f17569e;

        /* JADX INFO: renamed from: i */
        public final ReplaySubject<T> f17570i;

        /* JADX INFO: renamed from: j */
        public Object f17571j;

        /* JADX INFO: renamed from: k */
        public volatile boolean f17572k;

        public c(Observer2<? super T> observer2, ReplaySubject<T> replaySubject) {
            this.f17569e = observer2;
            this.f17570i = replaySubject;
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            if (this.f17572k) {
                return;
            }
            this.f17572k = true;
            this.f17570i.m20043n(this);
        }
    }

    /* JADX INFO: renamed from: l6.b$d */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public static final class d<T> extends AtomicReference<Object> implements b<T> {

        /* JADX INFO: renamed from: e */
        public final int f17573e;

        /* JADX INFO: renamed from: i */
        public int f17574i;

        /* JADX INFO: renamed from: j */
        public volatile a<Object> f17575j;

        /* JADX INFO: renamed from: k */
        public a<Object> f17576k;

        /* JADX INFO: renamed from: l */
        public volatile boolean f17577l;

        public d(int i9) {
            this.f17573e = i9;
            a<Object> aVar = new a<>(null);
            this.f17576k = aVar;
            this.f17575j = aVar;
        }

        @Override // p366l6.ReplaySubject.b
        /* JADX INFO: renamed from: a */
        public void mo20045a(Object obj) {
            a<Object> aVar = new a<>(obj);
            a<Object> aVar2 = this.f17576k;
            this.f17576k = aVar;
            this.f17574i++;
            aVar2.lazySet(aVar);
            m20048d();
            this.f17577l = true;
        }

        @Override // p366l6.ReplaySubject.b
        public void add(T t9) {
            a<Object> aVar = new a<>(t9);
            a<Object> aVar2 = this.f17576k;
            this.f17576k = aVar;
            this.f17574i++;
            aVar2.set(aVar);
            m20047c();
        }

        @Override // p366l6.ReplaySubject.b
        /* JADX INFO: renamed from: b */
        public void mo20046b(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            Observer2<? super T> observer2 = cVar.f17569e;
            a<Object> aVar = (a) cVar.f17571j;
            if (aVar == null) {
                aVar = this.f17575j;
            }
            int iAddAndGet = 1;
            while (!cVar.f17572k) {
                a<T> aVar2 = aVar.get();
                if (aVar2 != null) {
                    T t9 = aVar2.f17568e;
                    if (this.f17577l && aVar2.get() == null) {
                        if (NotificationLite.isComplete(t9)) {
                            observer2.mo7680a();
                        } else {
                            observer2.onError(NotificationLite.getError(t9));
                        }
                        cVar.f17571j = null;
                        cVar.f17572k = true;
                        return;
                    }
                    observer2.mo7682c(t9);
                    aVar = aVar2;
                } else if (aVar.get() != null) {
                    continue;
                } else {
                    cVar.f17571j = aVar;
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.f17571j = null;
        }

        /* JADX INFO: renamed from: c */
        public void m20047c() {
            int i9 = this.f17574i;
            if (i9 > this.f17573e) {
                this.f17574i = i9 - 1;
                this.f17575j = this.f17575j.get();
            }
        }

        /* JADX INFO: renamed from: d */
        public void m20048d() {
            a<Object> aVar = this.f17575j;
            if (aVar.f17568e != null) {
                a<Object> aVar2 = new a<>(null);
                aVar2.lazySet(aVar.get());
                this.f17575j = aVar2;
            }
        }
    }

    public ReplaySubject(b<T> bVar) {
        this.f17565e = bVar;
    }

    /* JADX INFO: renamed from: l */
    public static <T> ReplaySubject<T> m20040l() {
        return new ReplaySubject<>(new e(16));
    }

    /* JADX INFO: renamed from: m */
    public static <T> ReplaySubject<T> m20041m(int i9) {
        ObjectHelper.m10291a(i9, "maxSize");
        return new ReplaySubject<>(new d(i9));
    }

    @Override // p213X5.Observer2
    /* JADX INFO: renamed from: a */
    public void mo7680a() {
        if (this.f17567j) {
            return;
        }
        this.f17567j = true;
        Object objComplete = NotificationLite.complete();
        b<T> bVar = this.f17565e;
        bVar.mo20045a(objComplete);
        for (c<T> cVar : m20044o(objComplete)) {
            bVar.mo20046b(cVar);
        }
    }

    @Override // p213X5.Observer2
    /* JADX INFO: renamed from: b */
    public void mo7681b(Disposable disposable) {
        if (this.f17567j) {
            disposable.dispose();
        }
    }

    @Override // p213X5.Observer2
    /* JADX INFO: renamed from: c */
    public void mo7682c(T t9) {
        ExceptionHelper.m15366b(t9, "onNext called with a null value.");
        if (this.f17567j) {
            return;
        }
        b<T> bVar = this.f17565e;
        bVar.add(t9);
        for (c<T> cVar : this.f17566i.get()) {
            bVar.mo20046b(cVar);
        }
    }

    @Override // p213X5.Observable
    /* JADX INFO: renamed from: j */
    public void mo7679j(Observer2<? super T> observer2) {
        c<T> cVar = new c<>(observer2, this);
        observer2.mo7681b(cVar);
        if (m20042k(cVar) && cVar.f17572k) {
            m20043n(cVar);
        } else {
            this.f17565e.mo20046b(cVar);
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m20042k(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.f17566i.get();
            if (cVarArr == f17563l) {
                return false;
            }
            int length = cVarArr.length;
            cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
        } while (!C2833e.m9462a(this.f17566i, cVarArr, cVarArr2));
        return true;
    }

    /* JADX INFO: renamed from: n */
    public void m20043n(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.f17566i.get();
            if (cVarArr == f17563l || cVarArr == f17562k) {
                return;
            }
            int length = cVarArr.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    i9 = -1;
                    break;
                } else if (cVarArr[i9] == cVar) {
                    break;
                } else {
                    i9++;
                }
            }
            if (i9 < 0) {
                return;
            }
            if (length == 1) {
                cVarArr2 = f17562k;
            } else {
                c[] cVarArr3 = new c[length - 1];
                System.arraycopy(cVarArr, 0, cVarArr3, 0, i9);
                System.arraycopy(cVarArr, i9 + 1, cVarArr3, i9, (length - i9) - 1);
                cVarArr2 = cVarArr3;
            }
        } while (!C2833e.m9462a(this.f17566i, cVarArr, cVarArr2));
    }

    /* JADX INFO: renamed from: o */
    public c<T>[] m20044o(Object obj) {
        this.f17565e.compareAndSet(null, obj);
        return this.f17566i.getAndSet(f17563l);
    }

    @Override // p213X5.Observer2
    public void onError(Throwable th) {
        ExceptionHelper.m15366b(th, "onError called with a null Throwable.");
        if (this.f17567j) {
            RxJavaPlugins.m18857k(th);
            return;
        }
        this.f17567j = true;
        Object objError = NotificationLite.error(th);
        b<T> bVar = this.f17565e;
        bVar.mo20045a(objError);
        for (c<T> cVar : m20044o(objError)) {
            bVar.mo20046b(cVar);
        }
    }

    /* JADX INFO: renamed from: l6.b$e */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public static final class e<T> extends AtomicReference<Object> implements b<T> {

        /* JADX INFO: renamed from: e */
        public final List<Object> f17578e;

        /* JADX INFO: renamed from: i */
        public volatile boolean f17579i;

        /* JADX INFO: renamed from: j */
        public volatile int f17580j;

        public e(int i9) {
            this.f17578e = new ArrayList(i9);
        }

        @Override // p366l6.ReplaySubject.b
        /* JADX INFO: renamed from: a */
        public void mo20045a(Object obj) {
            this.f17578e.add(obj);
            m20049c();
            this.f17580j++;
            this.f17579i = true;
        }

        @Override // p366l6.ReplaySubject.b
        public void add(T t9) {
            this.f17578e.add(t9);
            this.f17580j++;
        }

        @Override // p366l6.ReplaySubject.b
        /* JADX INFO: renamed from: b */
        public void mo20046b(c<T> cVar) {
            int iIntValue;
            int i9;
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.f17578e;
            Observer2<? super T> observer2 = cVar.f17569e;
            Integer num = (Integer) cVar.f17571j;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                cVar.f17571j = 0;
            }
            int iAddAndGet = 1;
            while (!cVar.f17572k) {
                int i10 = this.f17580j;
                while (i10 != iIntValue) {
                    if (cVar.f17572k) {
                        cVar.f17571j = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.f17579i && (i9 = iIntValue + 1) == i10 && i9 == (i10 = this.f17580j)) {
                        if (NotificationLite.isComplete(obj)) {
                            observer2.mo7680a();
                        } else {
                            observer2.onError(NotificationLite.getError(obj));
                        }
                        cVar.f17571j = null;
                        cVar.f17572k = true;
                        return;
                    }
                    observer2.mo7682c(obj);
                    iIntValue++;
                }
                if (iIntValue == this.f17580j) {
                    cVar.f17571j = Integer.valueOf(iIntValue);
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.f17571j = null;
        }

        /* JADX INFO: renamed from: c */
        public void m20049c() {
        }
    }
}
