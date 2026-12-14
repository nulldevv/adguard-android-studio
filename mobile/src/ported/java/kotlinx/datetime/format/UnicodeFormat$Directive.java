package kotlinx.datetime.format;

/** Unicode.kt */
public abstract class UnicodeFormat$Directive implements kotlinx.datetime.format.UnicodeFormat {
    private UnicodeFormat$Directive() {}

    public UnicodeFormat$Directive(kotlin.jvm.internal.h item) {
        this();
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof kotlinx.datetime.format.UnicodeFormat$Directive;
        if (!flag) {
            return false;
        }
        char value = this.getFormatLetter();
        kotlinx.datetime.format.UnicodeFormat$Directive directive = (kotlinx.datetime.format.UnicodeFormat$Directive) object;
        char value2 = directive.getFormatLetter();
        if ((int) value != (int) value2) {
            return false;
        }
        int value3 = this.getFormatLength();
        int value4 = directive.getFormatLength();
        if (value3 != value4) {
            return false;
        }
        return true;
    }

    public abstract int getFormatLength();

    public abstract char getFormatLetter();

    public int hashCode() {
        char value = this.getFormatLetter();
        int value2 = Character.hashCode(value);
        int value3 = (value2 * 31);
        int value4 = this.getFormatLength();
        return (value3 + value4);
    }

    public String toString() {
        char value = this.getFormatLetter();
        String text = String.valueOf(value);
        int value2 = this.getFormatLength();
        return N8.o.A((CharSequence) text, value2);
    }
}
