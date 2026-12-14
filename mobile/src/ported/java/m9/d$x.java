package m9;

/** Evaluator.java */
public final class d$x extends m9.d {
    public d$x() {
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
        m9.c item4 = item3.c0();
        int value2 = ((java.util.AbstractCollection) item4).size();
        int value3 = (value2 - 1);
        if (value != value3) {
            return false;
        }
        return true;
    }

    public String toString() {
        return ":last-child";
    }
}
