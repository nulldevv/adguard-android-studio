package w8;

/** MemberDeserializer.kt */
public final class x$d$a extends kotlin.jvm.internal.r implements t7.a {
    public final w8.x e;
    public final d8.n i;
    public final y8.j j;

    public x$d$a(w8.x item, d8.n item2, y8.j item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final o8.g a() {
        w8.x item = this.e;
        w8.m item2 = w8.x.b(item);
        J7.m item3 = item2.e();
        w8.A item4 = w8.x.a(item, item3);
        kotlin.jvm.internal.p.d((Object) item4);
        w8.x item5 = this.e;
        w8.m item6 = w8.x.b(item5);
        w8.k item7 = item6.c();
        w8.c item8 = item7.d();
        d8.n item9 = this.i;
        y8.j item10 = this.j;
        A8.G item11 = ((M7.C) item10).getReturnType();
        kotlin.jvm.internal.p.f((Object) item11, "getReturnType(...)");
        Object object = item8.a(item4, item9, item11);
        return (o8.g) object;
    }

    public Object invoke() {
        o8.g item = this.a();
        return item;
    }
}
