package u9;

/** X25Record.java */
public class g1 extends u9.v0 {
    public byte[] m;

    public g1() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        byte[] array = this.m;
        item.h(array);
    }

    public u9.v0 o() {
        u9.g1 item = new u9.g1();
        return item;
    }

    public void y(u9.s item) {
        byte[] array = item.g();
        this.m = array;
    }

    public String z() {
        byte[] array = this.m;
        return u9.v0.c(array, true);
    }
}
