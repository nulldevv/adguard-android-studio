package m9;

/** Evaluator.java */
public final class d$F extends m9.d {
    public d$F() {
        super();
    }

    public boolean a(l9.h item, l9.h item2) {
        boolean flag = item instanceof l9.f;
        if (!flag) {
            if (item2 != item) {
                return false;
            }
            return true;
        }
        l9.h item3 = item.a0(0);
        if (item2 != item3) {
            return false;
        }
        return true;
    }

    public String toString() {
        return ":root";
    }
}
