package u9;

/** MINFORecord.java */
public class U extends u9.v0 {
    public u9.j0 m;
    public u9.j0 n;

    public U() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        u9.j0 item3 = this.m;
        item3.A(item, (u9.n) null, flag);
        u9.j0 item4 = this.n;
        item4.A(item, (u9.n) null, flag);
    }

    public u9.v0 o() {
        u9.U item = new u9.U();
        return item;
    }

    public void y(u9.s item) {
        u9.j0 item2 = new u9.j0(item);
        this.m = item2;
        u9.j0 item3 = new u9.j0(item);
        this.n = item3;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        u9.j0 item = this.m;
        stringBuffer.append((Object) item);
        stringBuffer.append(" ");
        u9.j0 item2 = this.n;
        stringBuffer.append((Object) item2);
        return stringBuffer.toString();
    }
}
