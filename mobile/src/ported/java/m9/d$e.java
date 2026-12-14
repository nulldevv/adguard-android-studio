package m9;

/** Evaluator.java */
public final class d$e extends m9.d$c {
    public d$e(String text, String text2) {
        super(text, text2);
    }

    public boolean a(l9.h item, l9.h item2) {
        String text = this.a;
        boolean flag = ((l9.m) item2).p(text);
        if (!flag) {
            return false;
        }
        String text2 = this.b;
        String text3 = this.a;
        String text4 = ((l9.m) item2).c(text3);
        String text5 = text4.trim();
        boolean flag2 = text2.equalsIgnoreCase(text5);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        Object[] array = new Object[] {text, text2};
        return String.format("[%s=%s]", array);
    }
}
