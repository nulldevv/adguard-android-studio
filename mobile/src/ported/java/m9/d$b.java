package m9;

/** Evaluator.java */
public final class d$b extends m9.d {
    public String a;

    public d$b(String text) {
        super();
        this.a = text;
    }

    public boolean a(l9.h item, l9.h item2) {
        String text = this.a;
        return ((l9.m) item2).p(text);
    }

    public String toString() {
        String text = this.a;
        Object[] array = new Object[] {text};
        return String.format("[%s]", array);
    }
}
