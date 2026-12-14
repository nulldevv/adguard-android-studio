package x8;

/** U16NameBase.java */
public abstract class Z0 extends x8.v0 {
    public int m;
    public x8.j0 n;

    public Z0() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        x8.j0 item3 = this.n;
        item3.A(item, (x8.n) null, flag);
    }

    public x8.j0 I() {
        return this.n;
    }

    public void y(x8.s item) {
        int value = item.h();
        this.m = value;
        x8.j0 item2 = new x8.j0(item);
        this.n = item2;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        stringBuffer.append(value);
        stringBuffer.append(" ");
        x8.j0 item = this.n;
        stringBuffer.append((Object) item);
        return stringBuffer.toString();
    }
}
