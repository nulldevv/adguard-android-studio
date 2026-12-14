package a4;

/** ListDeserializer.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a4.a e;

    public a$a(a4.a item) {
        super(1);
        this.e = item;
    }

    public final Object a(c4.a itemView) {
        kotlin.jvm.internal.p.g((Object) itemView, "itemView");
        a4.a item = this.e;
        X3.a item2 = a4.a.b(item);
        return itemView.o(item2);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        return this.a(item);
    }
}
