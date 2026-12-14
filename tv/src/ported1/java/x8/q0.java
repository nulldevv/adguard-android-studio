package x8;

/** RPRecord.java */
public class q0 extends x8.v0 {
    public x8.j0 m;
    public x8.j0 n;

    public q0() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        x8.j0 item3 = this.m;
        item3.A(item, (x8.n) null, flag);
        x8.j0 item4 = this.n;
        item4.A(item, (x8.n) null, flag);
    }

    public x8.v0 p() {
        x8.q0 item = new x8.q0();
        return item;
    }

    public void y(x8.s item) {
        x8.j0 item2 = new x8.j0(item);
        this.m = item2;
        x8.j0 item3 = new x8.j0(item);
        this.n = item3;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        x8.j0 item = this.m;
        stringBuffer.append((Object) item);
        stringBuffer.append(" ");
        x8.j0 item2 = this.n;
        stringBuffer.append((Object) item2);
        return stringBuffer.toString();
    }
}
