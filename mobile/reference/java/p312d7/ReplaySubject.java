package p312d7;

import androidx.p562lifecycle.C3554e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p157P6.Observer2;
import p167Q6.Disposable;
import p207U6.ObjectHelper;
import p257Z6.ExceptionHelper;
import p257Z6.NotificationLite;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: d7.b, reason: use source file name */
/* JADX INFO: compiled from: ReplaySubject.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ReplaySubject<T> extends Subject<T> {

    /* JADX INFO: renamed from: k */
    public static final c[] f26773k = new c[0];

    /* JADX INFO: renamed from: l */
    public static final c[] f26774l = new c[0];

    /* JADX INFO: renamed from: m */
    public static final Object[] f26775m = new Object[0];

    /* JADX INFO: renamed from: e */
    public final b<T> f26776e;

    /* JADX INFO: renamed from: i */
    public final AtomicReference<c<T>[]> f26777i = new AtomicReference<>(f26773k);

    /* JADX INFO: renamed from: j */
    public boolean f26778j;

    /* JADX INFO: renamed from: d7.b$a */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public static final class a<T> extends AtomicReference<a<T>> {

        /* JADX INFO: renamed from: e */
        public final T f26779e;

        public a(T t10) {
            this.f26779e = t10;
        }
    }

    /* JADX INFO: renamed from: d7.b$b */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo26432a(Object obj);

        void add(T t10);

        /* JADX INFO: renamed from: b */
        void mo26433b(c<T> cVar);

        boolean compareAndSet(Object obj, Object obj2);
    }

    /* JADX INFO: renamed from: d7.b$c */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public static final class c<T> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: e */
        public final Observer2<? super T> f26780e;

        /* JADX INFO: renamed from: i */
        public final ReplaySubject<T> f26781i;

        /* JADX INFO: renamed from: j */
        public Object f26782j;

        /* JADX INFO: renamed from: k */
        public volatile boolean f26783k;

        public c(Observer2<? super T> observer2, ReplaySubject<T> replaySubject) {
            this.f26780e = observer2;
            this.f26781i = replaySubject;
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            if (this.f26783k) {
                return;
            }
            this.f26783k = true;
            this.f26781i.m26430n(this);
        }
    }

    /* JADX INFO: renamed from: d7.b$d */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public static final class d<T> extends AtomicReference<Object> implements b<T> {

        /* JADX INFO: renamed from: e */
        public final int f26784e;

        /* JADX INFO: renamed from: i */
        public int f26785i;

        /* JADX INFO: renamed from: j */
        public volatile a<Object> f26786j;

        /* JADX INFO: renamed from: k */
        public a<Object> f26787k;

        /* JADX INFO: renamed from: l */
        public volatile boolean f26788l;

        public d(int i10) {
            this.f26784e = i10;
            a<Object> aVar = new a<>(null);
            this.f26787k = aVar;
            this.f26786j = aVar;
        }

        @Override // p312d7.ReplaySubject.b
        /* JADX INFO: renamed from: a */
        public void mo26432a(Object obj) {
            a<Object> aVar = new a<>(obj);
            a<Object> aVar2 = this.f26787k;
            this.f26787k = aVar;
            this.f26785i++;
            aVar2.lazySet(aVar);
            m26435d();
            this.f26788l = true;
        }

        @Override // p312d7.ReplaySubject.b
        public void add(T t10) {
            a<Object> aVar = new a<>(t10);
            a<Object> aVar2 = this.f26787k;
            this.f26787k = aVar;
            this.f26785i++;
            aVar2.set(aVar);
            m26434c();
        }

        @Override // p312d7.ReplaySubject.b
        /* JADX INFO: renamed from: b */
        public void mo26433b(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            Observer2<? super T> observer2 = cVar.f26780e;
            a<Object> aVar = (a) cVar.f26782j;
            if (aVar == null) {
                aVar = this.f26786j;
            }
            int iAddAndGet = 1;
            while (!cVar.f26783k) {
                a<T> aVar2 = aVar.get();
                if (aVar2 != null) {
                    T t10 = aVar2.f26779e;
                    if (this.f26788l && aVar2.get() == null) {
                        if (NotificationLite.isComplete(t10)) {
                            observer2.mo9691a();
                        } else {
                            observer2.onError(NotificationLite.getError(t10));
                        }
                        cVar.f26782j = null;
                        cVar.f26783k = true;
                        return;
                    }
                    observer2.mo9693c(t10);
                    aVar = aVar2;
                } else if (aVar.get() != null) {
                    continue;
                } else {
                    cVar.f26782j = aVar;
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.f26782j = null;
        }

        /* JADX INFO: renamed from: c */
        public void m26434c() {
            int i10 = this.f26785i;
            if (i10 > this.f26784e) {
                this.f26785i = i10 - 1;
                this.f26786j = this.f26786j.get();
            }
        }

        /* JADX INFO: renamed from: d */
        public void m26435d() {
            a<Object> aVar = this.f26786j;
            if (aVar.f26779e != null) {
                a<Object> aVar2 = new a<>(null);
                aVar2.lazySet(aVar.get());
                this.f26786j = aVar2;
            }
        }
    }

    public ReplaySubject(b<T> bVar) {
        this.f26776e = bVar;
    }

    /* JADX INFO: renamed from: l */
    public static <T> ReplaySubject<T> m26427l() {
        return new ReplaySubject<>(new e(16));
    }

    /* JADX INFO: renamed from: m */
    public static <T> ReplaySubject<T> m26428m(int i10) {
        ObjectHelper.m11869a(i10, "maxSize");
        return new ReplaySubject<>(new d(i10));
    }

    @Override // p157P6.Observer2
    /* JADX INFO: renamed from: a */
    public void mo9691a() {
        if (this.f26778j) {
            return;
        }
        this.f26778j = true;
        Object objComplete = NotificationLite.complete();
        b<T> bVar = this.f26776e;
        bVar.mo26432a(objComplete);
        for (c<T> cVar : m26431o(objComplete)) {
            bVar.mo26433b(cVar);
        }
    }

    @Override // p157P6.Observer2
    /* JADX INFO: renamed from: b */
    public void mo9692b(Disposable disposable) {
        if (this.f26778j) {
            disposable.dispose();
        }
    }

    @Override // p157P6.Observer2
    /* JADX INFO: renamed from: c */
    public void mo9693c(T t10) {
        ExceptionHelper.m14086b(t10, "onNext called with a null value.");
        if (this.f26778j) {
            return;
        }
        b<T> bVar = this.f26776e;
        bVar.add(t10);
        for (c<T> cVar : this.f26777i.get()) {
            bVar.mo26433b(cVar);
        }
    }

    @Override // p157P6.Observable
    /* JADX INFO: renamed from: j */
    public void mo9690j(Observer2<? super T> observer2) {
        c<T> cVar = new c<>(observer2, this);
        observer2.mo9692b(cVar);
        if (m26429k(cVar) && cVar.f26783k) {
            m26430n(cVar);
        } else {
            this.f26776e.mo26433b(cVar);
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m26429k(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.f26777i.get();
            if (cVarArr == f26774l) {
                return false;
            }
            int length = cVarArr.length;
            cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
        } while (!C3554e.m15112a(this.f26777i, cVarArr, cVarArr2));
        return true;
    }

    /* JADX INFO: renamed from: n */
    public void m26430n(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.f26777i.get();
            if (cVarArr == f26774l || cVarArr == f26773k) {
                return;
            }
            int length = cVarArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (cVarArr[i10] == cVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                cVarArr2 = f26773k;
            } else {
                c[] cVarArr3 = new c[length - 1];
                System.arraycopy(cVarArr, 0, cVarArr3, 0, i10);
                System.arraycopy(cVarArr, i10 + 1, cVarArr3, i10, (length - i10) - 1);
                cVarArr2 = cVarArr3;
            }
        } while (!C3554e.m15112a(this.f26777i, cVarArr, cVarArr2));
    }

    /* JADX INFO: renamed from: o */
    public c<T>[] m26431o(Object obj) {
        this.f26776e.compareAndSet(null, obj);
        return this.f26777i.getAndSet(f26774l);
    }

    @Override // p157P6.Observer2
    public void onError(Throwable th) {
        ExceptionHelper.m14086b(th, "onError called with a null Throwable.");
        if (this.f26778j) {
            RxJavaPlugins.m15686k(th);
            return;
        }
        this.f26778j = true;
        Object objError = NotificationLite.error(th);
        b<T> bVar = this.f26776e;
        bVar.mo26432a(objError);
        for (c<T> cVar : m26431o(objError)) {
            bVar.mo26433b(cVar);
        }
    }

    /* JADX INFO: renamed from: d7.b$e */
    /* JADX INFO: compiled from: ReplaySubject.java */
    public static final class e<T> extends AtomicReference<Object> implements b<T> {

        /* JADX INFO: renamed from: e */
        public final List<Object> f26789e;

        /* JADX INFO: renamed from: i */
        public volatile boolean f26790i;

        /* JADX INFO: renamed from: j */
        public volatile int f26791j;

        public e(int i10) {
            this.f26789e = new ArrayList(i10);
        }

        @Override // p312d7.ReplaySubject.b
        /* JADX INFO: renamed from: a */
        public void mo26432a(Object obj) {
            this.f26789e.add(obj);
            m26436c();
            this.f26791j++;
            this.f26790i = true;
        }

        @Override // p312d7.ReplaySubject.b
        public void add(T t10) {
            this.f26789e.add(t10);
            this.f26791j++;
        }

        @Override // p312d7.ReplaySubject.b
        /* JADX INFO: renamed from: b */
        public void mo26433b(c<T> cVar) {
            int iIntValue;
            int i10;
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.f26789e;
            Observer2<? super T> observer2 = cVar.f26780e;
            Integer num = (Integer) cVar.f26782j;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                cVar.f26782j = 0;
            }
            int iAddAndGet = 1;
            while (!cVar.f26783k) {
                int i11 = this.f26791j;
                while (i11 != iIntValue) {
                    if (cVar.f26783k) {
                        cVar.f26782j = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.f26790i && (i10 = iIntValue + 1) == i11 && i10 == (i11 = this.f26791j)) {
                        if (NotificationLite.isComplete(obj)) {
                            observer2.mo9691a();
                        } else {
                            observer2.onError(NotificationLite.getError(obj));
                        }
                        cVar.f26782j = null;
                        cVar.f26783k = true;
                        return;
                    }
                    observer2.mo9693c(obj);
                    iIntValue++;
                }
                if (iIntValue == this.f26791j) {
                    cVar.f26782j = Integer.valueOf(iIntValue);
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.f26782j = null;
        }

        /* JADX INFO: renamed from: c */
        public void m26436c() {
        }
    }
}
