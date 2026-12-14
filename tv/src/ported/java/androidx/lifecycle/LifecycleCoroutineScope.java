package androidx.lifecycle;

/** Lifecycle.kt */
public abstract class LifecycleCoroutineScope implements X7.G {
    public LifecycleCoroutineScope() {}

    public abstract r6.g getCoroutineContext();

    public abstract androidx.lifecycle.Lifecycle getLifecycle$lifecycle_common();

    public final X7.n0 launchWhenCreated(kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1 item = new androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1(this, block, (r6.d) null);
        return X7.g.b((X7.G) this, (r6.g) null, (X7.I) null, (kotlin.jvm.functions.Function2) item, 3, (Object) null);
    }

    public final X7.n0 launchWhenResumed(kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1 item = new androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1(this, block, (r6.d) null);
        return X7.g.b((X7.G) this, (r6.g) null, (X7.I) null, (kotlin.jvm.functions.Function2) item, 3, (Object) null);
    }

    public final X7.n0 launchWhenStarted(kotlin.jvm.functions.Function2 block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1 item = new androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1(this, block, (r6.d) null);
        return X7.g.b((X7.G) this, (r6.g) null, (X7.I) null, (kotlin.jvm.functions.Function2) item, 3, (Object) null);
    }
}
