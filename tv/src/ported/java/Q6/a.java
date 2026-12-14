package Q6;

/** CloneableClassScope.kt */
public final class a extends B7.e {
    public static final Q6.a$a e;
    public static final q7.f f;

    static {
        Q6.a$a item = new Q6.a$a((kotlin.jvm.internal.h) null);
        e = item;
        q7.f item2 = q7.f.j("clone");
        kotlin.jvm.internal.p.e((Object) item2, "identifier(...)");
        f = item2;
    }

    public a(H7.n storageManager, R6.e containingClass) {
        super(storageManager, containingClass);
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) containingClass, "containingClass");
    }

    public static final q7.f m() {
        return Q6.a.f;
    }

    public java.util.List i() {
        R6.e item = this.l();
        S6.g$a item2 = S6.g.b;
        S6.g item3 = item2.b();
        q7.f item4 = Q6.a.f;
        R6.b$a item5 = R6.b$a.DECLARATION;
        R6.b0 item6 = R6.b0.a;
        U6.G item7 = U6.G.i1((R6.m) item, item3, item4, item5, item6);
        R6.e item8 = this.l();
        R6.Y item9 = item8.F0();
        java.util.List list = n6.q.m();
        java.util.List list2 = n6.q.m();
        java.util.List list3 = n6.q.m();
        R6.e item10 = this.l();
        O6.h item11 = y7.c.j((R6.m) item10);
        I7.O item12 = item11.i();
        R6.E item13 = R6.E.OPEN;
        R6.u item14 = R6.t.c;
        item7.k1((R6.Y) null, item9, list, list2, list3, (I7.G) item12, item13, item14);
        return n6.q.e((Object) item7);
    }
}
