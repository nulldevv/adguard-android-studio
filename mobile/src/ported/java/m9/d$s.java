package m9;

/** Evaluator.java */
public final class d$s extends m9.d$r {
    public d$s(int value) {
        super(value);
    }

    public boolean a(l9.h item, l9.h item2) {
        int value = item2.h0();
        int value2 = this.a;
        if (value <= value2) {
            return false;
        }
        return true;
    }

    public String toString() {
        int value = this.a;
        Integer integer = Integer.valueOf(value);
        Object[] array = new Object[] {integer};
        return String.format(":gt(%d)", array);
    }
}
