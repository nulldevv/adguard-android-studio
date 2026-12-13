package p197T6;

import p157P6.CompletableObserver;
import p157P6.MaybeObserver;
import p157P6.Observer2;
import p157P6.SingleObserver;
import p268a7.QueueDisposable;

/* JADX INFO: renamed from: T6.b, reason: use source file name */
/* JADX INFO: compiled from: EmptyDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public enum EmptyDisposable implements QueueDisposable<Object> {
    INSTANCE,
    NEVER;

    public static void complete(Observer2<?> observer2) {
        observer2.mo9692b(INSTANCE);
        observer2.mo9691a();
    }

    public static void error(Throwable th, Observer2<?> observer2) {
        observer2.mo9692b(INSTANCE);
        observer2.onError(th);
    }

    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // p268a7.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // p268a7.SimpleQueue
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p268a7.SimpleQueue
    public Object poll() {
        return null;
    }

    @Override // p268a7.QueueFuseable
    public int requestFusion(int i10) {
        return i10 & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(MaybeObserver<?> maybeObserver) {
        maybeObserver.m9683b(INSTANCE);
        maybeObserver.m9682a();
    }

    public static void error(Throwable th, CompletableObserver completableObserver) {
        completableObserver.m9680b(INSTANCE);
        completableObserver.onError(th);
    }

    public static void complete(CompletableObserver completableObserver) {
        completableObserver.m9680b(INSTANCE);
        completableObserver.m9679a();
    }

    public static void error(Throwable th, SingleObserver<?> singleObserver) {
        singleObserver.m9698b(INSTANCE);
        singleObserver.onError(th);
    }

    public static void error(Throwable th, MaybeObserver<?> maybeObserver) {
        maybeObserver.m9683b(INSTANCE);
        maybeObserver.onError(th);
    }

    @Override // p268a7.SimpleQueue
    public void clear() {
    }

    @Override // p167Q6.Disposable
    public void dispose() {
    }
}
