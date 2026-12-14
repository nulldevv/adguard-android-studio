package O4;

/** AnimatableSplitDimensionPathValue.java */
public class i implements O4.m {
    public final O4.b a;
    public final O4.b b;

    public i(O4.b item, O4.b item2) {
        this.a = item;
        this.b = item2;
    }

    public boolean l() {
        O4.b item = this.a;
        boolean flag = item.l();
        if (!flag) {
            return false;
        }
        O4.b item2 = this.b;
        boolean flag2 = item2.l();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public L4.a m() {
        O4.b item = this.a;
        L4.a item2 = item.m();
        O4.b item3 = this.b;
        L4.a item4 = item3.m();
        L4.n item5 = new L4.n(item2, item4);
        return item5;
    }

    public java.util.List n() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
        throw unsupportedOperationException;
    }
}
