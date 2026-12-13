package p247Y6;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p167Q6.Disposable;

/* JADX INFO: renamed from: Y6.c, reason: use source file name */
/* JADX INFO: compiled from: DisposeOnCancel.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DisposeOnCancel implements Future<Object> {

    /* JADX INFO: renamed from: e */
    public final Disposable f12427e;

    public DisposeOnCancel(Disposable disposable) {
        this.f12427e = disposable;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        this.f12427e.dispose();
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return null;
    }
}
