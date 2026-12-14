package a1;

/** SettingsManagerImpl.kt */
public final class b$e extends kotlin.jvm.internal.r implements t7.a {
    public final a1.b e;

    public b$e(a1.b item) {
        super(0);
        this.e = item;
    }

    public final b1.a a() {
        a1.b item = this.e;
        E1.x item2 = a1.b.U0(item);
        String text = item2.W3();
        if (text != null) {
            a1.b item3 = this.e;
            x5.c item4 = a1.b.D(item3);
            return new b1.a(text, item4);
        }
        x5.b item5 = x5.b.a;
        z1.s$a item6 = z1.s.j;
        a1.b item7 = this.e;
        X3.c item8 = a1.b.R0(item7);
        String text2 = item5.d("/install.id");
        if (text2 != null) {
            Object object = item8.b(text2, (X3.a) item6);
            z1.s item9 = (z1.s) object;
            if (item9 == null) {
                a1.b item10 = this.e;
                x5.c item11 = a1.b.D(item10);
                return new b1.a((String) null, item11);
            }
            String text3 = item9.a();
            if (text3 == null) {
                a1.b item12 = this.e;
                x5.c item13 = a1.b.D(item12);
                return new b1.a((String) null, item13);
            }
            a1.b item14 = this.e;
            E1.x item15 = a1.b.U0(item14);
            item15.Z3(text3);
            a1.b item16 = this.e;
            x5.c item17 = a1.b.D(item16);
            return new b1.a(text3, item17);
        }
        z1.s item18 = (z1.s) null;
        if (item18 == null) {
            a1.b item19 = this.e;
            x5.c item20 = a1.b.D(item19);
            return new b1.a((String) null, item20);
        }
        String text4 = item18.a();
        if (text4 == null) {
            a1.b item21 = this.e;
            x5.c item22 = a1.b.D(item21);
            return new b1.a((String) null, item22);
        }
        a1.b item23 = this.e;
        E1.x item24 = a1.b.U0(item23);
        item24.Z3(text4);
        a1.b item25 = this.e;
        x5.c item26 = a1.b.D(item25);
        return new b1.a(text4, item26);
    }

    public Object invoke() {
        b1.a item = this.a();
        return item;
    }
}
