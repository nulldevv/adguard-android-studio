package x5;

/** PDF417HighLevelEncoder.java */
public final class g$b implements r5.e {
    public String a;

    public g$b(String text) {
        this.a = text;
    }

    public g$b(String text, x5.g$a item) {
        this(text);
    }

    public int a(int value) {
        return -1;
    }

    public boolean b(int value) {
        return false;
    }

    public char charAt(int value) {
        String text = this.a;
        return text.charAt(value);
    }

    public int length() {
        String text = this.a;
        return text.length();
    }

    public CharSequence subSequence(int value, int value2) {
        String text = this.a;
        return text.subSequence(value, value2);
    }

    public String toString() {
        return this.a;
    }
}
