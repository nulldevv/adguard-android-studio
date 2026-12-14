package u9;

/** DLVRecord.java */
public class q extends u9.v0 {
    public int m;
    public int n;
    public int o;
    public byte[] p;

    public q() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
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

    public u9.v0 o() {
        u9.q item = new u9.q();
        return item;
    }

    public void y(u9.s item) {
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
        String text = w9.a.a(array2);
        stringBuffer.append(text);
        return stringBuffer.toString();
    }
}
