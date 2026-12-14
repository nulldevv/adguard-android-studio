package e3;

/** ObjectValueMapSerializer.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a3.b e;

    public c$a(a3.b item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b child) {
        kotlin.jvm.internal.p.f((Object) child, "child");
        a3.b item = this.e;
        item.serialize(child);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
