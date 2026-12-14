package E4;

/** SceneStartPayload.kt */
public final class j {
    public final boolean a;
    public final kotlin.jvm.functions.Function1 b;

    public j(boolean flag, kotlin.jvm.functions.Function1 payload) {
        kotlin.jvm.internal.p.g((Object) payload, "payload");
        this.a = flag;
        this.b = payload;
    }

    public final kotlin.jvm.functions.Function1 a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }
}
