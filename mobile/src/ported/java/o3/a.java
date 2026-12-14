package o3;

/** FlowOperations.kt */
public final class a implements o3.h {
    public kotlin.jvm.functions.Function1 a;

    public a(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        this.a = block;
    }

    public Object a(o3.i item) {
        Boolean item2 = this.b(item);
        return item2;
    }

    public Boolean b(o3.i status) {
        kotlin.jvm.internal.p.g((Object) status, "status");
        kotlin.jvm.functions.Function1 function1 = this.a;
        Object object = function1.invoke((Object) status);
        return (Boolean) object;
    }
}
