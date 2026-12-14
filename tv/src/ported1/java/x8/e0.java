package x8;

/** NSECRecord.java */
public class e0 extends x8.v0 {
    public x8.j0 m;
    public x8.Y0 n;

    public e0() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        x8.j0 item3 = this.m;
        item3.A(item, (x8.n) null, false);
        x8.Y0 item4 = this.n;
        item4.c(item);
    }

    public x8.v0 p() {
        x8.e0 item = new x8.e0();
        return item;
    }

    public void y(x8.s item) {
        x8.j0 item2 = new x8.j0(item);
        this.m = item2;
        x8.Y0 item3 = new x8.Y0(item);
        this.n = item3;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        x8.j0 item = this.m;
        stringBuffer.append((Object) item);
        x8.Y0 item2 = this.n;
        boolean flag = item2.a();
        if (flag) {
            return stringBuffer.toString();
        }
        stringBuffer.append((char) 32);
        x8.Y0 item3 = this.n;
        String text = item3.toString();
        stringBuffer.append(text);
        return stringBuffer.toString();
    }
}
