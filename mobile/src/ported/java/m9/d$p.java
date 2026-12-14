package m9;

/** Evaluator.java */
public final class d$p extends m9.d {
    public String a;

    public d$p(String text) {
        super();
        this.a = text;
    }

    public boolean a(l9.h item, l9.h item2) {
        String text = this.a;
        String text2 = item2.q0();
        return text.equals((Object) text2);
    }

    public String toString() {
        String text = this.a;
        Object[] array = new Object[] {text};
        return String.format("#%s", array);
    }
}
