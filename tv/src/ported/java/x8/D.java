package x8;

/** HINFORecord.java */
public class D extends x8.v0 {
    public byte[] m;
    public byte[] n;

    public D() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        byte[] array = this.m;
        item.h(array);
        byte[] array2 = this.n;
        item.h(array2);
    }

    public x8.v0 p() {
        x8.D item = new x8.D();
        return item;
    }

    public void y(x8.s item) {
        byte[] array = item.g();
        this.m = array;
        byte[] array2 = item.g();
        this.n = array2;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        byte[] array = this.m;
        String text = x8.v0.d(array, true);
        stringBuffer.append(text);
        stringBuffer.append(" ");
        byte[] array2 = this.n;
        String text2 = x8.v0.d(array2, true);
        stringBuffer.append(text2);
        return stringBuffer.toString();
    }
}
