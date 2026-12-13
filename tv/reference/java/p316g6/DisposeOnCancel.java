package p316g6;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p222Y5.Disposable;

/* JADX INFO: renamed from: g6.c, reason: use source file name */
/* JADX INFO: compiled from: DisposeOnCancel.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DisposeOnCancel implements Future<Object> {

    /* JADX INFO: renamed from: e */
    public final Disposable f13517e;

    public DisposeOnCancel(Disposable disposable) {
        this.f13517e = disposable;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        this.f13517e.dispose();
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
    public Object get(long j9, TimeUnit timeUnit) {
        return null;
    }
}
