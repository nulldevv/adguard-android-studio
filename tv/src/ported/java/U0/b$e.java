package U0;

/** SettingsManagerImpl.kt */
public final class b$e extends kotlin.jvm.internal.r implements B6.a {
    public final U0.b e;

    public b$e(U0.b item) {
        super(0);
        this.e = item;
    }

    public final V0.a a() {
        U0.b item = this.e;
        t1.x item2 = U0.b.S1(item);
        String text = item2.n();
        if (text != null) {
            U0.b item3 = this.e;
            t4.c item4 = U0.b.O0(item3);
            return new V0.a(text, item4);
        }
        t4.b item5 = t4.b.a;
        o1.s$a item6 = o1.s.j;
        U0.b item7 = this.e;
        a3.c item8 = U0.b.R1(item7);
        String text2 = item5.d("/install.id");
        if (text2 != null) {
            Object object = item8.a(text2, (a3.a) item6);
            o1.s item9 = (o1.s) object;
            if (item9 == null) {
                U0.b item10 = this.e;
                t4.c item11 = U0.b.O0(item10);
                return new V0.a((String) null, item11);
            }
            String text3 = item9.a();
            if (text3 == null) {
                U0.b item12 = this.e;
                t4.c item13 = U0.b.O0(item12);
                return new V0.a((String) null, item13);
            }
            U0.b item14 = this.e;
            t1.x item15 = U0.b.S1(item14);
            item15.q(text3);
            U0.b item16 = this.e;
            t4.c item17 = U0.b.O0(item16);
            return new V0.a(text3, item17);
        }
        o1.s item18 = (o1.s) null;
        if (item18 == null) {
            U0.b item19 = this.e;
            t4.c item20 = U0.b.O0(item19);
            return new V0.a((String) null, item20);
        }
        String text4 = item18.a();
        if (text4 == null) {
            U0.b item21 = this.e;
            t4.c item22 = U0.b.O0(item21);
            return new V0.a((String) null, item22);
        }
        U0.b item23 = this.e;
        t1.x item24 = U0.b.S1(item23);
        item24.q(text4);
        U0.b item25 = this.e;
        t4.c item26 = U0.b.O0(item25);
        return new V0.a(text4, item26);
    }

    public Object invoke() {
        V0.a item = this.a();
        return item;
    }
}
