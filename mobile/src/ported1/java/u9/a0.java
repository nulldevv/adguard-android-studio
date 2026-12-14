package u9;

/** NSAPRecord.java */
public class a0 extends u9.v0 {
    public byte[] m;

    public a0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        byte[] array = this.m;
        item.f(array);
    }

    public u9.v0 o() {
        u9.a0 item = new u9.a0();
        return item;
    }

    public void y(u9.s item) {
        byte[] array = item.e();
        this.m = array;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("0x");
        byte[] array = this.m;
        String text = w9.a.a(array);
        stringBuffer.append(text);
        return stringBuffer.toString();
    }
}
