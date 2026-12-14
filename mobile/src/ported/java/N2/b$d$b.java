package N2;

/** ImportViewModel.kt */
public final class b$d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final O2.c e;
    public final java.util.List i;
    public final N2.b j;

    public b$d$b(O2.c item, java.util.List list, N2.b item2) {
        super(1);
        this.e = item;
        this.i = list;
        this.j = item2;
    }

    public final O2.j a(O2.j state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        O2.k item = state.e();
        boolean flag = item instanceof O2.k$e;
        if (flag) {
            O2.c item2 = this.e;
            java.util.List list = this.i;
            O2.c item3 = O2.c.b(item2, (android.net.Uri) null, (j0.e) null, (O2.o) null, list, 7, (Object) null);
            state.f(item3);
            N2.b item4 = this.j;
            boolean flag2 = N2.b.l(item4, state);
            if (!flag2) {
                N2.b item5 = this.j;
                O2.k item6 = N2.b.A(item5, item3, (java.util.Set) null, 2, (Object) null);
                state.j(item6);
                return state;
            }
            state.g(true);
            N2.b item7 = this.j;
            C2.a item8 = N2.b.n(item7);
            item8.b();
            N2.b item9 = this.j;
            O2.k item10 = N2.b.A(item9, item3, (java.util.Set) null, 2, (Object) null);
            state.j(item10);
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
