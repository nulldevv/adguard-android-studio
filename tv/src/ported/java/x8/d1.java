package x8;

/** URIRecord.java */
public class d1 extends x8.v0 {
    public int m;
    public int n;
    public byte[] o;

    public d1() {
        super();
        byte[] array = new byte[0];
        this.o = array;
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        int value2 = this.n;
        item.i(value2);
        byte[] array = this.o;
        item.h(array);
    }

    public x8.v0 p() {
        x8.d1 item = new x8.d1();
        return item;
    }

    public void y(x8.s item) {
        int value = item.h();
        this.m = value;
        int value2 = item.h();
        this.n = value2;
        byte[] array = item.g();
        this.o = array;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        int value = this.m;
        stringBuffer2.append(value);
        stringBuffer2.append(" ");
        String text = stringBuffer2.toString();
        stringBuffer.append(text);
        StringBuffer stringBuffer3 = new StringBuffer();
        int value2 = this.n;
        stringBuffer3.append(value2);
        stringBuffer3.append(" ");
        String text2 = stringBuffer3.toString();
        stringBuffer.append(text2);
        byte[] array = this.o;
        String text3 = x8.v0.d(array, true);
        stringBuffer.append(text3);
        return stringBuffer.toString();
    }
}
