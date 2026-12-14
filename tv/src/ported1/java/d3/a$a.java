package d3;

/** ListDeserializer.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final d3.a e;

    public a$a(d3.a item) {
        super(1);
        this.e = item;
    }

    public final Object a(f3.a itemView) {
        kotlin.jvm.internal.p.f((Object) itemView, "itemView");
        d3.a item = this.e;
        a3.a item2 = d3.a.b(item);
        return itemView.l(item2);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        return this.a(item);
    }
}
