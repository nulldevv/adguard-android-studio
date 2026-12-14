package G6;

/** CorePlugin.java */
public class a$n implements F6.l$c {
    public a$n() {}

    public void a(F6.l item, e9.r item2) {
        e9.l item3 = (e9.l) item2;
        this.b(item, item3);
    }

    public void b(F6.l item, e9.l item2) {
        F6.g item3 = item.l();
        F6.j item4 = item3.c();
        Class type = e9.l.class;
        F6.s item5 = item4.get(type);
        if (item5 != null) {
            int value = item.length();
            item.E((e9.r) item2);
            int value2 = item.length();
            if (value != value2) {
                F6.g item6 = item.l();
                e9.r item7 = ((e9.r) item2).f();
                boolean flag = item7 instanceof e9.n;
                K6.a item8 = item6.a();
                String text = item2.m();
                String text2 = item8.b(text);
                F6.q item9 = item.A();
                F6.o item10 = J6.c.a;
                item10.d(item9, (Object) text2);
                F6.o item11 = J6.c.b;
                Boolean item12 = Boolean.valueOf(flag);
                item11.d(item9, (Object) item12);
                F6.o item13 = J6.c.c;
                item13.d(item9, (Object) null);
                Object object = item5.a(item6, item9);
                item.d(value, object);
                return;
            }
            F6.t item14 = item.builder();
            item14.a((char) 65532);
            F6.g item15 = item.l();
            e9.r item16 = ((e9.r) item2).f();
            boolean flag2 = item16 instanceof e9.n;
            K6.a item17 = item15.a();
            String text3 = item2.m();
            String text4 = item17.b(text3);
            F6.q item18 = item.A();
            F6.o item19 = J6.c.a;
            item19.d(item18, (Object) text4);
            F6.o item20 = J6.c.b;
            Boolean item21 = Boolean.valueOf(flag2);
            item20.d(item18, (Object) item21);
            F6.o item22 = J6.c.c;
            item22.d(item18, (Object) null);
            Object object2 = item5.a(item15, item18);
            item.d(value, object2);
            return;
        }
        item.E((e9.r) item2);
    }
}
