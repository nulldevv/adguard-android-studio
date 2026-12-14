package m9;

/** StructuralEvaluator.java */
public class j$b extends m9.j {
    public j$b(m9.d item) {
        super();
        this.a = item;
    }

    public boolean a(l9.h item, l9.h item2) {
        if (item != item2) {
            l9.h item3 = item2.y0();
            if (item3 == null) {
                return false;
            }
            m9.d item4 = this.a;
            boolean flag = item4.a(item, item3);
            if (!flag) {
                return false;
            }
            return true;
        }
        return false;
    }

    public String toString() {
        m9.d item = this.a;
        Object[] array = new Object[] {item};
        return String.format(":ImmediateParent%s", array);
    }
}
