package u9;

/** HINFORecord.java */
public class D extends u9.v0 {
    public byte[] m;
    public byte[] n;

    public D() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        byte[] array = this.m;
        item.h(array);
        byte[] array2 = this.n;
        item.h(array2);
    }

    public u9.v0 o() {
        u9.D item = new u9.D();
        return item;
    }

    public void y(u9.s item) {
        byte[] array = item.g();
        this.m = array;
        byte[] array2 = item.g();
        this.n = array2;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        byte[] array = this.m;
        String text = u9.v0.c(array, true);
        stringBuffer.append(text);
        stringBuffer.append(" ");
        byte[] array2 = this.n;
        String text2 = u9.v0.c(array2, true);
        stringBuffer.append(text2);
        return stringBuffer.toString();
    }
}
