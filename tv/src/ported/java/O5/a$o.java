package O5;

/** CorePlugin.java */
public class a$o implements N5.l$c {
    public a$o() {}

    public void a(N5.l item, m8.r item2) {
        m8.q item3 = (m8.q) item2;
        this.b(item, item3);
    }

    public void b(N5.l item, m8.q item2) {
        int value = item.length();
        item.g((m8.r) item2);
        m8.a item3 = ((m8.a) item2).m();
        boolean flag = item3 instanceof m8.s;
        if (!flag) {
            N5.o item4 = O5.b.a;
            N5.q item5 = item.D();
            O5.b$a item6 = O5.b$a.BULLET;
            item4.d(item5, (Object) item6);
            N5.o item7 = O5.b.b;
            N5.q item8 = item.D();
            int value2 = O5.a.k((m8.r) item2);
            Integer integer = Integer.valueOf(value2);
            item7.d(item8, (Object) integer);
            item.C((m8.r) item2, value);
            boolean flag2 = item.m((m8.r) item2);
            if (!flag2) {
                return;
            }
            item.v();
            return;
        }
        m8.s item9 = (m8.s) item3;
        int value3 = item9.q();
        N5.o item10 = O5.b.a;
        N5.q item11 = item.D();
        O5.b$a item12 = O5.b$a.ORDERED;
        item10.d(item11, (Object) item12);
        N5.o item13 = O5.b.c;
        N5.q item14 = item.D();
        Integer integer2 = Integer.valueOf(value3);
        item13.d(item14, (Object) integer2);
        int value4 = item9.q();
        int value5 = (value4 + 1);
        item9.s(value5);
        item.C((m8.r) item2, value);
        boolean flag3 = item.m((m8.r) item2);
        if (!flag3) {
            return;
        }
        item.v();
    }
}
