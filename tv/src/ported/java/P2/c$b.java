package P2;

/** UpdateManager.kt */
public final class c$b {
    public final q2.c a;
    public final kotlin.jvm.functions.Function2 b;

    public c$b(q2.c butler, kotlin.jvm.functions.Function2 updatePayload) {
        kotlin.jvm.internal.p.f((Object) butler, "butler");
        kotlin.jvm.internal.p.f((Object) updatePayload, "updatePayload");
        this.a = butler;
        this.b = updatePayload;
    }

    public static final kotlin.jvm.functions.Function2 a(P2.c$b item) {
        return item.b;
    }

    public final void b(kotlin.jvm.functions.Function1 stateListener) {
        kotlin.jvm.internal.p.f((Object) stateListener, "stateListener");
        q2.c item = this.a;
        q2.d item2 = q2.c.j(item, stateListener, false, 2, (Object) null);
        P2.c$b$a item3 = new P2.c$b$a(this);
        item2.h((kotlin.jvm.functions.Function1) item3);
    }
}
