package O5;

/** CorePlugin.java */
public class a$n implements N5.l$c {
    public a$n() {}

    public void a(N5.l item, m8.r item2) {
        m8.l item3 = (m8.l) item2;
        this.b(item, item3);
    }

    public void b(N5.l item, m8.l item2) {
        N5.g item3 = item.p();
        N5.j item4 = item3.c();
        Class type = m8.l.class;
        N5.s item5 = item4.get(type);
        if (item5 != null) {
            int value = item.length();
            item.g((m8.r) item2);
            int value2 = item.length();
            if (value != value2) {
                N5.g item6 = item.p();
                m8.r item7 = ((m8.r) item2).f();
                boolean flag = item7 instanceof m8.n;
                S5.a item8 = item6.a();
                String text = item2.m();
                String text2 = item8.b(text);
                N5.q item9 = item.D();
                N5.o item10 = R5.c.a;
                item10.d(item9, (Object) text2);
                N5.o item11 = R5.c.b;
                Boolean item12 = Boolean.valueOf(flag);
                item11.d(item9, (Object) item12);
                N5.o item13 = R5.c.c;
                item13.d(item9, (Object) null);
                Object object = item5.a(item6, item9);
                item.e(value, object);
                return;
            }
            N5.t item14 = item.builder();
            item14.a((char) 65532);
            N5.g item15 = item.p();
            m8.r item16 = ((m8.r) item2).f();
            boolean flag2 = item16 instanceof m8.n;
            S5.a item17 = item15.a();
            String text3 = item2.m();
            String text4 = item17.b(text3);
            N5.q item18 = item.D();
            N5.o item19 = R5.c.a;
            item19.d(item18, (Object) text4);
            N5.o item20 = R5.c.b;
            Boolean item21 = Boolean.valueOf(flag2);
            item20.d(item18, (Object) item21);
            N5.o item22 = R5.c.c;
            item22.d(item18, (Object) null);
            Object object2 = item5.a(item15, item18);
            item.e(value, object2);
            return;
        }
        item.g((m8.r) item2);
    }
}
