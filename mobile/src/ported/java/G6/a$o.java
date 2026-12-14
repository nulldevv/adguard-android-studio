package G6;

/** CorePlugin.java */
public class a$o implements F6.l$c {
    public a$o() {}

    public void a(F6.l item, e9.r item2) {
        e9.q item3 = (e9.q) item2;
        this.b(item, item3);
    }

    public void b(F6.l item, e9.q item2) {
        int value = item.length();
        item.E((e9.r) item2);
        e9.a item3 = ((e9.a) item2).m();
        boolean flag = item3 instanceof e9.s;
        if (!flag) {
            F6.o item4 = G6.b.a;
            F6.q item5 = item.A();
            G6.b$a item6 = G6.b$a.BULLET;
            item4.d(item5, (Object) item6);
            F6.o item7 = G6.b.b;
            F6.q item8 = item.A();
            int value2 = G6.a.k((e9.r) item2);
            Integer integer = Integer.valueOf(value2);
            item7.d(item8, (Object) integer);
            item.z((e9.r) item2, value);
            boolean flag2 = item.x((e9.r) item2);
            if (!flag2) {
                return;
            }
            item.t();
            return;
        }
        e9.s item9 = (e9.s) item3;
        int value3 = item9.q();
        F6.o item10 = G6.b.a;
        F6.q item11 = item.A();
        G6.b$a item12 = G6.b$a.ORDERED;
        item10.d(item11, (Object) item12);
        F6.o item13 = G6.b.c;
        F6.q item14 = item.A();
        Integer integer2 = Integer.valueOf(value3);
        item13.d(item14, (Object) integer2);
        int value4 = item9.q();
        int value5 = (value4 + 1);
        item9.s(value5);
        item.z((e9.r) item2, value);
        boolean flag3 = item.x((e9.r) item2);
        if (!flag3) {
            return;
        }
        item.t();
    }
}
