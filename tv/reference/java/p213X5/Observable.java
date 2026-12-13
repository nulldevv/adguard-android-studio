package p213X5;

import java.util.Objects;
import p222Y5.Disposable;
import p231Z5.C1959b;
import p241a6.Action2;
import p241a6.Consumer2;
import p265c6.C3469a;
import p265c6.ObjectHelper;
import p286d6.LambdaObserver;
import p296e6.ObservableObserveOn;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: X5.d, reason: use source file name */
/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Observable<T> implements ObservableSource<T> {
    /* JADX INFO: renamed from: e */
    public static int m7673e() {
        return Flowable.m7670a();
    }

    @Override // p213X5.ObservableSource
    /* JADX INFO: renamed from: d */
    public final void mo7674d(Observer2<? super T> observer2) {
        Objects.requireNonNull(observer2, "observer is null");
        try {
            Observer2<? super T> observer2M18860n = RxJavaPlugins.m18860n(this, observer2);
            Objects.requireNonNull(observer2M18860n, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo7679j(observer2M18860n);
        } catch (NullPointerException e9) {
            throw e9;
        } catch (Throwable th) {
            C1959b.m8485b(th);
            RxJavaPlugins.m18857k(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: f */
    public final Observable<T> m7675f(Scheduler2 scheduler2) {
        return m7676g(scheduler2, false, m7673e());
    }

    /* JADX INFO: renamed from: g */
    public final Observable<T> m7676g(Scheduler2 scheduler2, boolean z9, int i9) {
        Objects.requireNonNull(scheduler2, "scheduler is null");
        ObjectHelper.m10291a(i9, "bufferSize");
        return RxJavaPlugins.m18856j(new ObservableObserveOn(this, scheduler2, z9, i9));
    }

    /* JADX INFO: renamed from: h */
    public final Disposable m7677h(Consumer2<? super T> consumer2, Consumer2<? super Throwable> consumer3) {
        return m7678i(consumer2, consumer3, C3469a.f8535c);
    }

    /* JADX INFO: renamed from: i */
    public final Disposable m7678i(Consumer2<? super T> consumer2, Consumer2<? super Throwable> consumer3, Action2 action2) {
        Objects.requireNonNull(consumer2, "onNext is null");
        Objects.requireNonNull(consumer3, "onError is null");
        Objects.requireNonNull(action2, "onComplete is null");
        LambdaObserver lambdaObserver = new LambdaObserver(consumer2, consumer3, action2, C3469a.m10287a());
        mo7674d(lambdaObserver);
        return lambdaObserver;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo7679j(Observer2<? super T> observer2);
}
