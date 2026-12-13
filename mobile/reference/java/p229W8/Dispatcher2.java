package p229W8;

import p159P8.CoroutineDispatcher;
import p209U8.LimitedDispatcher2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: W8.c, reason: use source file name */
/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LW8/c;", "LW8/f;", "<init>", "()V", "", "parallelism", "LP8/D;", "limitedParallelism", "(I)LP8/D;", "Le7/E;", "close", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Dispatcher2 extends Dispatcher3 {

    /* JADX INFO: renamed from: n */
    public static final Dispatcher2 f11997n = new Dispatcher2();

    public Dispatcher2() {
        super(Tasks8.f12010c, Tasks8.f12011d, Tasks8.f12012e, Tasks8.f12008a);
    }

    @Override // p229W8.Dispatcher3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p159P8.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        LimitedDispatcher2.m11974a(parallelism);
        return parallelism >= Tasks8.f12010c ? this : super.limitedParallelism(parallelism);
    }

    @Override // p159P8.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.Default";
    }
}
