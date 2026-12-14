package I4;

/** SceneDialogViewModel.kt */
public final class i {
    public static final I4.i$a h;
    public final long a;
    public final java.util.List b;
    public final A4.A c;
    public final kotlin.jvm.functions.Function1 d;
    public final kotlin.jvm.functions.Function1 e;
    public final kotlin.jvm.functions.Function1 f;
    public t7.a g;

    static {
        I4.i$a item = new I4.i$a((kotlin.jvm.internal.h) null);
        h = item;
    }

    public i(long value, java.util.List actInflaters, A4.A sceneInflater, kotlin.jvm.functions.Function1 setupStartPayload, kotlin.jvm.functions.Function1 setupNavigationPolicy, kotlin.jvm.functions.Function1 setupNavigationBackPolicy) {
        kotlin.jvm.internal.p.g((Object) actInflaters, "actInflaters");
        kotlin.jvm.internal.p.g((Object) sceneInflater, "sceneInflater");
        kotlin.jvm.internal.p.g((Object) setupStartPayload, "setupStartPayload");
        kotlin.jvm.internal.p.g((Object) setupNavigationPolicy, "setupNavigationPolicy");
        kotlin.jvm.internal.p.g((Object) setupNavigationBackPolicy, "setupNavigationBackPolicy");
        this.a = value;
        this.b = actInflaters;
        this.c = sceneInflater;
        this.d = setupStartPayload;
        this.e = setupNavigationPolicy;
        this.f = setupNavigationBackPolicy;
    }

    public final java.util.List a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final t7.a c() {
        return this.g;
    }

    public final A4.A d() {
        return this.c;
    }

    public final kotlin.jvm.functions.Function1 e() {
        return this.f;
    }

    public final kotlin.jvm.functions.Function1 f() {
        return this.e;
    }

    public final kotlin.jvm.functions.Function1 g() {
        return this.d;
    }
}
