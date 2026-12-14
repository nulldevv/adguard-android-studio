package N2;

/** ExportViewModel.kt */
public final class a$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N2.a e;
    public final O2.d$d i;

    public a$e(N2.a item, O2.d$d item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final O2.e a(O2.e state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        O2.f item = state.d();
        boolean flag = item instanceof O2.f$c;
        if (flag) {
            N2.a item2 = this.e;
            L.q item3 = N2.a.n(item2);
            O2.d$d item4 = this.i;
            android.net.Uri uri = item4.a();
            j0.a item5 = item3.c(uri);
            boolean flag2 = item5 instanceof j0.a$a;
            if (!flag2) {
                j0.a$d item6 = j0.a$d.b;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) item5, (Object) item6);
                if (!flag3) {
                    boolean flag4 = item5 instanceof j0.a$c;
                    if (!flag4) {
                        boolean flag5 = item5 instanceof j0.a$b;
                        if (!flag5) {
                            e7.l item7 = new e7.l();
                            throw item7;
                        }
                        N2.a item8 = this.e;
                        L.q item9 = N2.a.n(item8);
                        O2.d$d item10 = this.i;
                        android.net.Uri uri2 = item10.a();
                        item9.e(uri2);
                        O2.g item11 = O2.g.a;
                        return new O2.e((O2.b) null, (O2.f) item11);
                    }
                    N2.a item12 = this.e;
                    L.q item13 = N2.a.n(item12);
                    O2.d$d item14 = this.i;
                    android.net.Uri uri3 = item14.a();
                    item13.e(uri3);
                    O2.g item15 = O2.g.a;
                    return new O2.e((O2.b) null, (O2.f) item15);
                }
                O2.g item16 = O2.g.a;
                O2.e item17 = new O2.e((O2.b) null, (O2.f) item16);
                return item17;
            }
            j0.a$a item18 = (j0.a$a) item5;
            j0.d item19 = item18.b();
            java.util.List list = item19.a();
            boolean flag6 = list.isEmpty();
            if (!flag6) {
                N2.a item20 = this.e;
                L.d item21 = item19.b();
                java.util.List list2 = item19.a();
                java.util.List list3 = N2.a.l(item20, item21, list2);
                O2.d$d item22 = this.i;
                android.net.Uri uri4 = item22.a();
                O2.b item23 = new O2.b(uri4, item19);
                O2.f$a item24 = new O2.f$a(list3, false);
                O2.e item25 = new O2.e(item23, (O2.f) item24);
                return item25;
            }
            N2.a item26 = this.e;
            L.q item27 = N2.a.n(item26);
            O2.d$d item28 = this.i;
            android.net.Uri uri5 = item28.a();
            item27.e(uri5);
            O2.g item29 = O2.g.a;
            O2.e item30 = new O2.e((O2.b) null, (O2.f) item29);
            return item30;
        }
        return state;
    }

    public Object invoke(Object object) {
        O2.e item = (O2.e) object;
        O2.e item2 = this.a(item);
        return item2;
    }
}
