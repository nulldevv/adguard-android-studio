package N2;

/** ImportViewModel.kt */
public final class b$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N2.b$d$a e;

    static {
        N2.b$d$a item = new N2.b$d$a();
        e = item;
    }

    public b$d$a() {
        super(1);
    }

    public final O2.j a(O2.j state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        O2.k item = state.e();
        boolean flag = item instanceof O2.k$e;
        if (flag) {
            state.f((O2.c) null);
            O2.k$f$b item2 = O2.k$f$b.a;
            state.j((O2.k) item2);
            return state;
        }
        return state;
    }

    public Object invoke(Object object) {
        O2.j item = (O2.j) object;
        O2.j item2 = this.a(item);
        return item2;
    }
}
