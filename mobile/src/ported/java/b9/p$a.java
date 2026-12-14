package b9;

/** ListBlockParser.java */
public class p$a extends g9.b {
    public p$a() {
        super();
    }

    public g9.f a(g9.h item, g9.g item2) {
        g9.d item3 = item2.a();
        int value = item.b();
        int value2 = d9.d.a;
        if (value < value2) {
            int value3 = item.d();
            int value4 = item.g();
            int value5 = item.b();
            int value6 = (value4 + value5);
            CharSequence charSequence = item2.b();
            if (charSequence == null) {
                CharSequence charSequence2 = item.c();
                b9.p$b item4 = b9.p.i(charSequence2, value3, value6, false);
                if (item4 != null) {
                    int value7 = item4.b;
                    int value8 = item.g();
                    int value9 = (value7 - value8);
                    b9.q item5 = new b9.q(value9);
                    boolean flag = item3 instanceof b9.p;
                    if (!flag) {
                        e9.p item6 = item4.a;
                        b9.p item7 = new b9.p(item6);
                        e9.p item8 = item4.a;
                        item8.o(true);
                        g9.d[] array = new g9.d[2];
                        array[0] = item7;
                        array[1] = item5;
                        g9.f item9 = g9.f.d(array);
                        return item9.a(value7);
                    }
                    e9.a item10 = item3.g();
                    e9.p item11 = (e9.p) item10;
                    e9.p item12 = item4.a;
                    boolean flag2 = b9.p.j(item11, item12);
                    if (flag2) {
                        g9.d[] array2 = new g9.d[1];
                        array2[0] = item5;
                        g9.f item13 = g9.f.d(array2);
                        return item13.a(value7);
                    }
                    e9.p item14 = item4.a;
                    b9.p item15 = new b9.p(item14);
                    e9.p item16 = item4.a;
                    item16.o(true);
                    g9.d[] array3 = new g9.d[2];
                    array3[0] = item15;
                    array3[1] = item5;
                    g9.f item17 = g9.f.d(array3);
                    return item17.a(value7);
                }
                return g9.f.c();
            }
            CharSequence charSequence3 = item.c();
            b9.p$b item18 = b9.p.i(charSequence3, value3, value6, true);
            if (item18 != null) {
                int value10 = item18.b;
                int value11 = item.g();
                int value12 = (value10 - value11);
                b9.q item19 = new b9.q(value12);
                boolean flag3 = item3 instanceof b9.p;
                if (!flag3) {
                    e9.p item20 = item18.a;
                    b9.p item21 = new b9.p(item20);
                    e9.p item22 = item18.a;
                    item22.o(true);
                    g9.d[] array4 = new g9.d[2];
                    array4[0] = item21;
                    array4[1] = item19;
                    g9.f item23 = g9.f.d(array4);
                    return item23.a(value10);
                }
                e9.a item24 = item3.g();
                e9.p item25 = (e9.p) item24;
                e9.p item26 = item18.a;
                boolean flag4 = b9.p.j(item25, item26);
                if (flag4) {
                    g9.d[] array5 = new g9.d[1];
                    array5[0] = item19;
                    g9.f item27 = g9.f.d(array5);
                    return item27.a(value10);
                }
                e9.p item28 = item18.a;
                b9.p item29 = new b9.p(item28);
                e9.p item30 = item18.a;
                item30.o(true);
                g9.d[] array6 = new g9.d[2];
                array6[0] = item29;
                array6[1] = item19;
                g9.f item31 = g9.f.d(array6);
                return item31.a(value10);
            }
            return g9.f.c();
        }
        return g9.f.c();
    }
}
