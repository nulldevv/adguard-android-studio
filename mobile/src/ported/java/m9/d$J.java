package m9;

/** Evaluator.java */
public final class d$J extends m9.d {
    public String a;

    public d$J(String text) {
        super();
        this.a = text;
    }

    public boolean a(l9.h item, l9.h item2) {
        String text = item2.v0();
        String text2 = this.a;
        return text.equals((Object) text2);
    }

    public String toString() {
        String text = this.a;
        Object[] array = new Object[] {text};
        return String.format("%s", array);
    }
}
