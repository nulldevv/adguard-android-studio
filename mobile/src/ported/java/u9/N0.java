package u9;

/** SingleNameBase.java */
public abstract class N0 extends u9.v0 {
    public u9.j0 m;

    public N0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        u9.j0 item3 = this.m;
        item3.A(item, (u9.n) null, flag);
    }

    public u9.j0 I() {
        return this.m;
    }

    public void y(u9.s item) {
        u9.j0 item2 = new u9.j0(item);
        this.m = item2;
    }

    public String z() {
        u9.j0 item = this.m;
        return item.toString();
    }
}
