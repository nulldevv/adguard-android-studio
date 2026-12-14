package x1;

/** OptionalHolder_N90_53d8b62d.kt */
public final class c$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a3.a e;

    public c$a$a$a(a3.a item) {
        super(1);
        this.e = item;
    }

    public final a3.b a(f3.a valueView) {
        kotlin.jvm.internal.p.f((Object) valueView, "valueView");
        a3.a item = this.e;
        Object object = item.a(valueView);
        return (a3.b) object;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        a3.b item2 = this.a(item);
        return item2;
    }
}
