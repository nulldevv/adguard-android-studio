package u9;

/** U16NameBase.java */
public abstract class Z0 extends u9.v0 {
    public int m;
    public u9.j0 n;

    public Z0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        u9.j0 item3 = this.n;
        item3.A(item, (u9.n) null, flag);
    }

    public u9.j0 I() {
        return this.n;
    }

    public void y(u9.s item) {
        int value = item.h();
        this.m = value;
        u9.j0 item2 = new u9.j0(item);
        this.n = item2;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        stringBuffer.append(value);
        stringBuffer.append(" ");
        u9.j0 item = this.n;
        stringBuffer.append((Object) item);
        return stringBuffer.toString();
    }
}
