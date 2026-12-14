package u9;

/** NSECRecord.java */
public class e0 extends u9.v0 {
    public u9.j0 m;
    public u9.Y0 n;

    public e0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        u9.j0 item3 = this.m;
        item3.A(item, (u9.n) null, false);
        u9.Y0 item4 = this.n;
        item4.c(item);
    }

    public u9.v0 o() {
        u9.e0 item = new u9.e0();
        return item;
    }

    public void y(u9.s item) {
        u9.j0 item2 = new u9.j0(item);
        this.m = item2;
        u9.Y0 item3 = new u9.Y0(item);
        this.n = item3;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        u9.j0 item = this.m;
        stringBuffer.append((Object) item);
        u9.Y0 item2 = this.n;
        boolean flag = item2.a();
        if (flag) {
            return stringBuffer.toString();
        }
        stringBuffer.append((char) 32);
        u9.Y0 item3 = this.n;
        String text = item3.toString();
        stringBuffer.append(text);
        return stringBuffer.toString();
    }
}
