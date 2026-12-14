package I3;

/** SceneDialogViewModel.kt */
public final class i {
    public static final I3.i$a g;
    public final long a;
    public final java.util.List b;
    public final B3.t c;
    public final kotlin.jvm.functions.Function1 d;
    public final kotlin.jvm.functions.Function1 e;
    public final kotlin.jvm.functions.Function1 f;

    static {
        I3.i$a item = new I3.i$a((kotlin.jvm.internal.h) null);
        g = item;
    }

    public i(long value, java.util.List actInflaters, B3.t sceneInflater, kotlin.jvm.functions.Function1 setupStartPayload, kotlin.jvm.functions.Function1 setupNavigationPolicy, kotlin.jvm.functions.Function1 setupNavigationBackPolicy) {
        kotlin.jvm.internal.p.f((Object) actInflaters, "actInflaters");
        kotlin.jvm.internal.p.f((Object) sceneInflater, "sceneInflater");
        kotlin.jvm.internal.p.f((Object) setupStartPayload, "setupStartPayload");
        kotlin.jvm.internal.p.f((Object) setupNavigationPolicy, "setupNavigationPolicy");
        kotlin.jvm.internal.p.f((Object) setupNavigationBackPolicy, "setupNavigationBackPolicy");
        this.a = value;
        this.b = actInflaters;
        this.c = sceneInflater;
        this.d = setupStartPayload;
        this.e = setupNavigationPolicy;
        this.f = setupNavigationBackPolicy;
    }
}
