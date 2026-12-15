package androidx.lifecycle;

import X7.F0;
import X7.T;
import kotlin.jvm.internal.p;

/** Lifecycle.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"},
    d2 = {"coroutineScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Landroidx/lifecycle/Lifecycle;", "getCoroutineScope", "(Landroidx/lifecycle/Lifecycle;)Landroidx/lifecycle/LifecycleCoroutineScope;", "lifecycle-common"},
    k = 2,
    mv = {1, 8, 0},
    xi = 48
)
public final class LifecycleKt {
    private LifecycleKt() {}

    public static final LifecycleCoroutineScope getCoroutineScope(Lifecycle lifecycle) {
        p.f(lifecycle, "<this>");

        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        do {
            lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl)lifecycle.getInternalScopeRef().get();
            if (lifecycleCoroutineScopeImpl != null) {
                return lifecycleCoroutineScopeImpl;
            }

            lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(lifecycle, F0.b(null, 1, null).plus(T.c().N()));
        } while (!e.a(lifecycle.getInternalScopeRef(), null, lifecycleCoroutineScopeImpl));

        lifecycleCoroutineScopeImpl.register();
        return lifecycleCoroutineScopeImpl;
    }
}
