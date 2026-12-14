package E7;

/** MemberDeserializer.kt */
public final class x$d$a extends kotlin.jvm.internal.r implements B6.a {
    public final E7.x e;
    public final l7.n i;
    public final G7.j j;

    public x$d$a(E7.x item, l7.n item2, G7.j item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final w7.g a() {
        E7.x item = this.e;
        E7.m item2 = E7.x.b(item);
        R6.m item3 = item2.e();
        E7.A item4 = E7.x.a(item, item3);
        kotlin.jvm.internal.p.c((Object) item4);
        E7.x item5 = this.e;
        E7.m item6 = E7.x.b(item5);
        E7.k item7 = item6.c();
        E7.c item8 = item7.d();
        l7.n item9 = this.i;
        G7.j item10 = this.j;
        I7.G item11 = ((U6.C) item10).getReturnType();
        kotlin.jvm.internal.p.e((Object) item11, "getReturnType(...)");
        Object object = item8.j(item4, item9, item11);
        return (w7.g) object;
    }

    public Object invoke() {
        w7.g item = this.a();
        return item;
    }
}
