package m9;

/** Evaluator.java */
public final class d$D extends m9.d {
    public d$D() {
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
        m9.c item4 = item2.G0();
        boolean flag2 = ((java.util.AbstractCollection) item4).isEmpty();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public String toString() {
        return ":only-child";
    }
}
