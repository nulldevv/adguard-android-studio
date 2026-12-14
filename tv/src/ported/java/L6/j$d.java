package L6;

/** KCallableImpl.kt */
public final class j$d extends kotlin.jvm.internal.r implements B6.a {
    public final L6.j e;

    public j$d(L6.j item) {
        super(0);
        this.e = item;
    }

    public final L6.C a() {
        L6.j item = this.e;
        R6.b item2 = item.F();
        I7.G item3 = ((R6.a) item2).getReturnType();
        kotlin.jvm.internal.p.c((Object) item3);
        L6.j item4 = this.e;
        L6.j$d$a item5 = new L6.j$d$a(item4);
        return new L6.C(item3, (B6.a) item5);
    }

    public Object invoke() {
        L6.C item = this.a();
        return item;
    }
}
