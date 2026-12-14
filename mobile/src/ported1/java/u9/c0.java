package u9;

/** NSEC3PARAMRecord.java */
public class c0 extends u9.v0 {
    public int m;
    public int n;
    public int o;
    public byte[] p;

    public c0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        int value = this.m;
        item.l(value);
        int value2 = this.n;
        item.l(value2);
        int value3 = this.o;
        item.i(value3);
        byte[] array = this.p;
        if (array == null) {
            item.l(0);
            return;
        }
        int length = array.length;
        item.l(length);
        byte[] array2 = this.p;
        item.f(array2);
    }

    public u9.v0 o() {
        u9.c0 item = new u9.c0();
        return item;
    }

    public void y(u9.s item) {
        int value = item.j();
        this.m = value;
        int value2 = item.j();
        this.n = value2;
        int value3 = item.h();
        this.o = value3;
        int value4 = item.j();
        if (value4 <= 0) {
            this.p = null;
            return;
        }
        byte[] array = item.f(value4);
        this.p = array;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        stringBuffer.append(value);
        stringBuffer.append((char) 32);
        int value2 = this.n;
        stringBuffer.append(value2);
        stringBuffer.append((char) 32);
        int value3 = this.o;
        stringBuffer.append(value3);
        stringBuffer.append((char) 32);
        byte[] array = this.p;
        if (array != null) {
            String text = w9.a.a(array);
            stringBuffer.append(text);
            return stringBuffer.toString();
        }
        stringBuffer.append((char) 45);
        return stringBuffer.toString();
    }
}
