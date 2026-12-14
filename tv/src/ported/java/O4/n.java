package O4;

/** BaseAnimatableValue.java */
public abstract class n implements O4.m {
    public final java.util.List a;

    public n(java.util.List list) {
        this.a = list;
    }

    public boolean l() {
        java.util.List list = this.a;
        boolean flag = list.isEmpty();
        if (flag) {
            return true;
        }
        java.util.List list2 = this.a;
        int value = list2.size();
        if (value != 1) {
            return false;
        }
        java.util.List list3 = this.a;
        Object object = list3.get(0);
        V4.a item = (V4.a) object;
        boolean flag2 = item.h();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public java.util.List n() {
        return this.a;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        java.util.List list = this.a;
        boolean flag = list.isEmpty();
        if (flag) {
            return stringBuilder.toString();
        }
        stringBuilder.append("values=");
        java.util.List list2 = this.a;
        Object[] array = list2.toArray();
        String text = java.util.Arrays.toString(array);
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
