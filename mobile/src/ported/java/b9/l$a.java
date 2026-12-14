package b9;

/** IndentedCodeBlockParser.java */
public class l$a extends g9.b {
    public l$a() {
        super();
    }

    public g9.f a(g9.h item, g9.g item2) {
        int value = item.b();
        int value2 = d9.d.a;
        if (value < value2) {
            return g9.f.c();
        }
        boolean flag = item.a();
        if (flag) {
            return g9.f.c();
        }
        g9.d item3 = item.e();
        e9.a item4 = item3.g();
        boolean flag2 = item4 instanceof e9.t;
        if (flag2) {
            return g9.f.c();
        }
        b9.l item5 = new b9.l();
        g9.d[] array = new g9.d[1];
        array[0] = item5;
        g9.f item6 = g9.f.d(array);
        int value3 = item.g();
        int value4 = d9.d.a;
        int value5 = (value3 + value4);
        return item6.a(value5);
    }
}
