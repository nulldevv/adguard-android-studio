package m9;

/** Evaluator.java */
public final class d$l extends m9.d {
    public String a;

    public d$l(String text) {
        super();
        String text2 = k9.b.a(text);
        this.a = text2;
    }

    public boolean a(l9.h item, l9.h item2) {
        String text = item2.e0();
        String text2 = k9.b.a(text);
        String text3 = this.a;
        return text2.contains((CharSequence) text3);
    }

    public String toString() {
        String text = this.a;
        Object[] array = new Object[] {text};
        return String.format(":containsData(%s)", array);
    }
}
