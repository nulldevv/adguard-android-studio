package x8;

/** PXRecord.java */
public class p0 extends x8.v0 {
    public int m;
    public x8.j0 n;
    public x8.j0 o;

    public p0() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        x8.j0 item3 = this.n;
        item3.A(item, (x8.n) null, flag);
        x8.j0 item4 = this.o;
        item4.A(item, (x8.n) null, flag);
    }

    public x8.v0 p() {
        x8.p0 item = new x8.p0();
        return item;
    }

    public void y(x8.s item) {
        int value = item.h();
        this.m = value;
        x8.j0 item2 = new x8.j0(item);
        this.n = item2;
        x8.j0 item3 = new x8.j0(item);
        this.o = item3;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        stringBuffer.append(value);
        stringBuffer.append(" ");
        x8.j0 item = this.n;
        stringBuffer.append((Object) item);
        stringBuffer.append(" ");
        x8.j0 item2 = this.o;
        stringBuffer.append((Object) item2);
        return stringBuffer.toString();
    }
}
