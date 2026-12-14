package j8;

/** IndentedCodeBlockParser.java */
public class l$a extends o8.b {
    public l$a() {
        super();
    }

    public o8.f a(o8.h item, o8.g item2) {
        int value = item.b();
        int value2 = l8.d.a;
        if (value < value2) {
            return o8.f.c();
        }
        boolean flag = item.a();
        if (flag) {
            return o8.f.c();
        }
        o8.d item3 = item.e();
        m8.a item4 = item3.g();
        boolean flag2 = item4 instanceof m8.t;
        if (flag2) {
            return o8.f.c();
        }
        j8.l item5 = new j8.l();
        o8.d[] array = new o8.d[1];
        array[0] = item5;
        o8.f item6 = o8.f.d(array);
        int value3 = item.g();
        int value4 = l8.d.a;
        int value5 = (value3 + value4);
        return item6.a(value5);
    }
}
