package P8;

import java.util.concurrent.Executor;

/** Executors.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003*\f\b\u0007\u0010\u0005\"\u00020\u00042\u00020\u0004\u00a8\u0006\u0006"},
    d2 = {"Ljava/util/concurrent/Executor;", "LP8/D;", "a", "(Ljava/util/concurrent/Executor;)LP8/D;", "LP8/d0;", "CloseableCoroutineDispatcher", "kotlinx-coroutines-core"},
    k = 2,
    mv = {1, 8, 0}
)
public final class f0 {
    private f0() {}

    public static final D a(Executor executor) {
        S value;
        if (executor instanceof S) {
            value = (S)executor;
        } else {
            value = null;
        }

        if (value != null) {
            D value2 = value.e;
            if (value2 != null) {
                return value2;
            }
        }

        return new e0(executor);
    }
}
