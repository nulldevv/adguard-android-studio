package x8;

/** NSEC3Record.java */
public class d0 extends x8.v0 {
    public static final z8.b s;
    public int m;
    public int n;
    public int o;
    public byte[] p;
    public byte[] q;
    public x8.Y0 r;

    static {
        z8.b item = new z8.b("0123456789ABCDEFGHIJKLMNOPQRSTUV=", false, false);
        s = item;
    }

    public d0() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        int value = this.m;
        item.l(value);
        int value2 = this.n;
        item.l(value2);
        int value3 = this.o;
        item.i(value3);
        byte[] array = this.p;
        if (array == null) {
            item.l(0);
            byte[] array2 = this.q;
            int length = array2.length;
            item.l(length);
            byte[] array3 = this.q;
            item.f(array3);
            x8.Y0 item3 = this.r;
            item3.c(item);
            return;
        }
        int length2 = array.length;
        item.l(length2);
        byte[] array4 = this.p;
        item.f(array4);
        byte[] array5 = this.q;
        int length3 = array5.length;
        item.l(length3);
        byte[] array6 = this.q;
        item.f(array6);
        x8.Y0 item4 = this.r;
        item4.c(item);
    }

    public x8.v0 p() {
        x8.d0 item = new x8.d0();
        return item;
    }

    public void y(x8.s item) {
        int value = item.j();
        this.m = value;
        int value2 = item.j();
        this.n = value2;
        int value3 = item.h();
        this.o = value3;
        int value4 = item.j();
        if (value4 <= 0) {
            this.p = null;
            int value5 = item.j();
            byte[] array = item.f(value5);
            this.q = array;
            x8.Y0 item2 = new x8.Y0(item);
            this.r = item2;
            return;
        }
        byte[] array2 = item.f(value4);
        this.p = array2;
        int value6 = item.j();
        byte[] array3 = item.f(value6);
        this.q = array3;
        x8.Y0 item3 = new x8.Y0(item);
        this.r = item3;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        stringBuffer.append(value);
        stringBuffer.append((char) 32);
        int value2 = this.n;
        stringBuffer.append(value2);
        stringBuffer.append((char) 32);
        int value3 = this.o;
        stringBuffer.append(value3);
        stringBuffer.append((char) 32);
        byte[] array = this.p;
        if (array != null) {
            String text = z8.a.a(array);
            stringBuffer.append(text);
            stringBuffer.append((char) 32);
            z8.b item = x8.d0.s;
            byte[] array2 = this.q;
            String text2 = item.b(array2);
            stringBuffer.append(text2);
            x8.Y0 item2 = this.r;
            boolean flag = item2.a();
            if (flag) {
                return stringBuffer.toString();
            }
            stringBuffer.append((char) 32);
            x8.Y0 item3 = this.r;
            String text3 = item3.toString();
            stringBuffer.append(text3);
            return stringBuffer.toString();
        }
        stringBuffer.append((char) 45);
        stringBuffer.append((char) 32);
        z8.b item4 = x8.d0.s;
        byte[] array3 = this.q;
        String text4 = item4.b(array3);
        stringBuffer.append(text4);
        x8.Y0 item5 = this.r;
        boolean flag2 = item5.a();
        if (flag2) {
            return stringBuffer.toString();
        }
        stringBuffer.append((char) 32);
        x8.Y0 item6 = this.r;
        String text5 = item6.toString();
        stringBuffer.append(text5);
        return stringBuffer.toString();
    }
}
