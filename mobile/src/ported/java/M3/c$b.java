package M3;

/** UpdateManager.kt */
public final class c$b {
    public final n3.c a;
    public final kotlin.jvm.functions.Function2 b;

    public c$b(n3.c butler, kotlin.jvm.functions.Function2 updatePayload) {
        kotlin.jvm.internal.p.g((Object) butler, "butler");
        kotlin.jvm.internal.p.g((Object) updatePayload, "updatePayload");
        this.a = butler;
        this.b = updatePayload;
    }

    public static final kotlin.jvm.functions.Function2 a(M3.c$b item) {
        return item.b;
    }

    public final void b(kotlin.jvm.functions.Function1 stateListener) {
        kotlin.jvm.internal.p.g((Object) stateListener, "stateListener");
        n3.c item = this.a;
        n3.d item2 = n3.c.j(item, stateListener, false, 2, (Object) null);
        M3.c$b$a item3 = new M3.c$b$a(this);
        item2.h((kotlin.jvm.functions.Function1) item3);
    }
}
