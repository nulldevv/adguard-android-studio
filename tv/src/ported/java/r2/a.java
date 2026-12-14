package r2;

/** FlowOperations.kt */
public final class a implements r2.h {
    public kotlin.jvm.functions.Function1 a;

    public a(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        this.a = block;
    }

    public Object a(r2.i item) {
        Boolean item2 = this.b(item);
        return item2;
    }

    public Boolean b(r2.i status) {
        kotlin.jvm.internal.p.f((Object) status, "status");
        kotlin.jvm.functions.Function1 function1 = this.a;
        Object object = function1.invoke((Object) status);
        return (Boolean) object;
    }
}
