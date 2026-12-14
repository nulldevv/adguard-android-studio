package x8;

/** ISDNRecord.java */
public class G extends x8.v0 {
    public byte[] m;
    public byte[] n;

    public G() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        byte[] array = this.m;
        item.h(array);
        byte[] array2 = this.n;
        if (array2 == null) {
            return;
        }
        item.h(array2);
    }

    public x8.v0 p() {
        x8.G item = new x8.G();
        return item;
    }

    public void y(x8.s item) {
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
        String text = x8.v0.d(array, true);
        stringBuffer.append(text);
        byte[] array2 = this.n;
        if (array2 == null) {
            return stringBuffer.toString();
        }
        stringBuffer.append(" ");
        byte[] array3 = this.n;
        String text2 = x8.v0.d(array3, true);
        stringBuffer.append(text2);
        return stringBuffer.toString();
    }
}
