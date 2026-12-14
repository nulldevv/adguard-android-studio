package u9;

/** SRVRecord.java */
public class G0 extends u9.v0 {
    public int m;
    public int n;
    public int o;
    public u9.j0 p;

    public G0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        int value2 = this.n;
        item.i(value2);
        int value3 = this.o;
        item.i(value3);
        u9.j0 item3 = this.p;
        item3.A(item, (u9.n) null, flag);
    }

    public u9.j0 k() {
        return this.p;
    }

    public u9.v0 o() {
        u9.G0 item = new u9.G0();
        return item;
    }

    public void y(u9.s item) {
        int value = item.h();
        this.m = value;
        int value2 = item.h();
        this.n = value2;
        int value3 = item.h();
        this.o = value3;
        u9.j0 item2 = new u9.j0(item);
        this.p = item2;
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
        StringBuffer stringBuffer4 = new StringBuffer();
        int value3 = this.o;
        stringBuffer4.append(value3);
        stringBuffer4.append(" ");
        String text3 = stringBuffer4.toString();
        stringBuffer.append(text3);
        u9.j0 item = this.p;
        stringBuffer.append((Object) item);
        return stringBuffer.toString();
    }
}
