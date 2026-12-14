package x8;

/** X25Record.java */
public class g1 extends x8.v0 {
    public byte[] m;

    public g1() {
        super();
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        byte[] array = this.m;
        item.h(array);
    }

    public x8.v0 p() {
        x8.g1 item = new x8.g1();
        return item;
    }

    public void y(x8.s item) {
        byte[] array = item.g();
        this.m = array;
    }

    public String z() {
        byte[] array = this.m;
        return x8.v0.d(array, true);
    }
}
