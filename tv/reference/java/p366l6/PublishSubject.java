package p366l6;

import androidx.p516lifecycle.C2833e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p213X5.Observer2;
import p222Y5.Disposable;
import p326h6.ExceptionHelper;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: l6.a, reason: use source file name */
/* JADX INFO: compiled from: PublishSubject.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PublishSubject<T> extends Subject<T> {

    /* JADX INFO: renamed from: j */
    public static final a[] f17556j = new a[0];

    /* JADX INFO: renamed from: k */
    public static final a[] f17557k = new a[0];

    /* JADX INFO: renamed from: e */
    public final AtomicReference<a<T>[]> f17558e = new AtomicReference<>(f17557k);

    /* JADX INFO: renamed from: i */
    public Throwable f17559i;

    /* JADX INFO: renamed from: l6.a$a */
    /* JADX INFO: compiled from: PublishSubject.java */
    public static final class a<T> extends AtomicBoolean implements Disposable {

        /* JADX INFO: renamed from: e */
        public final Observer2<? super T> f17560e;

        /* JADX INFO: renamed from: i */
        public final PublishSubject<T> f17561i;

        public a(Observer2<? super T> observer2, PublishSubject<T> publishSubject) {
            this.f17560e = observer2;
            this.f17561i = publishSubject;
        }

        /* JADX INFO: renamed from: a */
        public boolean m20036a() {
            return get();
        }

        /* JADX INFO: renamed from: b */
        public void m20037b() {
            if (get()) {
                return;
            }
            this.f17560e.mo7680a();
        }

        /* JADX INFO: renamed from: c */
        public void m20038c(Throwable th) {
            if (get()) {
                RxJavaPlugins.m18857k(th);
            } else {
                this.f17560e.onError(th);
            }
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f17561i.m20035m(this);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m20039f(T t9) {
            if (get()) {
                return;
            }
            this.f17560e.mo7682c(t9);
        }
    }

    /* JADX INFO: renamed from: l */
    public static <T> PublishSubject<T> m20033l() {
        return new PublishSubject<>();
    }

    @Override // p213X5.Observer2
    /* JADX INFO: renamed from: a */
    public void mo7680a() {
        a<T>[] aVarArr = this.f17558e.get();
        a<T>[] aVarArr2 = f17556j;
        if (aVarArr == aVarArr2) {
            return;
        }
        for (a<T> aVar : this.f17558e.getAndSet(aVarArr2)) {
            aVar.m20037b();
        }
    }

    @Override // p213X5.Observer2
    /* JADX INFO: renamed from: b */
    public void mo7681b(Disposable disposable) {
        if (this.f17558e.get() == f17556j) {
            disposable.dispose();
        }
    }

    @Override // p213X5.Observer2
    /* JADX INFO: renamed from: c */
    public void mo7682c(T t9) {
        ExceptionHelper.m15366b(t9, "onNext called with a null value.");
        for (a<T> aVar : this.f17558e.get()) {
            aVar.m20039f(t9);
        }
    }

    @Override // p213X5.Observable
    /* JADX INFO: renamed from: j */
    public void mo7679j(Observer2<? super T> observer2) {
        a<T> aVar = new a<>(observer2, this);
        observer2.mo7681b(aVar);
        if (m20034k(aVar)) {
            if (aVar.m20036a()) {
                m20035m(aVar);
            }
        } else {
            Throwable th = this.f17559i;
            if (th != null) {
                observer2.onError(th);
            } else {
                observer2.mo7680a();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m20034k(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f17558e.get();
            if (aVarArr == f17556j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!C2833e.m9462a(this.f17558e, aVarArr, aVarArr2));
        return true;
    }

    /* JADX INFO: renamed from: m */
    public void m20035m(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f17558e.get();
            if (aVarArr == f17556j || aVarArr == f17557k) {
                return;
            }
            int length = aVarArr.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    i9 = -1;
                    break;
                } else if (aVarArr[i9] == aVar) {
                    break;
                } else {
                    i9++;
                }
            }
            if (i9 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = f17557k;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i9);
                System.arraycopy(aVarArr, i9 + 1, aVarArr3, i9, (length - i9) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!C2833e.m9462a(this.f17558e, aVarArr, aVarArr2));
    }

    @Override // p213X5.Observer2
    public void onError(Throwable th) {
        ExceptionHelper.m15366b(th, "onError called with a null Throwable.");
        a<T>[] aVarArr = this.f17558e.get();
        a<T>[] aVarArr2 = f17556j;
        if (aVarArr == aVarArr2) {
            RxJavaPlugins.m18857k(th);
            return;
        }
        this.f17559i = th;
        for (a<T> aVar : this.f17558e.getAndSet(aVarArr2)) {
            aVar.m20038c(th);
        }
    }
}
