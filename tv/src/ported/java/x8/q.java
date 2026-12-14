package x8;

/** DLVRecord.java */
public class q extends x8.v0 {
    public int m;
    public int n;
    public int o;
    public byte[] p;

    public q() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        int value2 = this.n;
        item.l(value2);
        int value3 = this.o;
        item.l(value3);
        byte[] array = this.p;
        if (array == null) {
            return;
        }
        item.f(array);
    }

    public x8.v0 p() {
        x8.q item = new x8.q();
        return item;
    }

    public void y(x8.s item) {
        int value = item.h();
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
        byte[] array = this.p;
        if (array == null) {
            return stringBuffer.toString();
        }
        stringBuffer.append(" ");
        byte[] array2 = this.p;
        String text = z8.a.a(array2);
        stringBuffer.append(text);
        return stringBuffer.toString();
    }
}
