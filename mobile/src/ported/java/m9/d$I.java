package m9;

/** Evaluator.java */
public final class d$I extends m9.d {
    public java.util.regex.Pattern a;

    public d$I(java.util.regex.Pattern pattern) {
        super();
        this.a = pattern;
    }

    public boolean a(l9.h item, l9.h item2) {
        java.util.regex.Pattern pattern = this.a;
        String text = item2.w0();
        java.util.regex.Matcher matcher = pattern.matcher((CharSequence) text);
        return matcher.find();
    }

    public String toString() {
        java.util.regex.Pattern pattern = this.a;
        Object[] array = new Object[] {pattern};
        return String.format(":matchesOwn(%s)", array);
    }
}
