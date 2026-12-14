package u9;

/** DHCIDRecord.java */
public class p extends u9.v0 {
    public byte[] m;

    public p() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        byte[] array = this.m;
        item.f(array);
    }

    public u9.v0 o() {
        u9.p item = new u9.p();
        return item;
    }

    public void y(u9.s item) {
        byte[] array = item.e();
        this.m = array;
    }

    public String z() {
        byte[] array = this.m;
        return w9.c.b(array);
    }
}
