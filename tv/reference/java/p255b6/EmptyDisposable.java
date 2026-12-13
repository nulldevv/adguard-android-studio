package p255b6;

import p213X5.CompletableObserver;
import p213X5.MaybeObserver;
import p213X5.Observer2;
import p213X5.SingleObserver;
import p336i6.QueueDisposable;

/* JADX INFO: renamed from: b6.b, reason: use source file name */
/* JADX INFO: compiled from: EmptyDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public enum EmptyDisposable implements QueueDisposable<Object> {
    INSTANCE,
    NEVER;

    public static void complete(Observer2<?> observer2) {
        observer2.mo7681b(INSTANCE);
        observer2.mo7680a();
    }

    public static void error(Throwable th, Observer2<?> observer2) {
        observer2.mo7681b(INSTANCE);
        observer2.onError(th);
    }

    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // p336i6.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // p336i6.SimpleQueue
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p336i6.SimpleQueue
    public Object poll() {
        return null;
    }

    @Override // p336i6.QueueFuseable
    public int requestFusion(int i9) {
        return i9 & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(MaybeObserver<?> maybeObserver) {
        maybeObserver.m7672b(INSTANCE);
        maybeObserver.m7671a();
    }

    public static void error(Throwable th, CompletableObserver completableObserver) {
        completableObserver.m7669b(INSTANCE);
        completableObserver.onError(th);
    }

    public static void complete(CompletableObserver completableObserver) {
        completableObserver.m7669b(INSTANCE);
        completableObserver.m7668a();
    }

    public static void error(Throwable th, SingleObserver<?> singleObserver) {
        singleObserver.m7687b(INSTANCE);
        singleObserver.onError(th);
    }

    public static void error(Throwable th, MaybeObserver<?> maybeObserver) {
        maybeObserver.m7672b(INSTANCE);
        maybeObserver.onError(th);
    }

    @Override // p336i6.SimpleQueue
    public void clear() {
    }

    @Override // p222Y5.Disposable
    public void dispose() {
    }
}
