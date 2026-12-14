package m9;

/** Evaluator.java */
public final class d$i extends m9.d$c {
    public d$i(String text, String text2) {
        super(text, text2);
    }

    public boolean a(l9.h item, l9.h item2) {
        String text = this.b;
        String text2 = this.a;
        String text3 = ((l9.m) item2).c(text2);
        boolean flag = text.equalsIgnoreCase(text3);
        return (flag ^ true);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        Object[] array = new Object[] {text, text2};
        return String.format("[%s!=%s]", array);
    }
}
