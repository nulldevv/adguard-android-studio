package u9;

/** ISDNRecord.java */
public class G extends u9.v0 {
    public byte[] m;
    public byte[] n;

    public G() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        byte[] array = this.m;
        item.h(array);
        byte[] array2 = this.n;
        if (array2 == null) {
            return;
        }
        item.h(array2);
    }

    public u9.v0 o() {
        u9.G item = new u9.G();
        return item;
    }

    public void y(u9.s item) {
        byte[] array = item.g();
        this.m = array;
        int value = item.k();
        if (value <= 0) {
            return;
        }
        byte[] array2 = item.g();
        this.n = array2;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        byte[] array = this.m;
        String text = u9.v0.c(array, true);
        stringBuffer.append(text);
        byte[] array2 = this.n;
        if (array2 == null) {
            return stringBuffer.toString();
        }
        stringBuffer.append(" ");
        byte[] array3 = this.n;
        String text2 = u9.v0.c(array3, true);
        stringBuffer.append(text2);
        return stringBuffer.toString();
    }
}
