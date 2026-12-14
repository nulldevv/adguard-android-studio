package androidx.lifecycle;

/** Lifecycle.kt */
public abstract class LifecycleCoroutineScope implements P8.G {
    public LifecycleCoroutineScope() {}

    public abstract j7.g getCoroutineContext();

    public abstract androidx.lifecycle.Lifecycle getLifecycle$lifecycle_common();

    public final P8.n0 launchWhenCreated(kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1 item = new androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1(this, block, (j7.d) null);
        return P8.g.b((P8.G) this, (j7.g) null, (P8.I) null, (kotlin.jvm.functions.Function2) item, 3, (Object) null);
    }

    public final P8.n0 launchWhenResumed(kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1 item = new androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1(this, block, (j7.d) null);
        return P8.g.b((P8.G) this, (j7.g) null, (P8.I) null, (kotlin.jvm.functions.Function2) item, 3, (Object) null);
    }

    public final P8.n0 launchWhenStarted(kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1 item = new androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1(this, block, (j7.d) null);
        return P8.g.b((P8.G) this, (j7.g) null, (P8.I) null, (kotlin.jvm.functions.Function2) item, 3, (Object) null);
    }
}
