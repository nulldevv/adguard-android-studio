package m9;

/** Evaluator.java */
public final class d$k extends m9.d {
    public String a;

    public d$k(String text) {
        super();
        this.a = text;
    }

    public boolean a(l9.h item, l9.h item2) {
        String text = this.a;
        return item2.m0(text);
    }

    public String toString() {
        String text = this.a;
        Object[] array = new Object[] {text};
        return String.format(".%s", array);
    }
}
