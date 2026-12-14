package D7;

/** KCallableImpl.kt */
public final class j$d extends kotlin.jvm.internal.r implements t7.a {
    public final D7.j e;

    public j$d(D7.j item) {
        super(0);
        this.e = item;
    }

    public final D7.C a() {
        D7.j item = this.e;
        J7.b item2 = item.F();
        A8.G item3 = ((J7.a) item2).getReturnType();
        kotlin.jvm.internal.p.d((Object) item3);
        D7.j item4 = this.e;
        D7.j$d$a item5 = new D7.j$d$a(item4);
        return new D7.C(item3, (t7.a) item5);
    }

    public Object invoke() {
        D7.C item = this.a();
        return item;
    }
}
