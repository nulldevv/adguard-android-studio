package p286d6;

import java.util.concurrent.atomic.AtomicReference;
import p213X5.Observer2;
import p222Y5.Disposable;
import p231Z5.C1959b;
import p231Z5.CompositeException;
import p241a6.Action2;
import p241a6.Consumer2;
import p255b6.DisposableHelper;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: d6.b, reason: use source file name */
/* JADX INFO: compiled from: LambdaObserver.java */
/* JADX INFO: loaded from: classes2.dex */
public final class LambdaObserver<T> extends AtomicReference<Disposable> implements Observer2<T>, Disposable {

    /* JADX INFO: renamed from: e */
    public final Consumer2<? super T> f12135e;

    /* JADX INFO: renamed from: i */
    public final Consumer2<? super Throwable> f12136i;

    /* JADX INFO: renamed from: j */
    public final Action2 f12137j;

    /* JADX INFO: renamed from: k */
    public final Consumer2<? super Disposable> f12138k;

    public LambdaObserver(Consumer2<? super T> consumer2, Consumer2<? super Throwable> consumer3, Action2 action2, Consumer2<? super Disposable> consumer4) {
        this.f12135e = consumer2;
        this.f12136i = consumer3;
        this.f12137j = action2;
        this.f12138k = consumer4;
    }

    @Override // p213X5.Observer2
    /* JADX INFO: renamed from: a */
    public void mo7680a() {
        if (m14364f()) {
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f12137j.run();
        } catch (Throwable th) {
            C1959b.m8485b(th);
            RxJavaPlugins.m18857k(th);
        }
    }

    @Override // p213X5.Observer2
    /* JADX INFO: renamed from: b */
    public void mo7681b(Disposable disposable) {
        if (DisposableHelper.setOnce(this, disposable)) {
            try {
                this.f12138k.accept(this);
            } catch (Throwable th) {
                C1959b.m8485b(th);
                disposable.dispose();
                onError(th);
            }
        }
    }

    @Override // p213X5.Observer2
    /* JADX INFO: renamed from: c */
    public void mo7682c(T t9) {
        if (m14364f()) {
            return;
        }
        try {
            this.f12135e.accept(t9);
        } catch (Throwable th) {
            C1959b.m8485b(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // p222Y5.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    /* JADX INFO: renamed from: f */
    public boolean m14364f() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // p213X5.Observer2
    public void onError(Throwable th) {
        if (m14364f()) {
            RxJavaPlugins.m18857k(th);
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f12136i.accept(th);
        } catch (Throwable th2) {
            C1959b.m8485b(th2);
            RxJavaPlugins.m18857k(new CompositeException(th, th2));
        }
    }
}
