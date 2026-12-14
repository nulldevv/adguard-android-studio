package x8;

/** NSAPRecord.java */
public class a0 extends x8.v0 {
    public byte[] m;

    public a0() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        byte[] array = this.m;
        item.f(array);
    }

    public x8.v0 p() {
        x8.a0 item = new x8.a0();
        return item;
    }

    public void y(x8.s item) {
        byte[] array = item.e();
        this.m = array;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("0x");
        byte[] array = this.m;
        String text = z8.a.a(array);
        stringBuffer.append(text);
        return stringBuffer.toString();
    }
}
