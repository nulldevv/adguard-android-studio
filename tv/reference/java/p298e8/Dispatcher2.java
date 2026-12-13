package p298e8;

import p215X7.CoroutineDispatcher;
import p267c8.LimitedDispatcher2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: e8.c, reason: use source file name */
/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Le8/c;", "Le8/f;", "<init>", "()V", "", "parallelism", "LX7/D;", "limitedParallelism", "(I)LX7/D;", "Lm6/E;", "close", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Dispatcher2 extends Dispatcher3 {

    /* JADX INFO: renamed from: n */
    public static final Dispatcher2 f13099n = new Dispatcher2();

    public Dispatcher2() {
        super(Tasks8.f13112c, Tasks8.f13113d, Tasks8.f13114e, Tasks8.f13110a);
    }

    @Override // p298e8.Dispatcher3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p215X7.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        LimitedDispatcher2.m10396a(parallelism);
        return parallelism >= Tasks8.f13112c ? this : super.limitedParallelism(parallelism);
    }

    @Override // p215X7.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.Default";
    }
}
