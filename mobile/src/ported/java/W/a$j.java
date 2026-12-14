package W;

/** FilteringLogImpExData.kt */
public final class a$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final W.a$j e;

    static {
        W.a$j item = new W.a$j();
        e = item;
    }

    public a$j() {
        super(2);
    }

    public final void a(c4.b arrayView, d3.a type) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) type, "type");
        String text = ((Enum) type).name();
        arrayView.g(text);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        d3.a item2 = (d3.a) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
