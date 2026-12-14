package m0;

/** AppTimelineProviderImpl.kt */
public final class c implements m0.b {
    public static final m0.c$a c;
    public final android.content.Context a;
    public final a3.c b;

    static {
        m0.c$a item = new m0.c$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public c(android.content.Context context, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = context;
        this.b = jsonSerializer;
    }

    public static final android.content.Context c(m0.c item) {
        return item.a;
    }

    public q3.m a(m0.a item) {
        kotlin.jvm.internal.p.f((Object) item, "storageFactory");
        u1.b item2 = new u1.b();
        android.content.Context context = this.a;
        m0.c$b item3 = new m0.c$b(this);
        o0.a item4 = new o0.a((q3.g) item, context, (B6.a) item3);
        m6.n item5 = m6.t.a((Object) item2, (Object) item4);
        u1.a item6 = new u1.a();
        android.content.Context context2 = this.a;
        a3.c item7 = this.b;
        n0.a item8 = new n0.a((q3.g) item, context2, item7);
        m6.n item9 = m6.t.a((Object) item6, (Object) item8);
        u1.q item10 = new u1.q();
        a3.c item11 = this.b;
        A0.a item12 = new A0.a(item, item11);
        m6.n item13 = m6.t.a((Object) item10, (Object) item12);
        u1.p item14 = new u1.p();
        m6.n item15 = m6.t.a((Object) item14, (Object) null);
        u1.o item16 = new u1.o();
        z0.a item17 = new z0.a(item);
        m6.n item18 = m6.t.a((Object) item16, (Object) item17);
        u1.n item19 = new u1.n();
        y0.a item20 = new y0.a(item);
        m6.n item21 = m6.t.a((Object) item19, (Object) item20);
        u1.m item22 = new u1.m();
        android.content.Context context3 = this.a;
        x0.a item23 = new x0.a((q3.g) item, context3);
        m6.n item24 = m6.t.a((Object) item22, (Object) item23);
        u1.l item25 = new u1.l();
        w0.a item26 = new w0.a((q3.g) item);
        m6.n item27 = m6.t.a((Object) item25, (Object) item26);
        u1.k item28 = new u1.k();
        m6.n item29 = m6.t.a((Object) item28, (Object) null);
        u1.j item30 = new u1.j();
        a3.c item31 = this.b;
        v0.a item32 = new v0.a((q3.g) item, item31);
        m6.n item33 = m6.t.a((Object) item30, (Object) item32);
        u1.i item34 = new u1.i();
        android.content.Context context4 = this.a;
        a3.c item35 = this.b;
        u0.a item36 = new u0.a((q3.g) item, context4, item35);
        m6.n item37 = m6.t.a((Object) item34, (Object) item36);
        u1.h item38 = new u1.h();
        android.content.Context context5 = this.a;
        t0.a item39 = new t0.a((q3.g) item, context5);
        m6.n item40 = m6.t.a((Object) item38, (Object) item39);
        u1.g item41 = new u1.g();
        android.content.Context context6 = this.a;
        s0.a item42 = new s0.a((q3.g) item, context6);
        m6.n item43 = m6.t.a((Object) item41, (Object) item42);
        u1.f item44 = new u1.f();
        android.content.Context context7 = this.a;
        r0.a item45 = new r0.a((q3.g) item, context7);
        m6.n item46 = m6.t.a((Object) item44, (Object) item45);
        u1.e item47 = new u1.e();
        android.content.Context context8 = this.a;
        q0.a item48 = new q0.a((q3.g) item, context8);
        m6.n item49 = m6.t.a((Object) item47, (Object) item48);
        u1.d item50 = new u1.d();
        android.content.Context context9 = this.a;
        p0.a item51 = new p0.a((q3.g) item, context9);
        m6.n item52 = m6.t.a((Object) item50, (Object) item51);
        u1.c item53 = new u1.c();
        m6.n item54 = m6.t.a((Object) item53, (Object) null);
        m6.n[] array = new m6.n[] {item5, item9, item13, item15, item18, item21, item24, item27, item29, item33, item37, item40, item43, item46, item49, item52, item54};
        return new q3.m(array);
    }

    public q3.f b(q3.g storageFactory) {
        kotlin.jvm.internal.p.f((Object) storageFactory, "storageFactory");
        android.content.Context context = this.a;
        r3.c$a item = new r3.c$a("base", context);
        q3.l item2 = new q3.l(storageFactory, (r3.c) item, (String) null, 4, (kotlin.jvm.internal.h) null);
        return item2;
    }
}
