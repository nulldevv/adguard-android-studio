package y8;

/** DeserializedClassDescriptor.kt */
public final class d$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final y8.d$c e;
    public final y8.d i;

    public d$c$a(y8.d$c item, y8.d item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final J7.e a(i8.f name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        y8.d$c item = this.e;
        java.util.Map map = y8.d$c.b(item);
        Object object = map.get((Object) name);
        d8.g item2 = (d8.g) object;
        if (item2 == null) {
            return null;
        }
        y8.d item3 = this.i;
        y8.d$c item4 = this.e;
        w8.m item5 = item3.W0();
        z8.n item6 = item5.h();
        z8.i item7 = y8.d$c.c(item4);
        w8.m item8 = item3.W0();
        z8.n item9 = item8.h();
        y8.d$c$a$a item10 = new y8.d$c$a$a(item3, item2);
        y8.a item11 = new y8.a(item9, (t7.a) item10);
        J7.b0 item12 = J7.b0.a;
        M7.n item13 = M7.n.I0(item6, (J7.e) item3, name, item7, (K7.g) item11, item12);
        return item13;
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        J7.e item2 = this.a(item);
        return item2;
    }
}
