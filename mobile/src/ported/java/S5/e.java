package S5;

/** AnimatablePathValue.java */
public class e implements S5.m {
    public final java.util.List a;

    public e(java.util.List list) {
        this.a = list;
    }

    public boolean l() {
        java.util.List list = this.a;
        int value = list.size();
        if (value != 1) {
            return false;
        }
        java.util.List list2 = this.a;
        Object object = list2.get(0);
        Z5.a item = (Z5.a) object;
        boolean flag = item.h();
        if (!flag) {
            return false;
        }
        return true;
    }

    public P5.a m() {
        java.util.List list = this.a;
        Object object = list.get(0);
        Z5.a item = (Z5.a) object;
        boolean flag = item.h();
        if (!flag) {
            java.util.List list2 = this.a;
            P5.j item2 = new P5.j(list2);
            return item2;
        }
        java.util.List list3 = this.a;
        P5.k item3 = new P5.k(list3);
        return item3;
    }

    public java.util.List n() {
        return this.a;
    }
}
