package u9;

/** PXRecord.java */
public class p0 extends u9.v0 {
    public int m;
    public u9.j0 n;
    public u9.j0 o;

    public p0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        u9.j0 item3 = this.n;
        item3.A(item, (u9.n) null, flag);
        u9.j0 item4 = this.o;
        item4.A(item, (u9.n) null, flag);
    }

    public u9.v0 o() {
        u9.p0 item = new u9.p0();
        return item;
    }

    public void y(u9.s item) {
        int value = item.h();
        this.m = value;
        u9.j0 item2 = new u9.j0(item);
        this.n = item2;
        u9.j0 item3 = new u9.j0(item);
        this.o = item3;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        stringBuffer.append(value);
        stringBuffer.append(" ");
        u9.j0 item = this.n;
        stringBuffer.append((Object) item);
        stringBuffer.append(" ");
        u9.j0 item2 = this.o;
        stringBuffer.append((Object) item2);
        return stringBuffer.toString();
    }
}
