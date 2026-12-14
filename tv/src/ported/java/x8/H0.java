package x8;

/** SSHFPRecord.java */
public class H0 extends x8.v0 {
    public int m;
    public int n;
    public byte[] o;

    public H0() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        int value = this.m;
        item.l(value);
        int value2 = this.n;
        item.l(value2);
        byte[] array = this.o;
        item.f(array);
    }

    public x8.v0 p() {
        x8.H0 item = new x8.H0();
        return item;
    }

    public void y(x8.s item) {
        int value = item.j();
        this.m = value;
        int value2 = item.j();
        this.n = value2;
        byte[] array = item.e();
        this.o = array;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        stringBuffer.append(value);
        stringBuffer.append(" ");
        int value2 = this.n;
        stringBuffer.append(value2);
        stringBuffer.append(" ");
        byte[] array = this.o;
        String text = z8.a.a(array);
        stringBuffer.append(text);
        return stringBuffer.toString();
    }
}
