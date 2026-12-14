package b4;

/** ObjectValueMapSerializer.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X3.b e;

    public c$a(X3.b item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b child) {
        kotlin.jvm.internal.p.g((Object) child, "child");
        X3.b item = this.e;
        item.serialize(child);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
