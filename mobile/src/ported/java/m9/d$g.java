package m9;

/** Evaluator.java */
public final class d$g extends m9.d$c {
    public d$g(String text, String text2) {
        super(text, text2, false);
    }

    public boolean a(l9.h item, l9.h item2) {
        String text = this.a;
        boolean flag = ((l9.m) item2).p(text);
        if (!flag) {
            return false;
        }
        String text2 = this.a;
        String text3 = ((l9.m) item2).c(text2);
        String text4 = k9.b.a(text3);
        String text5 = this.b;
        boolean flag2 = text4.endsWith(text5);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        Object[] array = new Object[] {text, text2};
        return String.format("[%s$=%s]", array);
    }
}
