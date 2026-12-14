package G7;

/** DeserializedClassDescriptor.kt */
public final class d$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G7.d$c e;
    public final G7.d i;

    public d$c$a(G7.d$c item, G7.d item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final R6.e a(q7.f name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        G7.d$c item = this.e;
        java.util.Map map = G7.d$c.b(item);
        Object object = map.get((Object) name);
        l7.g item2 = (l7.g) object;
        if (item2 == null) {
            return null;
        }
        G7.d item3 = this.i;
        G7.d$c item4 = this.e;
        E7.m item5 = item3.W0();
        H7.n item6 = item5.h();
        H7.i item7 = G7.d$c.c(item4);
        E7.m item8 = item3.W0();
        H7.n item9 = item8.h();
        G7.d$c$a$a item10 = new G7.d$c$a$a(item3, item2);
        G7.a item11 = new G7.a(item9, (B6.a) item10);
        R6.b0 item12 = R6.b0.a;
        U6.n item13 = U6.n.I0(item6, (R6.e) item3, name, item7, (S6.g) item11, item12);
        return item13;
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        R6.e item2 = this.a(item);
        return item2;
    }
}
