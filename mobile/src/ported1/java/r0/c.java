package r0;

/** AppTimelineProviderImpl.kt */
public final class c implements r0.b {
    public static final r0.c$a c;
    public final android.content.Context a;
    public final X3.c b;

    static {
        r0.c$a item = new r0.c$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public c(android.content.Context context, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = context;
        this.b = jsonSerializer;
    }

    public static final android.content.Context c(r0.c item) {
        return item.a;
    }

    public n4.m a(r0.a item) {
        kotlin.jvm.internal.p.g((Object) item, "storageFactory");
        F1.b item2 = new F1.b();
        android.content.Context context = this.a;
        r0.c$b item3 = new r0.c$b(this);
        t0.a item4 = new t0.a((n4.g) item, context, (t7.a) item3);
        e7.n item5 = e7.t.a((Object) item2, (Object) item4);
        F1.a item6 = new F1.a();
        android.content.Context context2 = this.a;
        X3.c item7 = this.b;
        s0.a item8 = new s0.a((n4.g) item, context2, item7);
        e7.n item9 = e7.t.a((Object) item6, (Object) item8);
        F1.q item10 = new F1.q();
        X3.c item11 = this.b;
        F0.a item12 = new F0.a(item, item11);
        e7.n item13 = e7.t.a((Object) item10, (Object) item12);
        F1.p item14 = new F1.p();
        e7.n item15 = e7.t.a((Object) item14, (Object) null);
        F1.o item16 = new F1.o();
        E0.a item17 = new E0.a(item);
        e7.n item18 = e7.t.a((Object) item16, (Object) item17);
        F1.n item19 = new F1.n();
        D0.a item20 = new D0.a(item);
        e7.n item21 = e7.t.a((Object) item19, (Object) item20);
        F1.m item22 = new F1.m();
        android.content.Context context3 = this.a;
        C0.a item23 = new C0.a((n4.g) item, context3);
        e7.n item24 = e7.t.a((Object) item22, (Object) item23);
        F1.l item25 = new F1.l();
        B0.a item26 = new B0.a((n4.g) item);
        e7.n item27 = e7.t.a((Object) item25, (Object) item26);
        F1.k item28 = new F1.k();
        e7.n item29 = e7.t.a((Object) item28, (Object) null);
        F1.j item30 = new F1.j();
        X3.c item31 = this.b;
        A0.a item32 = new A0.a((n4.g) item, item31);
        e7.n item33 = e7.t.a((Object) item30, (Object) item32);
        F1.i item34 = new F1.i();
        android.content.Context context4 = this.a;
        X3.c item35 = this.b;
        z0.a item36 = new z0.a((n4.g) item, context4, item35);
        e7.n item37 = e7.t.a((Object) item34, (Object) item36);
        F1.h item38 = new F1.h();
        android.content.Context context5 = this.a;
        y0.a item39 = new y0.a((n4.g) item, context5);
        e7.n item40 = e7.t.a((Object) item38, (Object) item39);
        F1.g item41 = new F1.g();
        android.content.Context context6 = this.a;
        x0.a item42 = new x0.a((n4.g) item, context6);
        e7.n item43 = e7.t.a((Object) item41, (Object) item42);
        F1.f item44 = new F1.f();
        android.content.Context context7 = this.a;
        w0.a item45 = new w0.a((n4.g) item, context7);
        e7.n item46 = e7.t.a((Object) item44, (Object) item45);
        F1.e item47 = new F1.e();
        android.content.Context context8 = this.a;
        v0.a item48 = new v0.a((n4.g) item, context8);
        e7.n item49 = e7.t.a((Object) item47, (Object) item48);
        F1.d item50 = new F1.d();
        android.content.Context context9 = this.a;
        u0.a item51 = new u0.a((n4.g) item, context9);
        e7.n item52 = e7.t.a((Object) item50, (Object) item51);
        F1.c item53 = new F1.c();
        e7.n item54 = e7.t.a((Object) item53, (Object) null);
        e7.n[] array = new e7.n[] {item5, item9, item13, item15, item18, item21, item24, item27, item29, item33, item37, item40, item43, item46, item49, item52, item54};
        return new n4.m(array);
    }

    public n4.f b(n4.g storageFactory) {
        kotlin.jvm.internal.p.g((Object) storageFactory, "storageFactory");
        android.content.Context context = this.a;
        o4.c$a item = new o4.c$a("base", context);
        n4.l item2 = new n4.l(storageFactory, (o4.c) item, (String) null, 4, (kotlin.jvm.internal.h) null);
        return item2;
    }
}
