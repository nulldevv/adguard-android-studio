package I7;

/** CloneableClassScope.kt */
public final class a extends t8.e {
    public static final I7.a$a e;
    public static final i8.f f;

    static {
        I7.a$a item = new I7.a$a((kotlin.jvm.internal.h) null);
        e = item;
        i8.f item2 = i8.f.j("clone");
        kotlin.jvm.internal.p.f((Object) item2, "identifier(...)");
        f = item2;
    }

    public a(z8.n storageManager, J7.e containingClass) {
        super(storageManager, containingClass);
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) containingClass, "containingClass");
    }

    public static final i8.f m() {
        return I7.a.f;
    }

    public java.util.List i() {
        J7.e item = this.l();
        K7.g$a item2 = K7.g.a;
        K7.g item3 = item2.b();
        i8.f item4 = I7.a.f;
        J7.b$a item5 = J7.b$a.DECLARATION;
        J7.b0 item6 = J7.b0.a;
        M7.G item7 = M7.G.i1((J7.m) item, item3, item4, item5, item6);
        J7.e item8 = this.l();
        J7.Y item9 = item8.F0();
        java.util.List list = f7.q.m();
        java.util.List list2 = f7.q.m();
        java.util.List list3 = f7.q.m();
        J7.e item10 = this.l();
        G7.h item11 = q8.c.j((J7.m) item10);
        A8.O item12 = item11.i();
        J7.E item13 = J7.E.OPEN;
        J7.u item14 = J7.t.c;
        item7.k1((J7.Y) null, item9, list, list2, list3, (A8.G) item12, item13, item14);
        return f7.q.e((Object) item7);
    }
}
