package u9;

/** TLSARecord.java */
public class Q0 extends u9.v0 {
    public int m;
    public int n;
    public int o;
    public byte[] p;

    public Q0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        int value = this.m;
        item.l(value);
        int value2 = this.n;
        item.l(value2);
        int value3 = this.o;
        item.l(value3);
        byte[] array = this.p;
        item.f(array);
    }

    public u9.v0 o() {
        u9.Q0 item = new u9.Q0();
        return item;
    }

    public void y(u9.s item) {
        int value = item.j();
        this.m = value;
        int value2 = item.j();
        this.n = value2;
        int value3 = item.j();
        this.o = value3;
        byte[] array = item.e();
        this.p = array;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        stringBuffer.append(value);
        stringBuffer.append(" ");
        int value2 = this.n;
        stringBuffer.append(value2);
        stringBuffer.append(" ");
        int value3 = this.o;
        stringBuffer.append(value3);
        stringBuffer.append(" ");
        byte[] array = this.p;
        String text = w9.a.a(array);
        stringBuffer.append(text);
        return stringBuffer.toString();
    }
}
