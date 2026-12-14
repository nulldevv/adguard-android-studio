package O4;

/** AnimatablePathValue.java */
public class e implements O4.m {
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
        V4.a item = (V4.a) object;
        boolean flag = item.h();
        if (!flag) {
            return false;
        }
        return true;
    }

    public L4.a m() {
        java.util.List list = this.a;
        Object object = list.get(0);
        V4.a item = (V4.a) object;
        boolean flag = item.h();
        if (!flag) {
            java.util.List list2 = this.a;
            L4.j item2 = new L4.j(list2);
            return item2;
        }
        java.util.List list3 = this.a;
        L4.k item3 = new L4.k(list3);
        return item3;
    }

    public java.util.List n() {
        return this.a;
    }
}
