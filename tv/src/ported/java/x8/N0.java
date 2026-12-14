package x8;

/** SingleNameBase.java */
public abstract class N0 extends x8.v0 {
    public x8.j0 m;

    public N0() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        x8.j0 item3 = this.m;
        item3.A(item, (x8.n) null, flag);
    }

    public x8.j0 I() {
        return this.m;
    }

    public void y(x8.s item) {
        x8.j0 item2 = new x8.j0(item);
        this.m = item2;
    }

    public String z() {
        x8.j0 item = this.m;
        return item.toString();
    }
}
