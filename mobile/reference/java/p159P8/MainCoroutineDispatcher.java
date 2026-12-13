package p159P8;

import p209U8.LimitedDispatcher2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.x0, reason: use source file name */
/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\u000b\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"LP8/x0;", "LP8/D;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "limitedParallelism", "(I)LP8/D;", "E0", "N", "()LP8/x0;", "immediate", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class MainCoroutineDispatcher extends CoroutineDispatcher {
    /* JADX INFO: renamed from: E0 */
    public final String m10103E0() {
        MainCoroutineDispatcher mainCoroutineDispatcherMo10104N;
        MainCoroutineDispatcher mainCoroutineDispatcherM9888c = Dispatchers.m9888c();
        if (this == mainCoroutineDispatcherM9888c) {
            return "Dispatchers.Main";
        }
        try {
            mainCoroutineDispatcherMo10104N = mainCoroutineDispatcherM9888c.mo10104N();
        } catch (UnsupportedOperationException unused) {
            mainCoroutineDispatcherMo10104N = null;
        }
        if (this == mainCoroutineDispatcherMo10104N) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public abstract MainCoroutineDispatcher mo10104N();

    @Override // p159P8.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        LimitedDispatcher2.m11974a(parallelism);
        return this;
    }

    @Override // p159P8.CoroutineDispatcher
    public String toString() {
        String strM10103E0 = m10103E0();
        if (strM10103E0 != null) {
            return strM10103E0;
        }
        return DebugStrings.m9852a(this) + '@' + DebugStrings.m9853b(this);
    }
}
