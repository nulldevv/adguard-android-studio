package o3;

/** FlowOperations.kt */
public final class l implements o3.h {
    public final kotlin.jvm.functions.Function1 a;

    public l(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        this.a = block;
    }

    public Object a(o3.i item) {
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public void b(o3.i status) {
        kotlin.jvm.internal.p.g((Object) status, "status");
        kotlin.jvm.functions.Function1 function1 = this.a;
        function1.invoke((Object) status);
    }
}
