package E7;

/** ProtoContainer.kt */
public final class A$a extends E7.A {
    public final l7.c d;
    public final E7.A$a e;
    public final q7.b f;
    public final l7.c$c g;
    public final boolean h;

    public A$a(l7.c classProto, n7.c nameResolver, n7.g typeTable, R6.b0 item, E7.A$a item2) {
        super(nameResolver, typeTable, item, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) classProto, "classProto");
        kotlin.jvm.internal.p.f((Object) nameResolver, "nameResolver");
        kotlin.jvm.internal.p.f((Object) typeTable, "typeTable");
        this.d = classProto;
        this.e = item2;
        int value = classProto.F0();
        q7.b item3 = E7.y.a(nameResolver, value);
        this.f = item3;
        n7.b$d item4 = n7.b.f;
        int value2 = classProto.E0();
        Object object = item4.d(value2);
        l7.c$c item5 = (l7.c$c) object;
        if (item5 != null) {
            this.g = item5;
            n7.b$b item6 = n7.b.g;
            int value3 = classProto.E0();
            Boolean item7 = item6.f(value3);
            kotlin.jvm.internal.p.e((Object) item7, "get(...)");
            boolean flag = item7.booleanValue();
            this.h = flag;
            return;
        }
        l7.c$c item8 = l7.c$c.CLASS;
        this.g = item8;
        n7.b$b item9 = n7.b.g;
        int value4 = classProto.E0();
        Boolean item10 = item9.f(value4);
        kotlin.jvm.internal.p.e((Object) item10, "get(...)");
        boolean flag2 = item10.booleanValue();
        this.h = flag2;
    }

    public q7.c a() {
        q7.b item = this.f;
        q7.c item2 = item.b();
        kotlin.jvm.internal.p.e((Object) item2, "asSingleFqName(...)");
        return item2;
    }

    public final q7.b e() {
        return this.f;
    }

    public final l7.c f() {
        return this.d;
    }

    public final l7.c$c g() {
        return this.g;
    }

    public final E7.A$a h() {
        return this.e;
    }

    public final boolean i() {
        return this.h;
    }
}
