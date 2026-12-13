package p157P6;

import java.util.Objects;
import p167Q6.Disposable;
import p177R6.C1895b;
import p187S6.Action2;
import p187S6.Consumer2;
import p207U6.C2183a;
import p207U6.ObjectHelper;
import p217V6.LambdaObserver;
import p227W6.ObservableObserveOn;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: P6.d, reason: use source file name */
/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Observable<T> implements ObservableSource<T> {
    /* JADX INFO: renamed from: e */
    public static int m9684e() {
        return Flowable.m9681a();
    }

    @Override // p157P6.ObservableSource
    /* JADX INFO: renamed from: d */
    public final void mo9685d(Observer2<? super T> observer2) {
        Objects.requireNonNull(observer2, "observer is null");
        try {
            Observer2<? super T> observer2M15689n = RxJavaPlugins.m15689n(this, observer2);
            Objects.requireNonNull(observer2M15689n, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo9690j(observer2M15689n);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            C1895b.m10372b(th);
            RxJavaPlugins.m15686k(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: f */
    public final Observable<T> m9686f(Scheduler2 scheduler2) {
        return m9687g(scheduler2, false, m9684e());
    }

    /* JADX INFO: renamed from: g */
    public final Observable<T> m9687g(Scheduler2 scheduler2, boolean z9, int i10) {
        Objects.requireNonNull(scheduler2, "scheduler is null");
        ObjectHelper.m11869a(i10, "bufferSize");
        return RxJavaPlugins.m15685j(new ObservableObserveOn(this, scheduler2, z9, i10));
    }

    /* JADX INFO: renamed from: h */
    public final Disposable m9688h(Consumer2<? super T> consumer2, Consumer2<? super Throwable> consumer3) {
        return m9689i(consumer2, consumer3, C2183a.f10458c);
    }

    /* JADX INFO: renamed from: i */
    public final Disposable m9689i(Consumer2<? super T> consumer2, Consumer2<? super Throwable> consumer3, Action2 action2) {
        Objects.requireNonNull(consumer2, "onNext is null");
        Objects.requireNonNull(consumer3, "onError is null");
        Objects.requireNonNull(action2, "onComplete is null");
        LambdaObserver lambdaObserver = new LambdaObserver(consumer2, consumer3, action2, C2183a.m11865a());
        mo9685d(lambdaObserver);
        return lambdaObserver;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo9690j(Observer2<? super T> observer2);
}
