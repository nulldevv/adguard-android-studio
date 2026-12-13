package p215X7;

import p267c8.LimitedDispatcher2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.x0, reason: use source file name */
/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\u000b\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m19802d2 = {"LX7/x0;", "LX7/D;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "limitedParallelism", "(I)LX7/D;", "A0", "N", "()LX7/x0;", "immediate", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class MainCoroutineDispatcher extends CoroutineDispatcher {
    /* JADX INFO: renamed from: A0 */
    public final String m8092A0() {
        MainCoroutineDispatcher mainCoroutineDispatcherMo8093N;
        MainCoroutineDispatcher mainCoroutineDispatcherM7877c = Dispatchers.m7877c();
        if (this == mainCoroutineDispatcherM7877c) {
            return "Dispatchers.Main";
        }
        try {
            mainCoroutineDispatcherMo8093N = mainCoroutineDispatcherM7877c.mo8093N();
        } catch (UnsupportedOperationException unused) {
            mainCoroutineDispatcherMo8093N = null;
        }
        if (this == mainCoroutineDispatcherMo8093N) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public abstract MainCoroutineDispatcher mo8093N();

    @Override // p215X7.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        LimitedDispatcher2.m10396a(parallelism);
        return this;
    }

    @Override // p215X7.CoroutineDispatcher
    public String toString() {
        String strM8092A0 = m8092A0();
        if (strM8092A0 != null) {
            return strM8092A0;
        }
        return DebugStrings.m7841a(this) + '@' + DebugStrings.m7842b(this);
    }
}
