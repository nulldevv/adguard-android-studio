package p217V6;

import java.util.concurrent.atomic.AtomicReference;
import p157P6.Observer2;
import p167Q6.Disposable;
import p177R6.C1895b;
import p177R6.CompositeException;
import p187S6.Action2;
import p187S6.Consumer2;
import p197T6.DisposableHelper;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: V6.b, reason: use source file name */
/* JADX INFO: compiled from: LambdaObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LambdaObserver<T> extends AtomicReference<Disposable> implements Observer2<T>, Disposable {

    /* JADX INFO: renamed from: e */
    public final Consumer2<? super T> f11245e;

    /* JADX INFO: renamed from: i */
    public final Consumer2<? super Throwable> f11246i;

    /* JADX INFO: renamed from: j */
    public final Action2 f11247j;

    /* JADX INFO: renamed from: k */
    public final Consumer2<? super Disposable> f11248k;

    public LambdaObserver(Consumer2<? super T> consumer2, Consumer2<? super Throwable> consumer3, Action2 action2, Consumer2<? super Disposable> consumer4) {
        this.f11245e = consumer2;
        this.f11246i = consumer3;
        this.f11247j = action2;
        this.f11248k = consumer4;
    }

    @Override // p157P6.Observer2
    /* JADX INFO: renamed from: a */
    public void mo9691a() {
        if (m12704f()) {
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f11247j.run();
        } catch (Throwable th) {
            C1895b.m10372b(th);
            RxJavaPlugins.m15686k(th);
        }
    }

    @Override // p157P6.Observer2
    /* JADX INFO: renamed from: b */
    public void mo9692b(Disposable disposable) {
        if (DisposableHelper.setOnce(this, disposable)) {
            try {
                this.f11248k.accept(this);
            } catch (Throwable th) {
                C1895b.m10372b(th);
                disposable.dispose();
                onError(th);
            }
        }
    }

    @Override // p157P6.Observer2
    /* JADX INFO: renamed from: c */
    public void mo9693c(T t10) {
        if (m12704f()) {
            return;
        }
        try {
            this.f11245e.accept(t10);
        } catch (Throwable th) {
            C1895b.m10372b(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // p167Q6.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    /* JADX INFO: renamed from: f */
    public boolean m12704f() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // p157P6.Observer2
    public void onError(Throwable th) {
        if (m12704f()) {
            RxJavaPlugins.m15686k(th);
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f11246i.accept(th);
        } catch (Throwable th2) {
            C1895b.m10372b(th2);
            RxJavaPlugins.m15686k(new CompositeException(th, th2));
        }
    }
}
