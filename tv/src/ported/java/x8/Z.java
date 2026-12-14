package x8;

/** NAPTRRecord.java */
public class Z extends x8.v0 {
    public int m;
    public int n;
    public byte[] o;
    public byte[] p;
    public byte[] q;
    public x8.j0 r;

    public Z() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        int value2 = this.n;
        item.i(value2);
        byte[] array = this.o;
        item.h(array);
        byte[] array2 = this.p;
        item.h(array2);
        byte[] array3 = this.q;
        item.h(array3);
        x8.j0 item3 = this.r;
        item3.A(item, (x8.n) null, flag);
    }

    public x8.j0 k() {
        return this.r;
    }

    public x8.v0 p() {
        x8.Z item = new x8.Z();
        return item;
    }

    public void y(x8.s item) {
        int value = item.h();
        this.m = value;
        int value2 = item.h();
        this.n = value2;
        byte[] array = item.g();
        this.o = array;
        byte[] array2 = item.g();
        this.p = array2;
        byte[] array3 = item.g();
        this.q = array3;
        x8.j0 item2 = new x8.j0(item);
        this.r = item2;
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
        String text = x8.v0.d(array, true);
        stringBuffer.append(text);
        stringBuffer.append(" ");
        byte[] array2 = this.p;
        String text2 = x8.v0.d(array2, true);
        stringBuffer.append(text2);
        stringBuffer.append(" ");
        byte[] array3 = this.q;
        String text3 = x8.v0.d(array3, true);
        stringBuffer.append(text3);
        stringBuffer.append(" ");
        x8.j0 item = this.r;
        stringBuffer.append((Object) item);
        return stringBuffer.toString();
    }
}
