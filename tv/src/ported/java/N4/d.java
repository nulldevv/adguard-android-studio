package N4;

/** FontCharacter.java */
public class d {
    public final java.util.List a;
    public final char b;
    public final double c;
    public final double d;
    public final String e;
    public final String f;

    public d(java.util.List list, char value, double value2, double value3, String text, String text2) {
        this.a = list;
        this.b = value;
        this.c = value2;
        this.d = value3;
        this.e = text;
        this.f = text2;
    }

    public static int c(char value, String text, String text2) {
        int value2 = ((int) value * 31);
        int value3 = text.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        int value6 = text2.hashCode();
        return (value5 + value6);
    }

    public java.util.List a() {
        return this.a;
    }

    public double b() {
        return this.d;
    }

    public int hashCode() {
        char value = this.b;
        String text = this.f;
        String text2 = this.e;
        return N4.d.c(value, text, text2);
    }
}
