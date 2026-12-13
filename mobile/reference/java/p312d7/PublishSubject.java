package p312d7;

import androidx.p562lifecycle.C3554e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p157P6.Observer2;
import p167Q6.Disposable;
import p257Z6.ExceptionHelper;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: d7.a, reason: use source file name */
/* JADX INFO: compiled from: PublishSubject.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PublishSubject<T> extends Subject<T> {

    /* JADX INFO: renamed from: j */
    public static final a[] f26767j = new a[0];

    /* JADX INFO: renamed from: k */
    public static final a[] f26768k = new a[0];

    /* JADX INFO: renamed from: e */
    public final AtomicReference<a<T>[]> f26769e = new AtomicReference<>(f26768k);

    /* JADX INFO: renamed from: i */
    public Throwable f26770i;

    /* JADX INFO: renamed from: d7.a$a */
    /* JADX INFO: compiled from: PublishSubject.java */
    public static final class a<T> extends AtomicBoolean implements Disposable {

        /* JADX INFO: renamed from: e */
        public final Observer2<? super T> f26771e;

        /* JADX INFO: renamed from: i */
        public final PublishSubject<T> f26772i;

        public a(Observer2<? super T> observer2, PublishSubject<T> publishSubject) {
            this.f26771e = observer2;
            this.f26772i = publishSubject;
        }

        /* JADX INFO: renamed from: a */
        public boolean m26423a() {
            return get();
        }

        /* JADX INFO: renamed from: b */
        public void m26424b() {
            if (get()) {
                return;
            }
            this.f26771e.mo9691a();
        }

        /* JADX INFO: renamed from: c */
        public void m26425c(Throwable th) {
            if (get()) {
                RxJavaPlugins.m15686k(th);
            } else {
                this.f26771e.onError(th);
            }
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f26772i.m26422m(this);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m26426f(T t10) {
            if (get()) {
                return;
            }
            this.f26771e.mo9693c(t10);
        }
    }

    /* JADX INFO: renamed from: l */
    public static <T> PublishSubject<T> m26420l() {
        return new PublishSubject<>();
    }

    @Override // p157P6.Observer2
    /* JADX INFO: renamed from: a */
    public void mo9691a() {
        a<T>[] aVarArr = this.f26769e.get();
        a<T>[] aVarArr2 = f26767j;
        if (aVarArr == aVarArr2) {
            return;
        }
        for (a<T> aVar : this.f26769e.getAndSet(aVarArr2)) {
            aVar.m26424b();
        }
    }

    @Override // p157P6.Observer2
    /* JADX INFO: renamed from: b */
    public void mo9692b(Disposable disposable) {
        if (this.f26769e.get() == f26767j) {
            disposable.dispose();
        }
    }

    @Override // p157P6.Observer2
    /* JADX INFO: renamed from: c */
    public void mo9693c(T t10) {
        ExceptionHelper.m14086b(t10, "onNext called with a null value.");
        for (a<T> aVar : this.f26769e.get()) {
            aVar.m26426f(t10);
        }
    }

    @Override // p157P6.Observable
    /* JADX INFO: renamed from: j */
    public void mo9690j(Observer2<? super T> observer2) {
        a<T> aVar = new a<>(observer2, this);
        observer2.mo9692b(aVar);
        if (m26421k(aVar)) {
            if (aVar.m26423a()) {
                m26422m(aVar);
            }
        } else {
            Throwable th = this.f26770i;
            if (th != null) {
                observer2.onError(th);
            } else {
                observer2.mo9691a();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m26421k(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f26769e.get();
            if (aVarArr == f26767j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!C3554e.m15112a(this.f26769e, aVarArr, aVarArr2));
        return true;
    }

    /* JADX INFO: renamed from: m */
    public void m26422m(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f26769e.get();
            if (aVarArr == f26767j || aVarArr == f26768k) {
                return;
            }
            int length = aVarArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (aVarArr[i10] == aVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = f26768k;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!C3554e.m15112a(this.f26769e, aVarArr, aVarArr2));
    }

    @Override // p157P6.Observer2
    public void onError(Throwable th) {
        ExceptionHelper.m14086b(th, "onError called with a null Throwable.");
        a<T>[] aVarArr = this.f26769e.get();
        a<T>[] aVarArr2 = f26767j;
        if (aVarArr == aVarArr2) {
            RxJavaPlugins.m15686k(th);
            return;
        }
        this.f26770i = th;
        for (a<T> aVar : this.f26769e.getAndSet(aVarArr2)) {
            aVar.m26425c(th);
        }
    }
}
