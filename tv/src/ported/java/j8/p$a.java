package j8;

/** ListBlockParser.java */
public class p$a extends o8.b {
    public p$a() {
        super();
    }

    public o8.f a(o8.h item, o8.g item2) {
        o8.d item3 = item2.a();
        int value = item.b();
        int value2 = l8.d.a;
        if (value < value2) {
            int value3 = item.d();
            int value4 = item.g();
            int value5 = item.b();
            int value6 = (value4 + value5);
            CharSequence charSequence = item2.b();
            if (charSequence == null) {
                CharSequence charSequence2 = item.c();
                j8.p$b item4 = j8.p.i(charSequence2, value3, value6, false);
                if (item4 != null) {
                    int value7 = item4.b;
                    int value8 = item.g();
                    int value9 = (value7 - value8);
                    j8.q item5 = new j8.q(value9);
                    boolean flag = item3 instanceof j8.p;
                    if (!flag) {
                        m8.p item6 = item4.a;
                        j8.p item7 = new j8.p(item6);
                        m8.p item8 = item4.a;
                        item8.o(true);
                        o8.d[] array = new o8.d[2];
                        array[0] = item7;
                        array[1] = item5;
                        o8.f item9 = o8.f.d(array);
                        return item9.a(value7);
                    }
                    m8.a item10 = item3.g();
                    m8.p item11 = (m8.p) item10;
                    m8.p item12 = item4.a;
                    boolean flag2 = j8.p.j(item11, item12);
                    if (flag2) {
                        o8.d[] array2 = new o8.d[1];
                        array2[0] = item5;
                        o8.f item13 = o8.f.d(array2);
                        return item13.a(value7);
                    }
                    m8.p item14 = item4.a;
                    j8.p item15 = new j8.p(item14);
                    m8.p item16 = item4.a;
                    item16.o(true);
                    o8.d[] array3 = new o8.d[2];
                    array3[0] = item15;
                    array3[1] = item5;
                    o8.f item17 = o8.f.d(array3);
                    return item17.a(value7);
                }
                return o8.f.c();
            }
            CharSequence charSequence3 = item.c();
            j8.p$b item18 = j8.p.i(charSequence3, value3, value6, true);
            if (item18 != null) {
                int value10 = item18.b;
                int value11 = item.g();
                int value12 = (value10 - value11);
                j8.q item19 = new j8.q(value12);
                boolean flag3 = item3 instanceof j8.p;
                if (!flag3) {
                    m8.p item20 = item18.a;
                    j8.p item21 = new j8.p(item20);
                    m8.p item22 = item18.a;
                    item22.o(true);
                    o8.d[] array4 = new o8.d[2];
                    array4[0] = item21;
                    array4[1] = item19;
                    o8.f item23 = o8.f.d(array4);
                    return item23.a(value10);
                }
                m8.a item24 = item3.g();
                m8.p item25 = (m8.p) item24;
                m8.p item26 = item18.a;
                boolean flag4 = j8.p.j(item25, item26);
                if (flag4) {
                    o8.d[] array5 = new o8.d[1];
                    array5[0] = item19;
                    o8.f item27 = o8.f.d(array5);
                    return item27.a(value10);
                }
                m8.p item28 = item18.a;
                j8.p item29 = new j8.p(item28);
                m8.p item30 = item18.a;
                item30.o(true);
                o8.d[] array6 = new o8.d[2];
                array6[0] = item29;
                array6[1] = item19;
                o8.f item31 = o8.f.d(array6);
                return item31.a(value10);
            }
            return o8.f.c();
        }
        return o8.f.c();
    }
}
