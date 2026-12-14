package u9;

/** SIGBase.java */
public abstract class C0 extends u9.v0 {
    public int m;
    public int n;
    public int o;
    public long p;
    public java.util.Date q;
    public java.util.Date r;
    public int s;
    public u9.j0 t;
    public byte[] u;

    public C0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        int value2 = this.n;
        item.l(value2);
        int value3 = this.o;
        item.l(value3);
        long value4 = this.p;
        item.k(value4);
        java.util.Date date = this.q;
        long value5 = date.getTime();
        long value6 = (value5 / 1000L);
        item.k(value6);
        java.util.Date date2 = this.r;
        long value7 = date2.getTime();
        long value8 = (value7 / 1000L);
        item.k(value8);
        int value9 = this.s;
        item.i(value9);
        u9.j0 item3 = this.t;
        item3.A(item, (u9.n) null, flag);
        byte[] array = this.u;
        item.f(array);
    }

    public int I() {
        return this.m;
    }

    public void y(u9.s item) {
        int value = item.h();
        this.m = value;
        int value2 = item.j();
        this.n = value2;
        int value3 = item.j();
        this.o = value3;
        long value4 = item.i();
        this.p = value4;
        long value5 = item.i();
        long value6 = (value5 * 1000L);
        java.util.Date date = new java.util.Date(value6);
        this.q = date;
        long value7 = item.i();
        long value8 = (value7 * 1000L);
        java.util.Date date2 = new java.util.Date(value8);
        this.r = date2;
        int value9 = item.h();
        this.s = value9;
        u9.j0 item2 = new u9.j0(item);
        this.t = item2;
        byte[] array = item.e();
        this.u = array;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        String text = u9.X0.d(value);
        stringBuffer.append(text);
        stringBuffer.append(" ");
        int value2 = this.n;
        stringBuffer.append(value2);
        stringBuffer.append(" ");
        int value3 = this.o;
        stringBuffer.append(value3);
        stringBuffer.append(" ");
        long value4 = this.p;
        stringBuffer.append(value4);
        stringBuffer.append(" ");
        boolean flag = u9.n0.a("multiline");
        if (!flag) {
            java.util.Date date = this.q;
            String text2 = u9.A.a(date);
            stringBuffer.append(text2);
            stringBuffer.append(" ");
            java.util.Date date2 = this.r;
            String text3 = u9.A.a(date2);
            stringBuffer.append(text3);
            stringBuffer.append(" ");
            int value5 = this.s;
            stringBuffer.append(value5);
            stringBuffer.append(" ");
            u9.j0 item = this.t;
            stringBuffer.append((Object) item);
            boolean flag2 = u9.n0.a("multiline");
            if (!flag2) {
                stringBuffer.append(" ");
                byte[] array = this.u;
                String text4 = w9.c.b(array);
                stringBuffer.append(text4);
                return stringBuffer.toString();
            }
            stringBuffer.append("\n");
            byte[] array2 = this.u;
            String text5 = w9.c.a(array2, 64, "\t", true);
            stringBuffer.append(text5);
            return stringBuffer.toString();
        }
        stringBuffer.append("(\n\t");
        java.util.Date date3 = this.q;
        String text6 = u9.A.a(date3);
        stringBuffer.append(text6);
        stringBuffer.append(" ");
        java.util.Date date4 = this.r;
        String text7 = u9.A.a(date4);
        stringBuffer.append(text7);
        stringBuffer.append(" ");
        int value6 = this.s;
        stringBuffer.append(value6);
        stringBuffer.append(" ");
        u9.j0 item2 = this.t;
        stringBuffer.append((Object) item2);
        boolean flag3 = u9.n0.a("multiline");
        if (!flag3) {
            stringBuffer.append(" ");
            byte[] array3 = this.u;
            String text8 = w9.c.b(array3);
            stringBuffer.append(text8);
            return stringBuffer.toString();
        }
        stringBuffer.append("\n");
        byte[] array4 = this.u;
        String text9 = w9.c.a(array4, 64, "\t", true);
        stringBuffer.append(text9);
        return stringBuffer.toString();
    }
}
