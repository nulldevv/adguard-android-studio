package S5;

/** AnimatableSplitDimensionPathValue.java */
public class i implements S5.m {
    public final S5.b a;
    public final S5.b b;

    public i(S5.b item, S5.b item2) {
        this.a = item;
        this.b = item2;
    }

    public boolean l() {
        S5.b item = this.a;
        boolean flag = item.l();
        if (!flag) {
            return false;
        }
        S5.b item2 = this.b;
        boolean flag2 = item2.l();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public P5.a m() {
        S5.b item = this.a;
        P5.a item2 = item.m();
        S5.b item3 = this.b;
        P5.a item4 = item3.m();
        P5.n item5 = new P5.n(item2, item4);
        return item5;
    }

    public java.util.List n() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
        throw unsupportedOperationException;
    }
}
