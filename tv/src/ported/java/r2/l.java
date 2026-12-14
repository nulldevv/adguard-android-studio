package r2;

/** FlowOperations.kt */
public final class l implements r2.h {
    public final kotlin.jvm.functions.Function1 a;

    public l(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        this.a = block;
    }

    public Object a(r2.i item) {
        this.b(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public void b(r2.i status) {
        kotlin.jvm.internal.p.f((Object) status, "status");
        kotlin.jvm.functions.Function1 function1 = this.a;
        function1.invoke((Object) status);
    }
}
