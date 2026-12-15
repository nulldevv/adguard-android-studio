package w7;

import I7.G;
import I7.O;
import R6.H;
import java.util.Arrays;
import kotlin.jvm.internal.p;

/** constantValues.kt */
public final class e extends o {
    public e(char character) {
        super(character);
    }

    public G a(H value) {
        return this.d(value);
    }

    public final String c(char character) {
        String text;
        if (character == '\b') {
            text = "\\b";
        } else if (character == '\t') {
            text = "\\t";
        } else if (character == '\n') {
            text = "\\n";
        } else if (character == '\f') {
            text = "\\f";
        } else if (character == '\r') {
            text = "\\r";
        } else if (this.e(character)) {
            text = String.valueOf(character);
        } else {
            text = "?";
        }

        return text;
    }

    public O d(H module) {
        p.f(module, "module");
        O value = module.n().u();
        p.e(value, "getCharType(...)");
        return value;
    }

    public final boolean e(char character) {
        byte octet = (byte)Character.getType(character);
        boolean flag = octet != 0 && octet != 13 && octet != 14 && octet != 15 && octet != 16 && octet != 18 && octet != 19;

        return flag;
    }

    public String toString() {
        String text = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf((Character)this.b()), this.c((Character)this.b())}, 2));
        p.e(text, "format(...)");
        return text;
    }
}
