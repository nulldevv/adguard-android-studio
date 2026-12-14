package m9;

/** Evaluator.java */
public final class d$v extends m9.d {
    public d$v() {
        super();
    }

    public boolean a(l9.h item, l9.h item2) {
        l9.h item3 = item2.y0();
        if (item3 == null) {
            return false;
        }
        boolean flag = item3 instanceof l9.f;
        if (flag) {
            return false;
        }
        int value = item2.h0();
        if (value != 0) {
            return false;
        }
        return true;
    }

    public String toString() {
        return ":first-child";
    }
}
