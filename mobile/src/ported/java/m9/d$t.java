package m9;

/** Evaluator.java */
public final class d$t extends m9.d$r {
    public d$t(int value) {
        super(value);
    }

    public boolean a(l9.h item, l9.h item2) {
        if (item == item2) {
            return false;
        }
        int value = item2.h0();
        int value2 = this.a;
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public String toString() {
        int value = this.a;
        Integer integer = Integer.valueOf(value);
        Object[] array = new Object[] {integer};
        return String.format(":lt(%d)", array);
    }
}
