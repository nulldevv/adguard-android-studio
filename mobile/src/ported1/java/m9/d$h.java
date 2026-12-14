package m9;

/** Evaluator.java */
public final class d$h extends m9.d {
    public String a;
    public java.util.regex.Pattern b;

    public d$h(String text, java.util.regex.Pattern pattern) {
        super();
        String text2 = k9.b.b(text);
        this.a = text2;
        this.b = pattern;
    }

    public boolean a(l9.h item, l9.h item2) {
        String text = this.a;
        boolean flag = ((l9.m) item2).p(text);
        if (!flag) {
            return false;
        }
        java.util.regex.Pattern pattern = this.b;
        String text2 = this.a;
        String text3 = ((l9.m) item2).c(text2);
        java.util.regex.Matcher matcher = pattern.matcher((CharSequence) text3);
        boolean flag2 = matcher.find();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public String toString() {
        String text = this.a;
        java.util.regex.Pattern pattern = this.b;
        String text2 = pattern.toString();
        Object[] array = new Object[] {text, text2};
        return String.format("[%s~=%s]", array);
    }
}
