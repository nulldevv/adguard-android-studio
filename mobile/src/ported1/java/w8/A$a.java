package w8;

/** ProtoContainer.kt */
public final class A$a extends w8.A {
    public final d8.c d;
    public final w8.A$a e;
    public final i8.b f;
    public final d8.c$c g;
    public final boolean h;

    public A$a(d8.c classProto, f8.c nameResolver, f8.g typeTable, J7.b0 item, w8.A$a item2) {
        super(nameResolver, typeTable, item, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) classProto, "classProto");
        kotlin.jvm.internal.p.g((Object) nameResolver, "nameResolver");
        kotlin.jvm.internal.p.g((Object) typeTable, "typeTable");
        this.d = classProto;
        this.e = item2;
        int value = classProto.F0();
        i8.b item3 = w8.y.a(nameResolver, value);
        this.f = item3;
        f8.b$d item4 = f8.b.f;
        int value2 = classProto.E0();
        Object object = item4.d(value2);
        d8.c$c item5 = (d8.c$c) object;
        if (item5 != null) {
            this.g = item5;
            f8.b$b item6 = f8.b.g;
            int value3 = classProto.E0();
            Boolean item7 = item6.f(value3);
            kotlin.jvm.internal.p.f((Object) item7, "get(...)");
            boolean flag = item7.booleanValue();
            this.h = flag;
            return;
        }
        d8.c$c item8 = d8.c$c.CLASS;
        this.g = item8;
        f8.b$b item9 = f8.b.g;
        int value4 = classProto.E0();
        Boolean item10 = item9.f(value4);
        kotlin.jvm.internal.p.f((Object) item10, "get(...)");
        boolean flag2 = item10.booleanValue();
        this.h = flag2;
    }

    public i8.c a() {
        i8.b item = this.f;
        i8.c item2 = item.b();
        kotlin.jvm.internal.p.f((Object) item2, "asSingleFqName(...)");
        return item2;
    }

    public final i8.b e() {
        return this.f;
    }

    public final d8.c f() {
        return this.d;
    }

    public final d8.c$c g() {
        return this.g;
    }

    public final w8.A$a h() {
        return this.e;
    }

    public final boolean i() {
        return this.h;
    }
}
